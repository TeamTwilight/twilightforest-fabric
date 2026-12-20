package twilightforest.fabric;

import com.mojang.datafixers.util.Pair;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalEntityTypeTags;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Prediction;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import twilightforest.TFCommon;
import twilightforest.block.CloudBlock;
import twilightforest.block.TFPortalBlock;
import twilightforest.components.entity.SlimySolesAttachment;
import twilightforest.entity.IHostileMount;
import twilightforest.entity.projectile.ITFProjectile;
import twilightforest.events.ProgressionEvents;
import twilightforest.fabric.util.ItemAttributeModifierContext;
import twilightforest.fabric.util.ServerAccess;
import twilightforest.init.*;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.inventory.InventoryUtil;
import twilightforest.item.travellers_gear.TravellersArmorItem;
import twilightforest.item.travellers_gear.TravellersGearLogic;
import twilightforest.network.*;
import twilightforest.tags.TFItemTags;
import twilightforest.util.Enforcement;
import twilightforest.util.PlayerHelper;
import twilightforest.util.landmarks.LandmarkUtil;
import twilightforest.world.components.structures.util.AdvancementLockedStructure;

import java.util.*;

public final class TFCommonHooks {

	private static final boolean SHIELD_PARRY_MOD_LOADED = FabricLoader.getInstance().isModLoaded("parry");

	public static void updateShields(Entity entity) {
		if (entity instanceof LivingEntity living && !living.level().isClientSide() && living.hasAttached(TFDataAttachments.FORTIFICATION_SHIELDS)) {
			entity.getAttachedOrCreate(TFDataAttachments.FORTIFICATION_SHIELDS).tick(living);
		}
	}

