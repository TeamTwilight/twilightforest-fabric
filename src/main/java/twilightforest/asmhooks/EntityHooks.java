package twilightforest.asmhooks;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalEntityTypeTags;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.Prediction;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerExplosion;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.block.CloudBlock;
import twilightforest.components.entity.SlimySolesAttachment;
import twilightforest.config.ConfigProxy;
import twilightforest.entity.IHostileMount;
import twilightforest.entity.projectile.ITFProjectile;
import twilightforest.entity.projectile.LichBomb;
import twilightforest.events.HostileMountEvents;
import twilightforest.events.ToolEvents;
import twilightforest.fabric.mixin.EntityAccessor;
import twilightforest.init.*;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.inventory.InventoryUtil;
import twilightforest.item.MinotaurAxeItem;
import twilightforest.item.travellers_gear.TravellersGearLogic;
import twilightforest.network.ParticlePacket;
import twilightforest.tags.TFEntityTypeTags;
import twilightforest.util.ArmorUtil;

import java.util.List;

public final class EntityHooks {

	@Autowired
	private static ArmorUtil armorUtil;

	private static final boolean SHIELD_PARRY_MOD_LOADED = FabricLoader.getInstance().isModLoaded("parry");

	public static boolean processWaterWalking(boolean o, LivingEntity livingEntity, FluidState fluidState) {
		if (!fluidState.is(FluidTags.WATER))
			return o;

		if (!TravellersModifiersManager.isModifierActive(livingEntity, TravellersModifiersManager.WATER_WALK_MODIFIER))
			return o;

		boolean isWaterWalking = TravellersGearLogic.isWaterWalking(livingEntity);
		if (livingEntity.getFluidHeight(FluidTags.WATER) > 0 && isWaterWalking && livingEntity.level().getGameTime() % 3 == 1)
			TravellersGearLogic.waterWalkingSplashEffect(livingEntity);
		return isWaterWalking;
	}

	public static VoxelShape processLiquidCollisionShape(VoxelShape o, LivingEntity livingEntity) {
		if (!TravellersModifiersManager.isModifierActive(livingEntity, TravellersModifiersManager.WATER_WALK_MODIFIER))
			return o;

		return TravellersGearLogic.isWaterWalking(livingEntity) ? TravellersGearLogic.WATER_WALKING_COLLISION_SHAPE : o;
	}

	public static boolean unrestrainedSprintingInWater(boolean isInWater, LivingEntity livingEntity) {
		if (!TravellersModifiersManager.isModifierActive(livingEntity, TravellersModifiersManager.UNRESTRAINED_MODIFIER))
			return isInWater;
		return !livingEntity.canStandOnFluid(livingEntity.level().getFluidState(livingEntity.blockPosition())) && isInWater;
	}

	public static boolean overrideStayCloseToHolder(boolean prior, PathfinderMob mob) {
		return prior && !mob.hasAttached(TFDataAttachments.LEASH_PATHFINDER_OVERRIDE);
	}

	public static float resetFactorWithUnrestrained(float o, Entity entity) {
		return TravellersModifiersManager.isModifierActive(entity, TravellersModifiersManager.UNRESTRAINED_MODIFIER) ? 1.0F : o;
	}

	public static Entity resetStuckUnrestrained(Entity entity) {
		if (!(entity instanceof LivingEntity living) || ((EntityAccessor) living).tf$getStuckSpeedMultiplier().lengthSqr() <= 1.0E-7 || !TravellersModifiersManager.isModifierActive(entity, TravellersModifiersManager.UNRESTRAINED_MODIFIER))
			return entity;
		((EntityAccessor) living).tf$setStuckSpeedMultiplier(Vec3.ZERO);

		return entity;
	}

	public static List<Entity> handleLichBombAffectedEntities(List<Entity> o, ServerExplosion explosion) {
		if (explosion.getDirectSourceEntity() instanceof LichBomb)
			o.removeIf(affected -> affected instanceof ItemEntity || affected instanceof LichBomb);
		return o;
	}

