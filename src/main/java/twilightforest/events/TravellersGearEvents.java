package twilightforest.events;

import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.Prediction;
import net.minecraft.world.Container;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.GrindstoneEvent;
import net.neoforged.neoforge.event.entity.living.ArmorHurtEvent;
import tamaized.beanification.Component;
import tamaized.beanification.PostConstruct;
import twilightforest.components.entity.SlimySolesAttachment;
import twilightforest.fabric.TFCommonEvents;
import twilightforest.fabric.util.ItemAttributeModifierContext;
import twilightforest.fabric.util.ServerAccess;
import twilightforest.init.*;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.inventory.InventoryUtil;
import twilightforest.item.travellers_gear.TravellersArmorItem;
import twilightforest.item.travellers_gear.TravellersGearLogic;
import twilightforest.item.travellers_gear.modifiers.InsertableTravellersModifier;
import twilightforest.item.travellers_gear.modifiers.TravellersModifier;
import twilightforest.network.GradualGlidePacket;
import twilightforest.network.ParticlePacket;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

@Component
public class TravellersGearEvents {
	private static final List<? extends AttachmentType<?>> ATTACHMENTS_TO_PRESERVE_ON_DEATH = List.of(
		TFDataAttachments.TRAVELLERS_GOGGLES_RED_THREAD_VISION
	);

	@PostConstruct
	private void setup() {
		TFCommonEvents.PROJECTILE_IMPACT.register(this::magnetizeArrows);
		TFCommonEvents.PROJECTILE_IMPACT.register(this::performPerfectDodge);
		TFCommonEvents.LIVING_FALL.register(this::reduceSlimySolesFallDamage);
		TFCommonEvents.PLAYER_TICK_PRE.register(this::tickMovementModifiers);
		TFCommonEvents.PLAYER_TICK_POST.register(this::performStealth);
		TFCommonEvents.PLAYER_TICK_PRE.register(this::disableHighStepWhileSneaking);
		TFCommonEvents.ENTITY_TICK_POST.register(this::updateOtherModifiers);
		TFCommonEvents.LIVING_JUMP.register(this::cancelSlimySolesJump);
		TFCommonEvents.ITEM_ATTRIBUTE_MODIFIERS.register(this::activateAndDeactivateTravellersModifiers);
		bus.addListener(this::cancelCombiningTravellersGear);
		TFCommonEvents.PLAYER_ITEM_CRAFTED.register(this::fireCraftingModifierTrigger);
		TFCommonEvents.GRINDSTONE_TAKE.register(this::extractItemsFromSwapHotbarModifier);
		bus.addListener(this::removeModifiersFromTravellersGear);
		bus.addListener(this::stopDamagingTravellersGear);
		bus.addListener(this::setLastDamageArmorTime);
		ServerPlayerEvents.COPY_FROM.register(this::keepAttachmentsOnDeath);
	}

