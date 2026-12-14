package twilightforest.events;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.BlockEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.random.Weighted;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enderman;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.LeadItem;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.block.AbstractSkullBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.WallSkullBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SkullBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.common.damagesource.DamageContainer;
import net.neoforged.neoforge.event.entity.living.*;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import org.jspecify.annotations.Nullable;
import tamaized.beanification.PostConstruct;
import twilightforest.TFCommon;
import twilightforest.advancements.DrinkFromFlaskTrigger;
import tamaized.beanification.Autowired;
import twilightforest.block.*;
import twilightforest.block.entity.SkullCandleBlockEntity;
import twilightforest.block.entity.SkullChestBlockEntity;
import twilightforest.components.entity.MultiplayerInclusivityAttachment;
import twilightforest.components.item.SkullCandles;
import twilightforest.config.TFConfig;
import twilightforest.fabric.TFCommonEvents;
import twilightforest.tags.TFEntityTypeTags;
import twilightforest.enchantment.ApplyFrostedEffect;
import twilightforest.entity.passive.quest.ram.QuestingRamCurrentContext;
import twilightforest.entity.projectile.ITFProjectile;
import twilightforest.entity.projectile.LichBomb;
import twilightforest.init.*;
import twilightforest.item.FieryArmorItem;
import twilightforest.item.YetiArmorItem;
import twilightforest.network.SyncQuestsPacket;
import twilightforest.network.WipeOreMeterPacket;
import twilightforest.util.entities.EntityUtil;
import twilightforest.util.entities.OminousFireDamageSource;
import twilightforest.world.components.structures.SpawnIndexProvider;
import twilightforest.world.components.structures.finalcastle.FinalCastleBossGazeboComponent;
import twilightforest.world.components.structures.start.TFStructureStart;
import twilightforest.world.components.structures.util.ControlledSpawns;
import twilightforest.world.components.structures.util.ValidatedSpawnLocations;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

@tamaized.beanification.Component
public class EntityEvents {

	@Autowired
	private QuestingRamCurrentContext questingRamCurrentContext;

	private static final boolean SHIELD_PARRY_MOD_LOADED = FabricLoader.getInstance().isModLoaded("parry");

	@PostConstruct
	private void setup() {
		ServerLivingEntityEvents.AFTER_DEATH.register(this::ominousFireConversion);
		ServerLivingEntityEvents.ALLOW_DAMAGE.register(this::zombifiedPlayerAttacks);
		TFCommonEvents.ADVANCEMENT_EARN.register(this::alertPlayerCastleIsWIP);
		BlockEvents.USE_ITEM_ON.register(this::attachLeadToWroughtFence);
		bus.addListener(this::attachLeadToWroughtFence);
		bus.addListener(this::wipeOreMeterOnLeftClick);
		ServerLivingEntityEvents.AFTER_DAMAGE.register(this::entityHurts);
		PlayerBlockBreakEvents.BEFORE.register(this::onCasketBreak);
		bus.addListener(this::reduceFrostedEffectIfOnFire);
		TFCommonEvents.PROJECTILE_IMPACT.register(this::onParryProjectile);
		BlockEvents.USE_ITEM_ON.register(this::createSkullCandle);
		bus.addListener(this::addCloudJumpParticles);
		bus.addListener(this::structureSpecialSpawns);
		AttackEntityCallback.EVENT.register(this::removeCastleTextIfAttacked);
		bus.addListener(this::adjustEntityHealthInMultiplayerFights);
		ServerLivingEntityEvents.AFTER_DAMAGE.register(this::addQualifiedGroupPlayerIfNeeded);
		ServerLivingEntityEvents.AFTER_DEATH.register(this::grantGroupAdvancementIfNeeded);
		bus.addListener(this::lichBombsDontBlowUpItems);
		ServerLifecycleEvents.SYNC_DATA_PACK_CONTENTS.register(this::handleQuestSyncing);
		TFCommonEvents.ADVANCEMENT_EARN.register(this::resetFlaskLogic);
		ServerEntityEvents.ENTITY_LOAD.register(this::handleLeashPathingOverrides);
		ServerEntityEvents.ENTITY_LOAD.register(this::stopEndermenFromGrabbingBlocksInTF);
	}