	public static boolean preventTeleportingOffHostileMounts(Entity entity) {
		return !(entity instanceof LivingEntity living) || !HostileMountEvents.isRidingUnfriendly(living);
	}

	public static void preventHostileMountCrouching(Entity entity) {
		if (entity instanceof IHostileMount)
			entity.getPassengers().forEach(e -> e.setShiftKeyDown(false));
	}

	public static void adjustHealthForMultiplayer(Mob mob, ServerLevelAccessor level, DifficultyInstance difficulty) {
		if (mob.is(TFEntityTypeTags.MULTIPLAYER_INCLUSIVE_ENTITIES)) {
			if (ConfigProxy.CONFIG.getMultiplayerAdjustsHealth()) {
				List<ServerPlayer> nearbyPlayers = level.getEntitiesOfClass(ServerPlayer.class, mob.getBoundingBox().inflate(32, 10, 32), player -> EntitySelector.NO_CREATIVE_OR_SPECTATOR.and(EntitySelector.ENTITY_STILL_ALIVE).test(player));
				if (nearbyPlayers.size() > 1 && mob.getAttribute(Attributes.MAX_HEALTH) != null) {
					mob.getAttribute(Attributes.MAX_HEALTH).addPermanentModifier(new AttributeModifier(TFCommon.prefix("group_health_boost"), getHealthBasedOnDifficulty(difficulty.getDifficulty()) * (nearbyPlayers.size() - 1), AttributeModifier.Operation.ADD_VALUE));
				}
			}
		}
	}

	public static boolean reduceSlimySolesFallDamage(LivingEntity entity, double distance, float damageMultiplier) {
		ItemStack boots = entity.getItemBySlot(EquipmentSlot.FEET);
		Float coefficient = boots.get(TFDataComponents.SLIMY_SOLES_COEFFICIENT.value());
		SlimySolesAttachment slimySolesAttachment = entity.getAttachedOrCreate(TFDataAttachments.SLIMY_SOLES_BOUNCE_INFO);
		if (!entity.isShiftKeyDown() && TravellersModifiersManager.isModifierActive(entity, boots, TravellersModifiersManager.SLIMY_SOLES_MODIFIER) && coefficient != null && (calculateFallDamage(entity, distance, damageMultiplier) > 0 || slimySolesAttachment.forceBounce)) {
			slimySolesAttachment.bounceVelocity = -entity.getDeltaMovement().y() * Math.sqrt(coefficient);
			slimySolesAttachment.doubleJumpBoostVelocity = slimySolesAttachment.bounceVelocity;
			slimySolesAttachment.hasBounced = false;
			entity.setAttached(TFDataAttachments.SLIMY_SOLES_BOUNCE_INFO, slimySolesAttachment);
			return false;
		}
		return true;
	}

	public static double modifyArmorVisibility(double o, LivingEntity entity) {
		if (!entity.isInvisible())
			return o;
		float cover = entity.getArmorCoverPercentage();
		return Math.max(0, o * Math.max(cover - armorUtil.getShroudedArmorPercentage(entity), 0.1F) / Math.max(cover, 0.1F));
	}

	public static int modifyEquipmentDamage(int o, ItemStack itemStack, LivingEntity owner) {
		if (itemStack.has(TFDataComponents.IS_TRAVELLERS_GEAR.value())) {
			int currentDamage = itemStack.getDamageValue();
			int maxDamage = itemStack.getMaxDamage();
			if (currentDamage < maxDamage - 1 && currentDamage + (float) o >= maxDamage - 1 && owner instanceof ServerPlayer player)
				player.connection.send(new ClientboundSoundPacket(SoundEvents.ITEM_BREAK, SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1.0F, player.getVoicePitch(), player.getRandom().nextLong()));
			if (currentDamage + (float) o >= maxDamage)
				return maxDamage - currentDamage - 1;
		}
		return o;
	}