	private boolean magnetizeArrows(Projectile projectile, HitResult ray) {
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

	private boolean performPerfectDodge(Projectile projectile, HitResult ray) {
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
			return false; // always cancel on the client side because the game sends a damage packet when it hits the player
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

	private boolean reduceSlimySolesFallDamage(LivingEntity entity, double distance, float damageMultiplier) {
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

	// [VanillaCopy]
	private double calculateFallDamage(LivingEntity entity, double distance, float damageMultiplier) {
		double safeFallDistance = entity.getAttributeValue(Attributes.SAFE_FALL_DISTANCE);
		double unsafeFallDistance = distance - safeFallDistance;
		return Mth.ceil(unsafeFallDistance * damageMultiplier * entity.getAttributeValue(Attributes.FALL_DAMAGE_MULTIPLIER));
	}

	private void cancelSlimySolesJump(LivingEntity entity) {
		SlimySolesAttachment slimySolesAttachment = entity.getAttachedOrCreate(TFDataAttachments.SLIMY_SOLES_BOUNCE_INFO);
		slimySolesAttachment.bounceVelocity = 0;
		slimySolesAttachment.forceBounce = false;
		entity.setAttached(TFDataAttachments.SLIMY_SOLES_BOUNCE_INFO, slimySolesAttachment);
	}

	private void tickMovementModifiers(Player player) {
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

		//reset double jump wing anim if on the ground
		if (player.level().isClientSide()) {
			if (player.getAttachedOrCreate(TFDataAttachments.TRAVELLERS_WINGS_ANIM).doubleJump && player.onGround()) {
				player.getAttachedOrCreate(TFDataAttachments.TRAVELLERS_WINGS_ANIM).doubleJump = false;
			}
		}

		TravellersGearLogic.travellersWingsSidestepCooldownSound(player);
	}

	private void performStealth(Player player) {
		if (!player.level().isClientSide()) {
			TravellersGearLogic.travellersStealth(player, player1 -> player1.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 2, 0, false, false, false)));
		}
	}

	private void disableHighStepWhileSneaking(Player player) {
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

	private void updateOtherModifiers(Entity entity) {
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

	private void activateAndDeactivateTravellersModifiers(ItemAttributeModifierContext context) {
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

	private void stopDamagingTravellersGear(ArmorHurtEvent event) {
		if (event.isCanceled())
			return;

		event.getArmorMap().forEach((slot, _) -> {
			ItemStack damagedStack = event.getArmorItemStack(slot);
			if (!damagedStack.has(TFDataComponents.IS_TRAVELLERS_GEAR.value()))
				return;

			int currentDamage = damagedStack.getDamageValue();
			float incomingDamage = event.getNewDamage(slot);
			int maxDamage = damagedStack.getMaxDamage();

			if (currentDamage < maxDamage - 1 && currentDamage + incomingDamage >= maxDamage - 1 && event.getEntity() instanceof ServerPlayer player) {
				player.connection.send(
					new ClientboundSoundPacket(SoundEvents.ITEM_BREAK, SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1.0F, player.getVoicePitch(), player.getRandom().nextLong())
				);
			}

			if (currentDamage + incomingDamage >= maxDamage) {
				event.setNewDamage(slot, maxDamage - currentDamage - 1);
			}
		});
	}

	private void setLastDamageArmorTime(ArmorHurtEvent event) {
		if (Arrays.stream(EquipmentSlot.values()).noneMatch(slot -> event.getNewDamage(slot) > 0))
			return;
		LivingEntity entity = event.getEntity();
		entity.setAttached(TFDataAttachments.LAST_DAMAGE_ARMOR_TIME, entity.level().getGameTime());
	}


	private void cancelCombiningTravellersGear(AnvilUpdateEvent event) {
		if (event.getLeft().has(TFDataComponents.IS_TRAVELLERS_GEAR) && event.getRight().has(TFDataComponents.IS_TRAVELLERS_GEAR)) {
			event.setCanceled(true);
		}
	}

	private void removeModifiersFromTravellersGear(GrindstoneEvent.OnPlaceItem event) {
		if (ServerAccess.get() == null)
			return;
		RegistryAccess access = ServerAccess.get().registryAccess();
		List<ItemStack> travellersItemStacks = Stream.of(event.getTopItem(), event.getBottomItem())
				.filter(stack -> stack.has(TFDataComponents.IS_TRAVELLERS_GEAR.value()))
				.toList();

		if (travellersItemStacks.isEmpty())
			return; // Delegate to vanilla logic
		if (travellersItemStacks.size() > 1) {
			event.setCanceled(true);
			return;
		}
		ItemStack inputStack = travellersItemStacks.getFirst();
		List<Holder.Reference<TravellersModifier>> modifiers = TravellersModifiersManager.findAllInsertableModifiers(access, inputStack);
		if (modifiers.isEmpty()) {
			event.setCanceled(true);
			return;
		}

		ItemStack unmodifiedStack = inputStack.copy();
		modifiers.forEach(modifier -> ((InsertableTravellersModifier) modifier.value()).removeModifier(unmodifiedStack));
		event.setOutput(unmodifiedStack.copy());
	}

	private void extractItemsFromSwapHotbarModifier(Player player, ItemStack top, ItemStack bottom) {
		returnModifierItems(
			player,
			top,
			bottom,
			TravellersModifiersManager.SWAP_HOTBAR_MODIFIER,
			DataComponents.CONTAINER,
			ItemContainerContents::nonEmptyItemCopyStream
		);

		returnModifierItems(
			player,
			top,
			bottom,
			TravellersModifiersManager.ITEM_DISPLAY_MODIFIER,
			TFDataComponents.ITEM_DISPLAY.value(),
			contents -> contents.items().stream()
		);
	}

	private <T> void returnModifierItems(Player player, ItemStack top, ItemStack bottom, ResourceKey<TravellersModifier> modifierKey, DataComponentType<T> componentType, Function<T, Stream<ItemStack>> itemStreamExtractor) {
		getUniqueTravellersGear(top, bottom, stack ->
			TravellersModifiersManager.hasTravellersModifier(player.registryAccess(), stack, modifierKey)
		).map(stack -> stack.get(componentType))
			.ifPresent(component ->
				itemStreamExtractor.apply(component)
					.forEach(itemStack -> InventoryUtil.giveItemToPlayerAndPlaySound(player, itemStack, Prediction.PREDICTED))
			);
	}

	private Optional<ItemStack> getUniqueTravellersGear(ItemStack top, ItemStack bottom, Predicate<ItemStack> predicate) {
		List<ItemStack> travellersItemStacks = Stream.of(top, bottom)
			.filter(stack -> stack.has(TFDataComponents.IS_TRAVELLERS_GEAR.value()))
			.filter(predicate)
			.toList();
		return travellersItemStacks.size() == 1 ? Optional.of(travellersItemStacks.getFirst()) : Optional.empty();
	}

	private void fireCraftingModifierTrigger(Player player, ItemStack crafted, Container craftMatrix) {
		if (player instanceof ServerPlayer serverPlayer && crafted.has(TFDataComponents.IS_TRAVELLERS_GEAR.value())) {
			ItemStack compareStack = ItemStack.EMPTY;
			for (int i = 0; i < craftMatrix.getContainerSize(); i++) {
				if (craftMatrix.getItem(i).is(crafted.getItem()))
					compareStack = craftMatrix.getItem(i);
			}

			if (!compareStack.isEmpty()) {
				var oldMods = TravellersModifiersManager.findAllInsertableModifiers(serverPlayer, compareStack);
				TravellersModifiersManager.findAllInsertableModifiers(serverPlayer, crafted).stream()
					.filter(modifier -> !oldMods.contains(modifier)).toList()
						.forEach(modifier -> TFAdvancements.ADD_MODIFIER.value().trigger(serverPlayer, modifier.key().identifier()));
			}
		}
	}

	public void keepAttachmentsOnDeath(ServerPlayer oldPlayer, ServerPlayer newPlayer, boolean alive) {
		if (!alive) {
			for (AttachmentType<?> attachmentHolder : ATTACHMENTS_TO_PRESERVE_ON_DEATH) {
				copyAttachmentData(oldPlayer, newPlayer, attachmentHolder);
			}
		}
	}

	private <T> void copyAttachmentData(Player source, Player target, AttachmentType<T> type) {
		if (source.hasAttached(type)) {
			target.setAttached(type, source.getAttachedOrCreate(type));
		}
	}
}