	private void ominousFireConversion(LivingEntity entity, DamageSource damageSource) {
		if (damageSource.is(TFDamageTypes.OMINOUS_FIRE)) {
			if (entity instanceof ServerPlayer player) {
				Zombie zombie = EntityTypes.ZOMBIE.create(player.level(), EntitySpawnReason.CONVERSION);
				zombie.setAttached(TFDataAttachments.ZOMBIFIED_PLAYER, player.getGameProfile());
				zombie.setCustomName(player.getName());
				zombie.copyPosition(player);
				zombie.setCanPickUpLoot(true);
				zombie.setBaby(false);
				zombie.finalizeSpawn(player.level(), player.level().getCurrentDifficultyAt(player.blockPosition()), EntitySpawnReason.CONVERSION, null);
				player.level().addFreshEntity(zombie);
			} else if (entity.level() instanceof ServerLevel) {
				EntityType<?> result = OminousFireBlock.OMINOUS_FIRE.get(entity.getType());
				if (result != null) {
					EntityUtil.convertEntity(entity, result);
				}
			}
		}
	}

	private boolean zombifiedPlayerAttacks(LivingEntity entity, DamageSource source, float amount) {
		if (!(source instanceof OminousFireDamageSource) && source.getEntity() instanceof Zombie zombie && zombie.hasAttached(TFDataAttachments.ZOMBIFIED_PLAYER)) {
			entity.hurt(new OminousFireDamageSource(source), amount);
			return false;
		}
		return true;
	}

	private void alertPlayerCastleIsWIP(Player player, AdvancementHolder earned) {
		if (earned.id().equals(TFCommon.prefix("progression_end"))) {
			player.sendSystemMessage(Component.translatable("gui.twilightforest.progression_end.message", Component.translatable("gui.twilightforest.progression_end.discord").withStyle(style -> style.withColor(ChatFormatting.BLUE).applyFormat(ChatFormatting.UNDERLINE).withClickEvent(new ClickEvent.OpenUrl(URI.create("https://discord.experiment115.com/"))))));
		}
	}

	private @Nullable InteractionResult attachLeadToWroughtFence(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
		if (itemStack.is(Items.LEAD)) {
			BlockState state = level.getBlockState(blockPos);
			if (state.is(TFBlocks.WROUGHT_IRON_FENCE.value()) && state.getValue(WroughtIronFenceBlock.POST) != WroughtIronFenceBlock.PostState.NONE) {
				if (!level.isClientSide()) {
					LeadItem.bindPlayerMobs(player, level, blockPos);
					return InteractionResult.SUCCESS;
				}
			}
		}
		return null;
	}

	private void wipeOreMeterOnLeftClick(PlayerInteractEvent.LeftClickEmpty event) {
		ItemStack item = event.getItemStack();
		if (item.is(TFItems.ORE_METER.value()) && (item.has(TFDataComponents.ORE_DATA.value()) || item.has(TFDataComponents.ORE_FILTER.value()))) {
			ClientPacketDistributor.sendToServer(new WipeOreMeterPacket(event.getHand()));
			item.remove(TFDataComponents.ORE_DATA.value());
			item.remove(TFDataComponents.ORE_FILTER.value());
			event.getLevel().playSound(event.getEntity(), event.getEntity().blockPosition(), TFSounds.ORE_METER_CLEAR.value(), SoundSource.PLAYERS, 1.25F, event.getLevel().getRandom().nextFloat() * 0.2F + 0.6F);
		}
	}

