package twilightforest.events;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.effect.EffectEventContext;
import net.fabricmc.fabric.api.entity.event.v1.effect.ServerMobEffectEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import tamaized.beanification.Component;
import tamaized.beanification.PostConstruct;
import twilightforest.block.GiantBlock;
import twilightforest.components.entity.GiantPickaxeMiningAttachment;
import twilightforest.init.TFDataAttachments;
import twilightforest.init.TFItems;
import twilightforest.item.*;
import twilightforest.tags.TFBlockTags;

import java.util.List;

@Component
public class ToolEvents {

	public static final int KNIGHTMETAL_BONUS_DAMAGE = 2;
	public static final int MINOTAUR_AXE_BONUS_DAMAGE = 7;

	@PostConstruct
	private void setup() {
		ServerLivingEntityEvents.ALLOW_DAMAGE.register(this::fieryToolSetFire);
		PlayerBlockBreakEvents.AFTER.register(this::damageNonMazebreakerToolsMore);
		ServerMobEffectEvents.ALLOW_ADD.register(this::preventFatigueWithPocketWatch);
		PlayerBlockBreakEvents.BEFORE.register(this::handleGiantPickaxeMining);
		CommonLifecycleEvents.TAGS_LOADED.register(this::refreshOreMagnetCache);
	}

	private boolean fieryToolSetFire(LivingEntity entity, DamageSource source, float amount) {
		if ((entity.getMainHandItem().is(TFItems.FIERY_SWORD.value()) || entity.getMainHandItem().is(TFItems.FIERY_PICKAXE.value())) && !entity.fireImmune()) {
			entity.igniteForSeconds(1);
		}
		return true;
	}

	private void damageNonMazebreakerToolsMore(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity) {
		ItemStack stack = player.getMainHandItem();
		if (state.is(TFBlockTags.MAZEBREAKER_ACCELERATED)) {
			if (stack.isDamageableItem() && !(stack.getItem() instanceof MazebreakerPickItem)) {
				stack.hurtAndBreak(16, player, EquipmentSlot.MAINHAND);
			}
		}
	}

	private boolean preventFatigueWithPocketWatch(MobEffectInstance effectInstance, LivingEntity entity, EffectEventContext ctx) {
		return !effectInstance.is(MobEffects.MINING_FATIGUE) || !entity.isHolding(TFItems.POCKET_WATCH.value());
	}