	public static void trackLastArmorDamageTime(int o, LivingEntity owner) {
		if (o > 0)
			owner.setAttached(TFDataAttachments.LAST_DAMAGE_ARMOR_TIME, owner.level().getGameTime());
	}

	public static float modifyIncomingDamage(float o, LivingEntity entity, DamageSource source) {
		float newDamage = o;
		MobEffectInstance mobEffectInstance = entity.getEffect(TFMobEffects.FROSTY);
		if (mobEffectInstance != null) {
			if (source.typeHolder().is(DamageTypes.FREEZE)) {
				newDamage = o + (float) (mobEffectInstance.getAmplifier() / 2);
			} else if (source.typeHolder().is(DamageTypeTags.IS_FIRE)) {
				entity.removeEffect(TFMobEffects.FROSTY);
				mobEffectInstance.amplifier -= 1;
				if (mobEffectInstance.amplifier >= 0)
					entity.addEffect(mobEffectInstance);
			}
		}
		if (!entity.level().isClientSide() && source.getDirectEntity() instanceof LivingEntity living && living.isSprinting()) {
			ItemStack weapon = living.getMainHandItem();
			if (!weapon.isEmpty() && weapon.getItem() instanceof MinotaurAxeItem) {
				newDamage += ToolEvents.MINOTAUR_AXE_BONUS_DAMAGE;
				((ServerLevel) entity.level()).getChunkSource().sendToTrackingPlayersAndSelf(entity, new ClientboundAnimatePacket(entity, ClientboundAnimatePacket.MAGIC_CRITICAL_HIT));
			}
		}
		if (!entity.level().isClientSide() && source.getDirectEntity() instanceof LivingEntity living) {
			ItemStack weapon = living.getMainHandItem();
			if (!weapon.isEmpty()) {
				if (entity.getArmorValue() > 0 && (weapon.is(TFItems.KNIGHTMETAL_PICKAXE.value()) || weapon.is(TFItems.KNIGHTMETAL_SWORD.value()))) {
					if (entity.getArmorCoverPercentage() > 0) {
						int moreBonus = (int) (ToolEvents.KNIGHTMETAL_BONUS_DAMAGE * entity.getArmorCoverPercentage());
						newDamage = newDamage + moreBonus;
					} else {
						newDamage = newDamage + ToolEvents.KNIGHTMETAL_BONUS_DAMAGE;
					}
					((ServerLevel) entity.level()).getChunkSource().sendToTrackingPlayersAndSelf(entity, new ClientboundAnimatePacket(entity, ClientboundAnimatePacket.MAGIC_CRITICAL_HIT));
				} else if (entity.getArmorValue() == 0 && weapon.is(TFItems.KNIGHTMETAL_AXE.value())) {
					newDamage = o + ToolEvents.KNIGHTMETAL_BONUS_DAMAGE;
					((ServerLevel) entity.level()).getChunkSource().sendToTrackingPlayersAndSelf(entity, new ClientboundAnimatePacket(entity, ClientboundAnimatePacket.MAGIC_CRITICAL_HIT));
				}
			}
		}
		return newDamage;
	}

	public static void updateShields(Entity entity) {
		if (entity instanceof LivingEntity living && !living.level().isClientSide() && living.hasAttached(TFDataAttachments.FORTIFICATION_SHIELDS)) {
			entity.getAttachedOrCreate(TFDataAttachments.FORTIFICATION_SHIELDS).tick(living);
		}
	}

	public static void updateOtherModifiers(Entity entity) {
		if (!(entity instanceof LivingEntity livingEntity))
			return;
		TravellersGearLogic.travellersWingsGradualGlide(livingEntity);
		TravellersGearLogic.travellersBootsUnrestrained(livingEntity);
		TravellersGearLogic.travellersBootsSlimySolesBounce(livingEntity);

		if (livingEntity.level().isClientSide())
			return;
		TravellersGearLogic.travellersVestHaste(livingEntity);
		TravellersGearLogic.travellersWingsHighJump(livingEntity);
		TravellersGearLogic.travellersGearAutoRepair(livingEntity);
		TravellersGearLogic.travellersBootsStraightAhead(livingEntity);
		TravellersGearLogic.determineWingState(livingEntity);
		TravellersGearLogic.travellersGogglesZoom(livingEntity);
	}