	private void entityHurts(LivingEntity entity, DamageSource source, float baseDamageTaken, float damageTaken, boolean blocked) {
		Entity trueSource = source.getEntity();

		// fire react and chill aura
		if (source.getEntity() != null && trueSource != null && baseDamageTaken > 0) {
			int fireLevel = getGearCoverage(entity, false) * 5;
			int chillLevel = getGearCoverage(entity, true);

			if (fireLevel > 0 && entity.getRandom().nextInt(25) < fireLevel && !trueSource.fireImmune()) {
				trueSource.igniteForSeconds(fireLevel / 2);
			}

			if (trueSource instanceof LivingEntity target) {
				ApplyFrostedEffect.doChillAuraEffect(target, chillLevel * 5 + 5, chillLevel, chillLevel > 0);
			}
		}

		// triple bow strips invulnerableTime
		if (source.getMsgId().equals("arrow") && trueSource instanceof Player player) {

			if (player.getItemInHand(player.getUsedItemHand()).is(TFItems.TRIPLE_BOW.value())) {
				entity.setInvulnerableTime(0);
			}
		}
	}

	//if our casket is owned by someone and that player isnt the one breaking it, stop them
	private boolean onCasketBreak(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity) {
		if (state.getBlock() instanceof SkullChestBlock) {
			BlockEntity te = level.getBlockEntity(pos);
			if (te instanceof SkullChestBlockEntity casket) {
				ResolvableProfile checker = casket.owner;
				if (checker != null && !casket.isEmpty()) {
					return Commands.LEVEL_ADMINS.check(player.permissions()) && player.getUUID().equals(checker.partialProfile().id());
				}
			}
		}
		return true;
	}

	private void reduceFrostedEffectIfOnFire(LivingIncomingDamageEvent event) {
		if (!event.isCanceled()) {
			LivingEntity living = event.getEntity();
			Optional.ofNullable(living.getEffect(TFMobEffects.FROSTY)).ifPresent(mobEffectInstance -> {
				DamageContainer container = event.getContainer();
				if (container.getSource().typeHolder().is(DamageTypes.FREEZE)) {
					container.setNewDamage(container.getOriginalDamage() + (float) (mobEffectInstance.getAmplifier() / 2));
				} else if (container.getSource().typeHolder().is(DamageTypeTags.IS_FIRE)) {
					living.removeEffect(TFMobEffects.FROSTY);
					mobEffectInstance.amplifier -= 1;
					if (mobEffectInstance.amplifier >= 0)
						living.addEffect(mobEffectInstance);
				}
			});
		}
	}

	// Parrying
	private boolean onParryProjectile(Projectile projectile, HitResult ray) {
		if (!projectile.level().isClientSide() && !SHIELD_PARRY_MOD_LOADED && (TFConfig.parryNonTwilightAttacks || projectile instanceof ITFProjectile)) {
			if (ray instanceof EntityHitResult result) {
				Entity entity = result.getEntity();

				if (entity instanceof LivingEntity entityBlocking) {
					if (entityBlocking.isBlocking() && entityBlocking.getUseItem().getUseDuration(entityBlocking) - entityBlocking.getUseItemRemainingTicks() <= TFConfig.shieldParryTicks) {
						projectile.deflect(ProjectileDeflection.AIM_DEFLECT, entityBlocking, EntityReference.of(entityBlocking), true, 1.0F);
						return false;
					}
				}
			}
		}
		return true;
	}