	public static void preventHostileMountCrouching(Entity entity) {
		if (entity instanceof IHostileMount)
			entity.getPassengers().forEach(e -> e.setShiftKeyDown(false));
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

	public static void tickMovementModifiers(Player player) {
		Boolean hasDoubleJump = null;
		if (!TravellersModifiersManager.isModifierActive(player, TravellersModifiersManager.DOUBLE_JUMP_MODIFIER))
			hasDoubleJump = false;
		else if (player.onGround() || player.isInLiquid() || player.onClimbable())
			hasDoubleJump = true;

		if (hasDoubleJump != null && hasDoubleJump != player.getAttachedOrCreate(TFDataAttachments.HAS_DOUBLE_JUMP)) {
			player.setAttached(TFDataAttachments.HAS_DOUBLE_JUMP, hasDoubleJump);
			player.setAttached(TFDataAttachments.DOUBLE_JUMP_VALIDATOR, 0);
			AttributeInstance instance = player.getAttribute(Attributes.SAFE_FALL_DISTANCE);
			if (instance != null)
				instance.removeModifier(TFAttributeModifiers.TRAVELLERS_DOUBLE_JUMP_SAFE_FALL_DISTANCE);
		}

		if (!player.level().isClientSide()) {
			boolean modifierActive = TravellersModifiersManager.isModifierActive(player, TravellersModifiersManager.GRADUAL_GLIDE_MODIFIER);
			if (!modifierActive && player.getAttachedOrCreate(TFDataAttachments.IS_GRADUALLY_GLIDING)) {
				player.setAttached(TFDataAttachments.IS_GRADUALLY_GLIDING, false);
				GradualGlidePacket packet = new GradualGlidePacket(false, player.getUUID());
				for (ServerPlayer serverPlayer : PlayerLookup.tracking(player))
					ServerPlayNetworking.send(serverPlayer, packet);
				if (player instanceof ServerPlayer serverPlayer)
					ServerPlayNetworking.send(serverPlayer, packet);
			}
		}

		if (player.level().isClientSide()) {
			if (player.getAttachedOrCreate(TFDataAttachments.TRAVELLERS_WINGS_ANIM).doubleJump && player.onGround()) {
				player.getAttachedOrCreate(TFDataAttachments.TRAVELLERS_WINGS_ANIM).doubleJump = false;
			}
		}

		TravellersGearLogic.travellersWingsSidestepCooldownSound(player);
	}

	public static void disableHighStepWhileSneaking(Player player) {
		if (!TravellersModifiersManager.isModifierActive(player, TravellersModifiersManager.STEP_UP_ABILITY))
			return;
		AttributeInstance attribute = player.getAttributes().getInstance(Attributes.STEP_HEIGHT);
		if (attribute == null)
			return;

		boolean shouldHaveHighStepModifier = !player.isCrouching();
		boolean hasHighStepModifier = attribute.hasModifier(TFAttributeModifiers.TRAVELLERS_HIGH_STEP.id());
		if (!shouldHaveHighStepModifier && hasHighStepModifier)
			attribute.removeModifier(TFAttributeModifiers.TRAVELLERS_HIGH_STEP);
		if (shouldHaveHighStepModifier && !hasHighStepModifier)
			attribute.addPermanentModifier(TFAttributeModifiers.TRAVELLERS_HIGH_STEP);
	}

	public static void updatePlayerCaps(Player player) {
		if (player.getAttachedOrCreate(TFDataAttachments.FEATHER_FAN)) {
			player.setIgnoreFallDamageFromCurrentImpulse(true, player.position());
			player.currentImpulseImpactPos = player.position();

			if (player.onGround() || player.isSwimming() || player.isInWater()) {
				player.setAttached(TFDataAttachments.FEATHER_FAN, false);
			}
		}
		player.getAttachedOrCreate(TFDataAttachments.YETI_THROWING).tick(player);
		player.getAttachedOrCreate(TFDataAttachments.TF_PORTAL_COOLDOWN).tick(player);
	}

	public static void performProtectionAndPortalChecks(Player player) {
		if (!(player instanceof ServerPlayer serverPlayer))
			return;

		ServerLevel level = serverPlayer.level();

		int portalCheckInterval = !TFCommon.config().getCheckPortalPlacement() ? 100 : 20;
		if (!TFCommon.config().getDisablePortalCreation() && serverPlayer.tickCount % portalCheckInterval == 0) {
			if (level.getServer().getProfilePermissions(serverPlayer.nameAndId()).level().isEqualOrHigherThan(TFCommon.config().getPortalCreationPermission())) {
				checkForPortalCreation(serverPlayer, level, TFCommon.config().getPortalCreationPermission().isEqualOrHigherThan(PermissionLevel.ADMINS)  ? 4.0F : 32.0F, portalCheckInterval);
			}
		}

		if (serverPlayer.tickCount % 20 == 0 && LandmarkUtil.isProgressionEnforced(level) && !serverPlayer.isCreative() && !serverPlayer.isSpectator()) {
			Enforcement.enforceBiomeProgression(serverPlayer, level);
		}

		if (serverPlayer.tickCount % 100 == 0 && LandmarkUtil.isProgressionEnforced(level)) {
			if (serverPlayer.isCreative() || serverPlayer.isSpectator()) {
				sendAllClearPacket(serverPlayer);
			} else {
				checkForLockedStructuresSendPacket(serverPlayer, level);
			}
		}
	}

	@SuppressWarnings("UnusedReturnValue")
	private static boolean checkForLockedStructuresSendPacket(Player player, ServerLevel world) {
		ChunkPos chunkPlayer = player.chunkPosition();
		return LandmarkUtil.locateNearestLandmarkStart(world, chunkPlayer.x(), chunkPlayer.z()).map(structureStart -> {
			if (structureStart.getStructure() instanceof AdvancementLockedStructure advancementLockedStructure && !advancementLockedStructure.doesPlayerHaveRequiredAdvancements(player)) {
				List<Pair<BoundingBox, Boolean>> boundingBoxesData = structureStart.getPieces().stream()
					.map(piece -> Pair.of(ProgressionEvents.isPieceProtected(piece) ? piece.getBoundingBox().inflatedBy(4) : piece.getBoundingBox(), ProgressionEvents.isPieceProtected(piece)))
					.toList();

				sendStructureProtectionPacket(player, boundingBoxesData);
				return true;
			}

			sendAllClearPacket(player);
			return false;
		}).orElse(false);
	}

	private static void checkForPortalCreation(ServerPlayer player, ServerLevel level, float rangeToCheck, int checkInterval) {
		if (level.dimension().identifier().equals(Identifier.parse(TFCommon.config().getOriginDimension()))
			|| TFDimension.isTwilightPortalDestination(level)
			|| TFCommon.config().getAllowPortalsInOtherDimensions()) {

			List<ItemEntity> itemList = level.getEntitiesOfClass(ItemEntity.class, player.getBoundingBox().inflate(rangeToCheck));
			ItemEntity qualified = null;

			for (ItemEntity entityItem : itemList) {
				if (entityItem.getItem().is(TFItemTags.PORTAL_ACTIVATOR) &&
					TFBlocks.TWILIGHT_PORTAL.value().canFormPortal(level.getBlockState(entityItem.blockPosition())) &&
					Objects.equals(entityItem.getOwner(), player)) {

					qualified = entityItem;
					break;
				}
			}

			if (qualified == null)
				return;

			if (!player.isCreative() && !player.isSpectator() && TFCommon.config().getPortalLockingAdvancement(player) != null) {
				AdvancementHolder requirement = PlayerHelper.getAdvancement(player, Objects.requireNonNull(TFCommon.config().getPortalLockingAdvancement(player)));
				if (requirement != null && !PlayerHelper.doesPlayerHaveRequiredAdvancement(player, requirement)) {
					player.sendOverlayMessage(TFPortalBlock.PORTAL_UNWORTHY);

					if (!TFPortalBlock.isPlayerNotifiedOfRequirement(player)) {
						DisplayInfo info = requirement.value().display().orElse(null);
						ServerPlayNetworking.send(player, info == null ? new MissingAdvancementToastPacket(net.minecraft.network.chat.Component.translatable("twilightforest.ui.advancement.no_title"), new ItemStackTemplate(TFBlocks.TWILIGHT_PORTAL_MINIATURE_STRUCTURE.value().asItem())) : new MissingAdvancementToastPacket(info.title(), info.icon()));

						TFPortalBlock.playerNotifiedOfRequirement(player);
					}

					return;
				}
			}

			if (TFBlocks.TWILIGHT_PORTAL.value().tryToCreatePortal(level, qualified.blockPosition(), qualified, player)) {
				TFAdvancements.MADE_TF_PORTAL.value().trigger(player);
			} else {
				CreatePortalItemEmitterPacket packet = new CreatePortalItemEmitterPacket(qualified.getId(), checkInterval);
				for (ServerPlayer serverPlayer : PlayerLookup.tracking(qualified))
					ServerPlayNetworking.send(serverPlayer, packet);
			}
		}
	}

	private static void sendStructureProtectionPacket(Player player, List<Pair<BoundingBox, Boolean>> sbbData) {
		if (player instanceof ServerPlayer sp) {
			ServerPlayNetworking.send(sp, new StructureProtectionPacket(Optional.of(sbbData)));
		}
	}

	private static void sendAllClearPacket(Player player) {
		if (player instanceof ServerPlayer sp) {
			ServerPlayNetworking.send(sp, new StructureProtectionPacket(Optional.empty()));
		}
	}

	public static void performStealth(Player player) {
		if (!player.level().isClientSide()) {
			TravellersGearLogic.travellersStealth(player, player1 -> player1.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 2, 0, false, false, false)));
		}
	}

	public static boolean onProjectileImpact(Projectile projectile, HitResult ray) {
		return onParryProjectile(projectile, ray) && onEnderBowHit(projectile, ray) && magnetizeArrows(projectile, ray) && performPerfectDodge(projectile, ray);
	}

	private static boolean onParryProjectile(Projectile projectile, HitResult ray) {
		if (!projectile.level().isClientSide() && !SHIELD_PARRY_MOD_LOADED && (TFCommon.config().getParryNonTwilightAttacks() || projectile instanceof ITFProjectile)) {
			if (ray instanceof EntityHitResult result) {
				Entity entity = result.getEntity();

				if (entity instanceof LivingEntity entityBlocking) {
					if (entityBlocking.isBlocking() && entityBlocking.getUseItem().getUseDuration(entityBlocking) - entityBlocking.getUseItemRemainingTicks() <= TFCommon.config().getShieldParryTicks()) {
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

	public static void activateAndDeactivateTravellersModifiers(ItemAttributeModifierContext context) {
		if (ServerAccess.get() == null)
			return;

		ItemStack armor = context.getItemStack();
		if (!armor.has(TFDataComponents.IS_TRAVELLERS_GEAR.value()) || !armor.isDamageableItem())
			return;

		if (TravellersArmorItem.isTravellersArmorAndBroken(armor)) {
			if (armor.has(DataComponents.ATTRIBUTE_MODIFIERS)) {
				Set<ItemAttributeModifiers.Entry> entries = new LinkedHashSet<>(armor.get(DataComponents.ATTRIBUTE_MODIFIERS).modifiers());
				if (armor.has(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value())) {
					entries.addAll(armor.get(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value()).modifiers());
				}
				armor.set(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value(), new ItemAttributeModifiers(entries.stream().toList()));
				context.clearModifiers();
			}
		} else {
			if (armor.has(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value())) {
				armor.get(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value()).modifiers().forEach(entry -> context.replaceModifier(entry.attribute(), entry.modifier(), entry.slot()));
				armor.remove(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value());
				armor.set(DataComponents.ATTRIBUTE_MODIFIERS, context.build());
			}
		}
	}
}