	public static void addCloudJumpParticles(LivingEntity entity) {
		if (entity.level().isClientSide() && !entity.isSpectator() && entity.level().getBlockState(entity.getOnPos()).getBlock() instanceof CloudBlock) {
			for (int i = 0; i < 12; i++)
				CloudBlock.addEntityMovementParticles(entity.level(), entity.getOnPos(), entity, true);
		}
	}

	public static void cancelSlimySolesJump(LivingEntity entity) {
		SlimySolesAttachment slimySolesAttachment = entity.getAttachedOrCreate(TFDataAttachments.SLIMY_SOLES_BOUNCE_INFO);
		slimySolesAttachment.bounceVelocity = 0;
		slimySolesAttachment.forceBounce = false;
		entity.setAttached(TFDataAttachments.SLIMY_SOLES_BOUNCE_INFO, slimySolesAttachment);
	}

	public static boolean onProjectileImpact(Projectile projectile, HitResult ray) {
		return onParryProjectile(projectile, ray) && onEnderBowHit(projectile, ray) && magnetizeArrows(projectile, ray) && performPerfectDodge(projectile, ray);
	}

	private static boolean onParryProjectile(Projectile projectile, HitResult ray) {
		if (!projectile.level().isClientSide() && !SHIELD_PARRY_MOD_LOADED && (ConfigProxy.CONFIG.getParryNonTwilightAttacks() || projectile instanceof ITFProjectile)) {
			if (ray instanceof EntityHitResult result) {
				Entity entity = result.getEntity();

				if (entity instanceof LivingEntity entityBlocking) {
					if (entityBlocking.isBlocking() && entityBlocking.getUseItem().getUseDuration(entityBlocking) - entityBlocking.getUseItemRemainingTicks() <= ConfigProxy.CONFIG.getShieldParryTicks()) {
						projectile.deflect(ProjectileDeflection.AIM_DEFLECT, entityBlocking, EntityReference.of(entityBlocking), true, 1.0F);
						return false;
					}
				}
			}
		}
		return true;
	}

	private static boolean onEnderBowHit(Projectile projectile, HitResult ray) {
		if (projectile.getOwner() instanceof Player player
			&& ray instanceof EntityHitResult result
			&& result.getEntity() instanceof LivingEntity living
			&& projectile.getOwner() != result.getEntity() && !result.getEntity().is(ConventionalEntityTypeTags.BOSSES)) {

			if (projectile.getAttachedOrCreate(TFDataAttachments.FABRIC_ENDER_ARROW)) {
				double sourceX = player.getX(), sourceY = player.getY(), sourceZ = player.getZ();
				float sourceYaw = player.getYRot(), sourcePitch = player.getXRot();
				Entity playerVehicle = player.getVehicle();

				player.setYRot(living.getYRot());
				player.teleportTo(living.getX(), living.getY(), living.getZ());
				player.setInvulnerableTime(40);
				player.level().broadcastEntityEvent(player, (byte) 46);
				if (living.isPassenger() && living.getVehicle() != null) {
					player.startRiding(living.getVehicle(), true, true);
					living.stopRiding();
				}
				player.playSound(SoundEvents.CHORUS_FRUIT_TELEPORT, 1.0F, 1.0F);

				living.setYRot(sourceYaw);
				living.setXRot(sourcePitch);
				living.teleportTo(sourceX, sourceY, sourceZ);
				living.level().broadcastEntityEvent(player, (byte) 46);
				if (playerVehicle != null) {
					living.startRiding(playerVehicle, true, true);
					player.stopRiding();
				}
				living.playSound(SoundEvents.CHORUS_FRUIT_TELEPORT, 1.0F, 1.0F);
			}
		}
		return true;
	}