	/**
	 * Checks if the player is attempting to create a skull candle
	 */
	// I wanted to make sure absolutely nothing broke, so I also check against the namespaces of the item to make sure theyre vanilla.
	// Worst case some stupid mod adds their own stuff to the minecraft namespace and breaks this, then you can disable this via config.
	private @Nullable InteractionResult createSkullCandle(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
		BlockState state = level.getBlockState(blockPos);
		if (!TFConfig.disableSkullCandles) {
			if (itemStack.is(ItemTags.CANDLES) && BuiltInRegistries.ITEM.getKey(itemStack.getItem()).getNamespace().equals("minecraft") && !player.isShiftKeyDown()) {
				if (state.getBlock() instanceof AbstractSkullBlock skull && BuiltInRegistries.BLOCK.getKey(state.getBlock()).getNamespace().equals("minecraft")) {
					SkullBlock.Types type = (SkullBlock.Types) skull.getType();
					boolean wall = state.getBlock() instanceof WallSkullBlock;
					switch (type) {
						case SKELETON -> {
							if (wall) {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.SKELETON_WALL_SKULL_CANDLE.value());
							} else {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.SKELETON_SKULL_CANDLE.value());
							}
						}
						case WITHER_SKELETON -> {
							if (wall) {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.WITHER_SKELE_WALL_SKULL_CANDLE.value());
							} else {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.WITHER_SKELE_SKULL_CANDLE.value());
							}
						}
						case PLAYER -> {
							if (wall) {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.PLAYER_WALL_SKULL_CANDLE.value());
							} else {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.PLAYER_SKULL_CANDLE.value());
							}
						}
						case ZOMBIE -> {
							if (wall) {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.ZOMBIE_WALL_SKULL_CANDLE.value());
							} else {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.ZOMBIE_SKULL_CANDLE.value());
							}
						}
						case CREEPER -> {
							if (wall) {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.CREEPER_WALL_SKULL_CANDLE.value());
							} else {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.CREEPER_SKULL_CANDLE.value());
							}
						}
						case PIGLIN -> {
							if (wall) {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.PIGLIN_WALL_SKULL_CANDLE.value());
							} else {
								makeSkullCandle(level, blockPos, itemStack, TFBlocks.PIGLIN_SKULL_CANDLE.value());
							}
						}
						default -> {
							return null;
						}
					}
					itemStack.consume(1, player);
					player.swing(interactionHand, itemStack.getInteractAnimation(), false);
					if (player instanceof ServerPlayer)
						player.awardStat(TFStats.SKULL_CANDLES_MADE.value());
					//this is to prevent anything from being placed afterwords
					return InteractionResult.PASS;
				}
			}
		}
		return null;
	}

	private static void makeSkullCandle(Level level, BlockPos blockPos, ItemStack itemStack, Block newBlock) {
		ResolvableProfile profile = null;
		if (level.getBlockEntity(blockPos) instanceof SkullBlockEntity skull)
			profile = skull.getOwnerProfile();
		level.playSound(null, blockPos, SoundEvents.CANDLE_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
		level.setBlockAndUpdate(blockPos, newBlock.withPropertiesOf(level.getBlockState(blockPos))
			.setValue(AbstractSkullCandleBlock.LIGHTING, LightableBlock.Lighting.NONE));
		level.setBlockEntity(new SkullCandleBlockEntity(blockPos, newBlock.withPropertiesOf(level.getBlockState(blockPos))
			.setValue(AbstractSkullCandleBlock.LIGHTING, LightableBlock.Lighting.NONE)));
		if (level.getBlockEntity(blockPos) instanceof SkullCandleBlockEntity sc) {
			sc.setCandleInfo(new SkullCandles(AbstractSkullCandleBlock.candleToCandleColor(itemStack.getItem()).getValue(), sc.getCandleInfo().count()));
			if (profile != null)
				sc.setOwnerProfile(profile);
			sc.setChanged();
		}
	}

	/**
	 * Add up the number of armor pieces the player is wearing (either fiery or yeti)
	 */
	public static int getGearCoverage(LivingEntity entity, boolean yeti) {
		int amount = 0;

		for (EquipmentSlot slot : EquipmentSlotGroup.ARMOR) {
			ItemStack armor = entity.getItemBySlot(slot);
			if (!armor.isEmpty() && (yeti ? armor.getItem() instanceof YetiArmorItem : armor.getItem() instanceof FieryArmorItem)) {
				amount++;
			}
		}

		return amount;
	}

	private void addCloudJumpParticles(LivingEvent.LivingJumpEvent event) {
		LivingEntity living = event.getEntity();
		if (living.level().isClientSide() && !living.isSpectator() && living.level().getBlockState(living.getOnPos()).getBlock() instanceof CloudBlock) {
			for (int i = 0; i < 12; i++)
				CloudBlock.addEntityMovementParticles(living.level(), living.getOnPos(), living, true);
		}
	}

	private static int getSpawnListIndexAt(StructureStart start, BlockPos pos) {
		int highestFoundIndex = -1;
		for (StructurePiece component : start.getPieces()) {
			if (component.getBoundingBox().isInside(pos) && component instanceof SpawnIndexProvider indexProvider && indexProvider.getSpawnIndex() > highestFoundIndex) {
				highestFoundIndex = indexProvider.getSpawnIndex();
			}
		}
		return highestFoundIndex;
	}

	public static void gatherPotentialSpawns(StructureManager structureManager, MobCategory classification, BlockPos pos, Consumer<Weighted<MobSpawnSettings.SpawnerData>> consumer) {
		List<StructureStart> structureStarts = structureManager.startsForStructure(ChunkPos.containing(pos).x(), ChunkPos.containing(pos).z(), s -> s instanceof ControlledSpawns);

		for (StructureStart start : structureStarts) {
			if (start.getStructure() instanceof ControlledSpawns landmark) {

				if (!start.isValid())
					continue;

				if (classification != MobCategory.MONSTER) {
					landmark.getSpawnableList(classification)
						.unwrap()
						.forEach(consumer);

					return;
				}

				if (start instanceof TFStructureStart s && s.isConquered())
					return;

				if (landmark instanceof ValidatedSpawnLocations validator && !validator.canSpawnMob(pos, start.getBoundingBox()))
					return;

				final int index = getSpawnListIndexAt(start, pos);
				if (index < 0)
					return;

				landmark.getSpawnableMonsterList(index)
					.unwrap()
					.forEach(consumer);

				return;
			}
		}
	}

	private void structureSpecialSpawns(LevelEvent.PotentialSpawns event) {
		if (!(event.getLevel() instanceof ServerLevel serverLevel))
			return;

		List<Weighted<MobSpawnSettings.SpawnerData>> potentialStructureSpawns = new ArrayList<>();

		gatherPotentialSpawns(
			serverLevel.structureManager(),
			event.getMobCategory(),
			event.getPos(),
			potentialStructureSpawns::add
		);

		if (!potentialStructureSpawns.isEmpty()) {
			List.copyOf(event.getSpawnerDataList()).forEach(event::removeSpawnerData);
			potentialStructureSpawns.forEach(event::addSpawnerData);
		}
	}

	private InteractionResult removeCastleTextIfAttacked(Player player, Level level, InteractionHand hand, Entity entity, @Nullable EntityHitResult hitResult) {
		// For clearing our Display text entities at the Final Castle Gazebo, there's no other way to remove them otherwise
		// The tag distinguishes our Interaction entities from other Mods' utilization
		if (level instanceof ServerLevel serverLevel && entity instanceof Interaction interaction && interaction.entityTags().contains(FinalCastleBossGazeboComponent.INTERACTION_TAG)) {
			AABB bounds = interaction.getBoundingBox();
			serverLevel.getEntities(interaction, bounds, e -> e instanceof Display).forEach(Entity::discard);
			interaction.discard();
		}
		return InteractionResult.PASS;
	}

	private void adjustEntityHealthInMultiplayerFights(FinalizeSpawnEvent event) {
		if (event.getEntity().is(TFEntityTypeTags.MULTIPLAYER_INCLUSIVE_ENTITIES)) {
			if (TFConfig.multiplayerFightAdjuster.adjustsHealth()) {
				List<ServerPlayer> nearbyPlayers = event.getLevel().getEntitiesOfClass(ServerPlayer.class, event.getEntity().getBoundingBox().inflate(32, 10, 32), player -> EntitySelector.NO_CREATIVE_OR_SPECTATOR.and(EntitySelector.ENTITY_STILL_ALIVE).test(player));
				if (nearbyPlayers.size() > 1 && event.getEntity().getAttribute(Attributes.MAX_HEALTH) != null) {
					event.getEntity().getAttribute(Attributes.MAX_HEALTH).addPermanentModifier(new AttributeModifier(TFCommon.prefix("group_health_boost"), getHealthBasedOnDifficulty(event.getDifficulty().getDifficulty()) * (nearbyPlayers.size() - 1), AttributeModifier.Operation.ADD_VALUE));
				}
			}
		}
	}

	private static double getHealthBasedOnDifficulty(Difficulty difficulty) {
		return switch (difficulty) {
			case EASY -> 20.0D;
			case NORMAL -> 40.0D;
			case HARD -> 60.0D;
			default -> 0.0D;
		};
	}

	private void addQualifiedGroupPlayerIfNeeded(LivingEntity entity, DamageSource source, float baseDamageTaken, float damageTaken, boolean blocked) {
		if (entity.is(TFEntityTypeTags.MULTIPLAYER_INCLUSIVE_ENTITIES)) {
			MultiplayerInclusivityAttachment data = entity.getAttachedOrCreate(TFDataAttachments.MULTIPLAYER_FIGHT);
			if (source.getEntity() != null) {
				data.maybeAddQualifiedPlayer(source.getEntity());
			}
		}
	}

	private void grantGroupAdvancementIfNeeded(LivingEntity entity, DamageSource damageSource) {
		if (entity.hasAttached(TFDataAttachments.MULTIPLAYER_FIGHT)) {
			entity.getAttachedOrCreate(TFDataAttachments.MULTIPLAYER_FIGHT).grantGroupAdvancement(entity);
		}
	}

	private void lichBombsDontBlowUpItems(ExplosionEvent.Detonate event) {
		if (event.getExplosion().getDirectSourceEntity() instanceof LichBomb) {
			event.getAffectedEntities().removeIf(entity -> entity instanceof ItemEntity || entity instanceof LichBomb);
		}
	}

	private void handleQuestSyncing(ServerPlayer player, boolean joined) {
		ServerPlayNetworking.send(player, new SyncQuestsPacket(this.questingRamCurrentContext.getContext()));
	}

	private void resetFlaskLogic(Player player, AdvancementHolder earned) {
		for (var criteria : earned.value().criteria().entrySet()) {
			if (criteria.getValue().trigger() instanceof DrinkFromFlaskTrigger) {
				player.getAttachedOrCreate(TFDataAttachments.FLASK_DOSES).resetDoses();
				break;
			}
		}
	}

	private void handleLeashPathingOverrides(Entity entity, ServerLevel level) {
		if (!(entity instanceof PathfinderMob mob && mob.hasAttached(TFDataAttachments.LEASH_PATHFINDER_OVERRIDE))) {
			return;
		}

		if (!mob.mayBeLeashed()) {
			mob.removeAttached(TFDataAttachments.LEASH_PATHFINDER_OVERRIDE);
		}
	}

	private void stopEndermenFromGrabbingBlocksInTF(Entity entity, ServerLevel level) {
		if (entity instanceof Enderman enderMan) {
			enderMan.getGoalSelector().getAvailableGoals().stream()
				.filter(g -> g.getGoal() instanceof Enderman.EndermanTakeBlockGoal)
				.findAny()
				.ifPresent(g -> {
					enderMan.getGoalSelector().removeGoal(g.getGoal());
					enderMan.getGoalSelector().addGoal(g.getPriority(), new ExtendedEndermanTakeBlockGoal((Enderman.EndermanTakeBlockGoal) g.getGoal(), enderMan));
				});
		}
	}

	static class ExtendedEndermanTakeBlockGoal extends Enderman.EndermanTakeBlockGoal {

		private final Enderman.EndermanTakeBlockGoal delegate;
		private final Enderman enderman;

		public ExtendedEndermanTakeBlockGoal(Enderman.EndermanTakeBlockGoal delegate, Enderman enderman) {
			super(enderman);
			this.delegate = delegate;
			this.enderman = enderman;
		}

		@Override
		public boolean canUse() {
			return this.delegate.canUse() && !this.enderman.level().dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE);
		}

		@Override
		public void tick() {
			this.delegate.tick();
		}
	}
}