	private boolean handleGiantPickaxeMining(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity) {
		if (player instanceof ServerPlayer serverPlayer && canHarvestWithGiantPick(player, state)) {
			GiantPickaxeMiningAttachment attachment = player.getAttachedOrCreate(TFDataAttachments.GIANT_PICKAXE_MINING);

			if (shouldBreakGiantBlock(serverPlayer, attachment)) {
				attachment.setBreaking(true); // Tell the capability that a block breaking loop is happening, so it knows to fail the if check above. Otherwise, this would go on forever

				LootParams.Builder builder = new LootParams.Builder(serverPlayer.level())
					.withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
					.withParameter(LootContextParams.BLOCK_STATE, state)
					.withOptionalParameter(LootContextParams.THIS_ENTITY, serverPlayer)
					.withParameter(LootContextParams.TOOL, serverPlayer.getMainHandItem());

				List<ItemStack> drops = state.getDrops(builder);

				if (!drops.isEmpty() && drops.getFirst().getItem() instanceof BlockItem block) {
					boolean allTheSame = LootEvents.GIANT_BLOCK_CONVERSIONS.containsKey(block.getBlock()); //check if the block drops can be converted instead of the block itself so things like stone can make giant cobble
					if (allTheSame) {
						for (BlockPos offsetPos : GiantBlock.getVolume(pos)) {
							if (!serverPlayer.level().getBlockState(offsetPos).is(state.getBlock())) {
								allTheSame = false;
								break; //end early: we have determined we arent getting a giant block from this. No need to keep checking positions
							}
						}
					}
					attachment.setGiantBlockConversion(allTheSame ? 64 : 0); // NO IN-BETWEEN! Either the whole 64 get converted, or none do
				}
				serverPlayer.level().levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(state));
				serverPlayer.gameMode.destroyBlock(pos); // Break the block we broke, for real this time

				// Break all the other blocks, if they're the same type
				for (BlockPos offsetPos : GiantBlock.getVolume(pos)) {
					if (!offsetPos.equals(pos) && serverPlayer.level().getBlockState(offsetPos).is(state.getBlock())) {
						BlockPos newPos = offsetPos.immutable();
						serverPlayer.level().levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, newPos, Block.getId(serverPlayer.level().getBlockState(newPos)));
						serverPlayer.gameMode.destroyBlock(newPos);
					}
				}
				attachment.setBreaking(false); // Tell the capability that the loop is over, and all is good in the world
				return false; // We cancel this event, since we want to break the block we're looking at first
			}
		}
		return true;
	}

	private static boolean canHarvestWithGiantPick(Player player, BlockState state) {
		return player.getMainHandItem().getItem() instanceof GiantPickItem && player.hasCorrectToolForDrops(state);
	}

	private static boolean shouldBreakGiantBlock(Player player, GiantPickaxeMiningAttachment attachment) {
		return attachment.getMining() == player.level().getGameTime() && !attachment.getBreaking();
	}

	private void refreshOreMagnetCache(RegistryAccess registries, boolean client) {
		OreMagnetItem.MAGNET_ORE_TO_BLOCK_REPLACEMENTS.clear();
		OreMagnetItem.TREE_ORE_TO_BLOCK_REPLACEMENTS.clear();

		//collect all tags
		List<TagKey<Block>> commonTags = BuiltInRegistries.BLOCK.listTagIds().filter(location -> location.location().getNamespace().equals("c")).toList();
		for (TagKey<Block> tag : commonTags) {
			//check if the tag is a valid ore tag
			if (tag.location().getPath().startsWith("ores_in_ground/")) {
				//grab the part after the slash for use later
				String oreground = tag.location().getPath().substring(15);
				//check if a tag for ore grounds matches up with our ores in ground tag
				if (commonTags.stream().anyMatch(blockTagKey -> blockTagKey.location().getPath().equals("ore_bearing_ground/" + oreground))) {
					//add each ground type to each ore
					BuiltInRegistries.BLOCK.getOrThrow(TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", "ore_bearing_ground/" + oreground))).forEach(ground ->
						BuiltInRegistries.BLOCK.getOrThrow(tag).forEach(ore -> {
							//exclude ignored ores
							if (!ore.value().defaultBlockState().is(TFBlockTags.ORE_MAGNET_IGNORE)) {
								OreMagnetItem.MAGNET_ORE_TO_BLOCK_REPLACEMENTS.put(ore.value(), ground.value());
							}
							if (!ore.value().defaultBlockState().is(TFBlockTags.MINING_CORE_EXCLUDED)) {
								OreMagnetItem.TREE_ORE_TO_BLOCK_REPLACEMENTS.put(ore.value(), ground.value());
							}
						}));
				}
			}
		}

		//Gonna need to special case this one as it isn't covered by tags.
		//Ancient debris isn't exactly an ore, so it makes sense that the tag doesn't include it
		if (!Blocks.ANCIENT_DEBRIS.defaultBlockState().is(TFBlockTags.ORE_MAGNET_IGNORE) && !OreMagnetItem.MAGNET_ORE_TO_BLOCK_REPLACEMENTS.containsKey(Blocks.ANCIENT_DEBRIS)) {
			OreMagnetItem.MAGNET_ORE_TO_BLOCK_REPLACEMENTS.put(Blocks.ANCIENT_DEBRIS, Blocks.NETHERRACK);
		}

		if (!Blocks.ANCIENT_DEBRIS.defaultBlockState().is(TFBlockTags.MINING_CORE_EXCLUDED) && !OreMagnetItem.TREE_ORE_TO_BLOCK_REPLACEMENTS.containsKey(Blocks.ANCIENT_DEBRIS)) {
			OreMagnetItem.TREE_ORE_TO_BLOCK_REPLACEMENTS.put(Blocks.ANCIENT_DEBRIS, Blocks.NETHERRACK);
		}
	}
}
