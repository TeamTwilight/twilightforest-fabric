package twilightforest.asmhooks;

import com.mojang.datafixers.util.Pair;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import twilightforest.TFCommon;
import twilightforest.advancements.DrinkFromFlaskTrigger;
import twilightforest.block.TFPortalBlock;
import twilightforest.config.ConfigProxy;
import twilightforest.events.ProgressionEvents;
import twilightforest.init.*;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.inventory.InventoryUtil;
import twilightforest.item.travellers_gear.TravellersGearLogic;
import twilightforest.item.travellers_gear.modifiers.TravellersModifier;
import twilightforest.network.*;
import twilightforest.tags.TFItemTags;
import twilightforest.util.Enforcement;
import twilightforest.util.PlayerHelper;
import twilightforest.util.landmarks.LandmarkUtil;
import twilightforest.world.components.structures.util.AdvancementLockedStructure;

import java.net.URI;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class PlayerHooks {

	private static int tf$slotMainHand = 0;

	public static float getFoodExhaustion(float f, Player player) {
		ItemStack chestStack = player.getItemBySlot(EquipmentSlot.CHEST);
		Float divisor = chestStack.get(TFDataComponents.EFFICIENT_EATER.value());
		if (!TravellersModifiersManager.isModifierActive(player, chestStack, TravellersModifiersManager.EFFICIENT_EATER_MODIFIER) || divisor == null)
			return f;
		return f * (1 / divisor);
	}

	public static void omPlayerCrafted(ItemStack itemStack, Player player, CraftingContainer inventory) {
		if (itemStack.is(TFItems.MOONWORM_QUEEN))
			player.level().playLocalSound(player.blockPosition(), SoundEvents.CAMEL_EAT, SoundSource.PLAYERS, 0.75F, 1.5F + (player.getRandom().nextFloat() * 0.25F), false);
		if (player instanceof ServerPlayer serverPlayer && itemStack.has(TFDataComponents.IS_TRAVELLERS_GEAR.value())) {
			ItemStack compareStack = ItemStack.EMPTY;
			for (int i = 0; i < inventory.getContainerSize(); i++)
				if (inventory.getItem(i).is(itemStack.getItem()))
					compareStack = inventory.getItem(i);
			if (!compareStack.isEmpty()) {
				var oldMods = TravellersModifiersManager.findAllInsertableModifiers(serverPlayer, compareStack);
				TravellersModifiersManager.findAllInsertableModifiers(serverPlayer, itemStack).stream()
					.filter(modifier -> !oldMods.contains(modifier)).toList()
					.forEach(modifier -> TFAdvancements.ADD_MODIFIER.value().trigger(serverPlayer, modifier.key().identifier()));
			}
		}
	}

	public static void onAdvancementEarned(AdvancementHolder holder, ServerPlayer player) {
		if (holder.id().equals(TFCommon.prefix("progression_end"))) {
			player.sendSystemMessage(
				Component.translatable("gui.twilightforest.progression_end.message",
					Component.translatable("gui.twilightforest.progression_end.discord")
						.withStyle(style -> style.withColor(ChatFormatting.BLUE)
							.applyFormat(ChatFormatting.UNDERLINE)
							.withClickEvent(new ClickEvent.OpenUrl(URI.create("https://discord.experiment115.com/")))
						)
				)
			);
		}
		for (var criteria : holder.value().criteria().entrySet()) {
			if (criteria.getValue().trigger() instanceof DrinkFromFlaskTrigger) {
				player.getAttachedOrCreate(TFDataAttachments.FLASK_DOSES).resetDoses();
				break;
			}
		}
	}

	public static <T> void returnModifierItems(Player player, ItemStack top, ItemStack bottom, ResourceKey<TravellersModifier> modifierKey, DataComponentType<T> componentType, Function<T, Stream<ItemStack>> itemStreamExtractor) {
		getUniqueTravellersGear(top, bottom, stack ->
			TravellersModifiersManager.hasTravellersModifier(player.registryAccess(), stack, modifierKey)
		).map(stack -> stack.get(componentType))
			.ifPresent(component ->
				itemStreamExtractor.apply(component)
					.forEach(itemStack -> InventoryUtil.giveItemToPlayerAndPlaySound(player, itemStack, Prediction.PREDICTED))
			);
	}

	public static boolean shouldCauseReequipAnimation(ItemStack from, ItemStack to, int slot) {
		boolean fromInvalid = from.isEmpty();
		boolean toInvalid = to.isEmpty();
		if (fromInvalid && toInvalid)
			return false;
		if (fromInvalid || toInvalid)
			return true;
		boolean changed = false;
		if (slot != -1) {
			changed = slot != tf$slotMainHand;
			tf$slotMainHand = slot;
		}
		return from.getItem().twilightforest$shouldCauseReequipAnimation(from, to, changed);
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

		int portalCheckInterval = !ConfigProxy.CONFIG.getCheckPortalPlacement() ? 100 : 20;
		if (!ConfigProxy.CONFIG.getDisablePortalCreation() && serverPlayer.tickCount % portalCheckInterval == 0) {
			if (level.getServer().getProfilePermissions(serverPlayer.nameAndId()).level().isEqualOrHigherThan(ConfigProxy.CONFIG.getPortalCreationPermission())) {
				checkForPortalCreation(serverPlayer, level, ConfigProxy.CONFIG.getPortalCreationPermission().isEqualOrHigherThan(PermissionLevel.ADMINS)  ? 4.0F : 32.0F, portalCheckInterval);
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

	public static void performStealth(Player player) {
		if (!player.level().isClientSide()) {
			TravellersGearLogic.travellersStealth(player, player1 -> player1.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 2, 0, false, false, false)));
		}
	}

	private static Optional<ItemStack> getUniqueTravellersGear(ItemStack top, ItemStack bottom, Predicate<ItemStack> predicate) {
		List<ItemStack> travellersItemStacks = Stream.of(top, bottom)
			.filter(stack -> stack.has(TFDataComponents.IS_TRAVELLERS_GEAR.value()))
			.filter(predicate)
			.toList();
		return travellersItemStacks.size() == 1 ? Optional.of(travellersItemStacks.getFirst()) : Optional.empty();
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
		if (level.dimension().identifier().equals(Identifier.parse(ConfigProxy.CONFIG.getOriginDimension()))
			|| TFDimension.isTwilightPortalDestination(level)
			|| ConfigProxy.CONFIG.getAllowPortalsInOtherDimensions()) {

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

			if (!player.isCreative() && !player.isSpectator() && ConfigProxy.CONFIG.getPortalLockingAdvancement(player) != null) {
				AdvancementHolder requirement = PlayerHelper.getAdvancement(player, Objects.requireNonNull(ConfigProxy.CONFIG.getPortalLockingAdvancement(player)));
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
}