	private static boolean magnetizeArrows(Projectile projectile, HitResult ray) {
		Entity entity = projectile.getOwner();
		if (!(entity instanceof LivingEntity livingEntity) || !ray.getType().equals(HitResult.Type.BLOCK) || projectile.tickCount >= 200)
			return true;

		if (!TravellersModifiersManager.isModifierActive(livingEntity, TravellersModifiersManager.ARROW_MAGNETISM_MODIFIER)
			|| !(projectile instanceof AbstractArrow arrow) || projectile.level().isClientSide())
			return true;

		if (!(livingEntity instanceof Player player)) {
			projectile.discard();
			return true;
		}
		AbstractArrow.Pickup pickup = arrow.pickup;
		if (!player.hasInfiniteMaterials() && pickup.equals(AbstractArrow.Pickup.ALLOWED)) {
			InventoryUtil.giveItemToPlayerAndPlaySound(player, arrow.getPickupItemStackOrigin(), Prediction.SERVER_ONLY);
			player.getInventory().setChanged();
		}
		if (pickup.equals(AbstractArrow.Pickup.ALLOWED) || pickup.equals(AbstractArrow.Pickup.CREATIVE_ONLY) && player.isCreative())
			projectile.discard();

		return true;
	}

	private static boolean performPerfectDodge(Projectile projectile, HitResult ray) {
		if (!(ray instanceof EntityHitResult entityHitResult) || !(entityHitResult.getEntity() instanceof LivingEntity livingEntity))
			return true;
		if (projectile.getOwner() == livingEntity)
			return true;
		ItemStack chest = livingEntity.getItemBySlot(EquipmentSlot.CHEST);
		Float probability = chest.get(TFDataComponents.PERFECT_DODGE_PROBABILITY.value());
		Level level = livingEntity.level();
		if (!TravellersModifiersManager.isModifierActive(livingEntity, chest, TravellersModifiersManager.PERFECT_DODGE_MODIFIER) || probability == null)
			return true;
		if (level.isClientSide()) {
			return false;
		}
		if (probability <= level.getRandom().nextFloat())
			return true;
		Vec3 hitPosition = projectile.position();
		level.playSound(null, hitPosition.x(), hitPosition.y(), hitPosition.z(), TFSounds.PERFECT_DODGE.value(), livingEntity.getSoundSource(), 1.5F, livingEntity.getVoicePitch());
		ParticlePacket particlePacket = new ParticlePacket();
		for (int particleNumber = 0; particleNumber < 20; particleNumber++) {
			Vec3 particleVelocity = new Vec3(
				(level.getRandom().nextDouble() - 0.5),
				(level.getRandom().nextDouble() - 0.5),
				(level.getRandom().nextDouble() - 0.5)
			);
			ParticleOptions type = TFParticleType.PERFECT_DODGE.value();
			particlePacket.queueParticle(type, false, false, hitPosition, particleVelocity);
		}
		for (ServerPlayer serverPlayer : PlayerLookup.tracking(livingEntity))
			ServerPlayNetworking.send(serverPlayer, particlePacket);
		if (livingEntity instanceof ServerPlayer serverPlayer)
			ServerPlayNetworking.send(serverPlayer, particlePacket);
		return false;
	}

	private static double getHealthBasedOnDifficulty(Difficulty difficulty) {
		return switch (difficulty) {
			case EASY -> 20.0D;
			case NORMAL -> 40.0D;
			case HARD -> 60.0D;
			default -> 0.0D;
		};
	}

	private static double calculateFallDamage(LivingEntity entity, double distance, float damageMultiplier) {
		double safeFallDistance = entity.getAttributeValue(Attributes.SAFE_FALL_DISTANCE);
		double unsafeFallDistance = distance - safeFallDistance;
		return Mth.ceil(unsafeFallDistance * damageMultiplier * entity.getAttributeValue(Attributes.FALL_DAMAGE_MULTIPLIER));
	}
}
