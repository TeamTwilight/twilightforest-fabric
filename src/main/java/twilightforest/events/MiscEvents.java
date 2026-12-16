package twilightforest.events;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.player.BlockEvents;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NonTameRandomTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import org.jspecify.annotations.Nullable;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.beanification.PostConstruct;
import twilightforest.entity.monster.DeathTome;
import twilightforest.entity.passive.Bighorn;
import twilightforest.entity.passive.DwarfRabbit;
import twilightforest.entity.passive.Squirrel;
import twilightforest.entity.passive.TinyBird;
import twilightforest.fabric.TFCommonEvents;
import twilightforest.fabric.mixin.MobAccessor;
import twilightforest.init.TFBlocks;
import twilightforest.init.TFDataComponents;
import twilightforest.init.TFEntities;
import twilightforest.init.TFItems;
import twilightforest.network.CreateMovingCicadaSoundPacket;
import twilightforest.util.ArmorUtil;

@Component
public class MiscEvents {

	@Autowired
	private ArmorUtil armorUtil;

	@PostConstruct
	private void setup() {
		ServerEntityEvents.ENTITY_LOAD.register(this::addPrey);
		ServerEntityEvents.EQUIPMENT_CHANGE.register(this::updateCicadaSoundsOnHead);
		BlockEvents.USE_ITEM_ON.register(this::addTomesToLecterns);
		BlockEvents.USE_ITEM_ON.register(this::washOffCloth);
		bus.addListener(EventPriority.HIGHEST, this::ignoreShroudedArmorWhileInvisible);
		TFCommonEvents.PLAYER_ITEM_CRAFTED.register(this::playQueenRefillSound);
	}

	private void addPrey(Entity entity, ServerLevel level) {
		if (entity instanceof Mob mob) {
			EntityType<?> type = mob.getType();
			GoalSelector goalSelector = ((MobAccessor) mob).tf$getTargetSelector();
			if (type == EntityTypes.CAT) {
				goalSelector.addGoal(1, new NonTameRandomTargetGoal<>((TamableAnimal) mob, DwarfRabbit.class, true, null));
				goalSelector.addGoal(1, new NonTameRandomTargetGoal<>((TamableAnimal) mob, Squirrel.class, true, null));
				goalSelector.addGoal(1, new NonTameRandomTargetGoal<>((TamableAnimal) mob, TinyBird.class, true, null));
			} else if (type == EntityTypes.OCELOT) {
				goalSelector.addGoal(1, new NearestAttackableTargetGoal<>(mob, DwarfRabbit.class, true));
				goalSelector.addGoal(1, new NearestAttackableTargetGoal<>(mob, Squirrel.class, true));
				goalSelector.addGoal(1, new NearestAttackableTargetGoal<>(mob, TinyBird.class, true));
			} else if (type == EntityTypes.FOX) {
				goalSelector.addGoal(6, new NearestAttackableTargetGoal<>(mob, DwarfRabbit.class, true));
				goalSelector.addGoal(6, new NearestAttackableTargetGoal<>(mob, Squirrel.class, true));
			} else if (type == EntityTypes.WOLF) {
				goalSelector.addGoal(7, new NonTameRandomTargetGoal<>((TamableAnimal) mob, DwarfRabbit.class, true, null));
				goalSelector.addGoal(7, new NonTameRandomTargetGoal<>((TamableAnimal) mob, Squirrel.class, true, null));
				goalSelector.addGoal(7, new NonTameRandomTargetGoal<>((TamableAnimal) mob, Bighorn.class, true, null));
			}
		}
	}

	private void updateCicadaSoundsOnHead(LivingEntity livingEntity, EquipmentSlot equipmentSlot, ItemStack previousStack, ItemStack currentStack) {
		// from what I can see, vanilla doesn't have a hook for this in the item class. So this will have to do.
		// we only have to check equipping, when its unequipped the sound instance handles the rest
		if (!livingEntity.level().isClientSide() && equipmentSlot == EquipmentSlot.HEAD && currentStack.is(TFBlocks.CICADA.value().asItem())) {
			CreateMovingCicadaSoundPacket packet = new CreateMovingCicadaSoundPacket(livingEntity.getId());
			for (ServerPlayer serverPlayer : PlayerLookup.tracking(livingEntity))
				ServerPlayNetworking.send(serverPlayer, packet);
			if (livingEntity instanceof ServerPlayer serverPlayer)
				ServerPlayNetworking.send(serverPlayer, packet);
		}
	}



	private @Nullable InteractionResult addTomesToLecterns(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
		if (!(itemStack.getItem() instanceof SpawnEggItem) || SpawnEggItem.getType(itemStack) != TFEntities.DEATH_TOME.value())
			return null;

		if (blockState.getBlock() instanceof LecternBlock && !blockState.getValue(BlockStateProperties.HAS_BOOK)) {
			level.playSound(null, blockPos, SoundEvents.BOOK_PUT, SoundSource.BLOCKS, 1.0F, 1.0F);
			if (level instanceof ServerLevel serverLevel) {
				DeathTome tome = TFEntities.DEATH_TOME.value().spawn(serverLevel, itemStack, player, blockPos.below(), EntitySpawnReason.SPAWN_ITEM_USE, true, false);
				if (tome != null) {
					itemStack.consume(1, player);
					serverLevel.gameEvent(player, GameEvent.ENTITY_PLACE, blockPos);
					tome.setOnLectern(true);
				}
			}
			return InteractionResult.PASS;
		}

		return null;
	}

	private @Nullable InteractionResult washOffCloth(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
		if (!blockState.is(Blocks.WATER_CAULDRON) || blockState.getValue(LayeredCauldronBlock.LEVEL) <= 0)
			return null;
		if (itemStack.has(TFDataComponents.EMPERORS_CLOTH.value())) {
			LayeredCauldronBlock.lowerFillLevel(blockState, level, blockPos);
			itemStack.remove(TFDataComponents.EMPERORS_CLOTH.value());
			armorUtil.updateEmperorsClothEquippable(itemStack);
			player.awardStat(Stats.CLEAN_ARMOR);
			return InteractionResult.SUCCESS;
		}
		return null;
	}

	private void ignoreShroudedArmorWhileInvisible(LivingEvent.LivingVisibilityEvent event) {
		LivingEntity entity = event.getEntity();
		if (!entity.isInvisible())
			return;
		float cover = entity.getArmorCoverPercentage();
		event.modifyVisibility(Math.max(cover - armorUtil.getShroudedArmorPercentage(entity), 0.1F) / Math.max(cover, 0.1F));
	}

	private void playQueenRefillSound(Player player, ItemStack crafted, Container craftMatrix) {
		if (crafted.is(TFItems.MOONWORM_QUEEN)) {
			player.level().playLocalSound(player.blockPosition(), SoundEvents.CAMEL_EAT, SoundSource.PLAYERS, 0.75F, 1.5F + (player.getRandom().nextFloat() * 0.25F), false);
		}
	}
}
