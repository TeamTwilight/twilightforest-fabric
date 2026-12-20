package twilightforest.fabric;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.component.UseEffects;
import net.minecraft.world.phys.Vec2;
import tamaized.beanification.Autowired;
import tamaized.beanification.connector.fabric.RequiresEnv;
import twilightforest.TFCommon;
import twilightforest.client.event.ClientGameEvents;
import twilightforest.client.renderer.armor.TravellersArmorRenderer;
import twilightforest.events.HostileMountEvents;
import twilightforest.fabric.mixin.ClientInputAccessor;
import twilightforest.init.*;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.item.travellers_gear.TravellersArmorBeltItem;
import twilightforest.item.travellers_gear.TravellersGearLogic;
import twilightforest.item.travellers_gear.modifiers.TravellersModifier;
import twilightforest.network.*;
import twilightforest.tags.TFItemTags;

@Environment(EnvType.CLIENT)
public final class TFClientHooks {

	@Autowired
	@RequiresEnv(EnvType.CLIENT)
	private static ClientGameEvents clientGameEvents;

	public static void handleAgileRanger(Player player, ClientInput movementInput) {
		if (!(player instanceof LocalPlayer localPlayer))
			return;
		ItemStack leggingsStack = localPlayer.getItemBySlot(EquipmentSlot.LEGS);
		if (!TravellersModifiersManager.isModifierActive(localPlayer, leggingsStack, TravellersModifiersManager.AGILE_RANGER_MODIFIER))
			return;
		ItemStack stack = localPlayer.getUseItem();
		boolean isLegalItem = (stack.getItem() instanceof ProjectileWeaponItem || stack.is(TFItemTags.TRAVELLERS_AGILE_RANGER_WHITELISTED)) && !stack.is(TFItemTags.TRAVELLERS_AGILE_RANGER_BLACKLISTED);
		if (localPlayer.isUsingItem() && !localPlayer.isPassenger() && isLegalItem) {
			float movementModifier = localPlayer.getUseItem().getOrDefault(DataComponents.USE_EFFECTS, UseEffects.DEFAULT).speedMultiplier();
			if (movementModifier < 1E-5)
				return;
			((ClientInputAccessor) movementInput).tf$setMoveVector(movementInput.getMoveVector().scale(1 / movementModifier));
		}
	}

	public static void handleStraightAhead(Player player, ClientInput movementInput) {
		if (!(player instanceof LocalPlayer localPlayer))
			return;
		ItemStack bootsStack = localPlayer.getItemBySlot(EquipmentSlot.FEET);
		Double multiplier = bootsStack.get(TFDataComponents.STRAIGHT_AHEAD_MULTIPLIER.value());
		AttributeInstance attributeInstance = localPlayer.getAttributes().getInstance(Attributes.MOVEMENT_SPEED);
		if (attributeInstance == null)
			return;

		ClientInput input = localPlayer.input;
		if (!TravellersModifiersManager.isModifierActive(localPlayer, bootsStack, TravellersModifiersManager.STRAIGHT_AHEAD_MODIFIER) || multiplier == null || input.getMoveVector().y <= 0)
			multiplier = 1D;
		attributeInstance.addOrUpdateTransientModifier(new AttributeModifier(TFAttributeModifiers.STRAIGHT_AHEAD_ATTRIBUTE_MODIFIER_LOCATION, multiplier - 1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
		((ClientInputAccessor) movementInput).tf$setMoveVector(new Vec2((float) (input.getMoveVector().x / multiplier), input.getMoveVector().y));
	}

	public static void speedUpControlledWhileSneaking(Player player, ClientInput movementInput) {
		if (!(player instanceof LocalPlayer localPlayer) || !localPlayer.getAttachedOrCreate(TFDataAttachments.IS_GRADUALLY_GLIDING) || !localPlayer.isShiftKeyDown())
			return;
		((ClientInputAccessor) movementInput).tf$setMoveVector(localPlayer.input.getMoveVector().scale(5.0F));
	}

	public static void handleSidestep(Player player, ClientInput movementInput) {
		if (!(player instanceof LocalPlayer localPlayer) || !localPlayer.onGround())
			return;

		ClientInput input = localPlayer.input;
		boolean lastImpulseZero = localPlayer.getAttachedOrCreate(TFDataAttachments.LAST_HORIZONTAL_IMPULSE) == 0;
		boolean sameImpulseDirection = Math.signum(localPlayer.getAttachedOrCreate(TFDataAttachments.LAST_NON_ZERO_HORIZONTAL_IMPULSE)) == Math.signum(input.getMoveVector().x);
		int currentTime = localPlayer.tickCount;
		int lastWalkingTime = localPlayer.getAttachedOrCreate(TFDataAttachments.LAST_HORIZONTAL_WALKING_TIME);
		boolean hasDoubleTapped = currentTime - lastWalkingTime < 4;

		if (lastImpulseZero && sameImpulseDirection && hasDoubleTapped && input.getMoveVector().x != 0) {
			boolean isLeftSidestep = input.getMoveVector().x > 0;
			if (TravellersGearLogic.tryPerformSidestep(localPlayer, isLeftSidestep)) {
				localPlayer.connection.send(new ServerboundCustomPayloadPacket(new PerformSidestepPacket(isLeftSidestep)));
			}
		}

		localPlayer.setAttached(TFDataAttachments.LAST_HORIZONTAL_IMPULSE, input.getMoveVector().x);
		if (input.getMoveVector().x != 0) {
			localPlayer.setAttached(TFDataAttachments.LAST_HORIZONTAL_WALKING_TIME, currentTime);
			localPlayer.setAttached(TFDataAttachments.LAST_NON_ZERO_HORIZONTAL_IMPULSE, input.getMoveVector().x);
		}
	}

	public static void handleDoubleJump(KeyEvent keyEvent, int action) {
		if (!(Minecraft.getInstance().player instanceof LocalPlayer localPlayer) || ignoreKeyEvent(keyEvent, action, Minecraft.getInstance().options.keyJump))
			return;
		int lastJumpKeyPressTime = localPlayer.getAttachedOrCreate(TFDataAttachments.LAST_JUMP_KEY_PRESS_TIME);
		boolean pressedKey = action == InputConstants.PRESS;
		if (pressedKey)
			localPlayer.setAttached(TFDataAttachments.LAST_JUMP_KEY_PRESS_TIME, localPlayer.tickCount);
		boolean avoidCreativeFly = localPlayer.getAbilities().mayfly && localPlayer.tickCount - lastJumpKeyPressTime <= 6;
		if (pressedKey && !avoidCreativeFly && TravellersModifiersManager.isModifierActive(localPlayer, TravellersModifiersManager.DOUBLE_JUMP_MODIFIER)) {
			if (TravellersGearLogic.performDoubleJump(localPlayer)) {
				localPlayer.connection.send(new ServerboundCustomPayloadPacket(new PerformDoubleJumpPacket()));
			}
		}
	}

	private static boolean ignoreKeyEvent(KeyEvent keyEvent, int action, KeyMapping key) {
		return !key.matches(keyEvent) || action != InputConstants.PRESS || Minecraft.getInstance().gui.screen() != null;
	}

	public static void cycleItemDisplayMap(KeyEvent keyEvent, int action) {
		if (!(Minecraft.getInstance().player instanceof LocalPlayer localPlayer) || !TFKeyBinds.ITEM_DISPLAY_MAP_CYCLE_KEY.consumeClick())
			return;
		localPlayer.connection.send(new ServerboundCustomPayloadPacket(CycleMapSlotPacket.INSTANCE));
	}

	public static void swapHotbar(KeyEvent keyEvent, int action) {
		if (!TFKeyBinds.SWAP_HOTBAR_KEY.consumeClick())
			return;
		Player player = Minecraft.getInstance().player;
		if (!(player instanceof LocalPlayer localPlayer))
			return;
		ItemStack legArmor = localPlayer.getItemBySlot(EquipmentSlot.LEGS);
		ItemContainerContents containerContents = legArmor.get(DataComponents.CONTAINER);
		if (!TravellersArmorBeltItem.hasSwapHotbar(player, legArmor) || containerContents == null)
			return;
		localPlayer.connection.send(new ServerboundCustomPayloadPacket(SwapHotbarPacket.INSTANCE));
	}

	public static void toggleRedThreadVision(KeyEvent keyEvent, int action) {
		toggleBooleanDataAttachment(TFKeyBinds.RED_THREAD_VISION_KEY.consumeClick(), TravellersModifiersManager.RED_THREAD_VISION_MODIFIER, TFDataAttachments.TRAVELLERS_GOGGLES_RED_THREAD_VISION);
	}

	private static void toggleBooleanDataAttachment(boolean pressed, ResourceKey<TravellersModifier> modifier, AttachmentType<Boolean> attachment) {
		if (!pressed)
			return;

		Player player = Minecraft.getInstance().player;
		if (player == null || !TravellersModifiersManager.isModifierActive(player, modifier))
			return;

		boolean current = player.getAttachedOrCreate(attachment);
		player.setAttached(attachment, !current);
	}

	public static void renderGlovesInFirstPerson(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, PlayerRenderState renderState, HumanoidArm arm) {
		if (!TFCommon.config().getFirstPersonGloveOverlay())
			return;

		AvatarRenderState avatarRenderState = renderState.avatarRenderState;
		if (avatarRenderState == null)
			return;

		ItemStack chestStack = avatarRenderState.chestEquipment;
		if (!chestStack.has(TFDataComponents.TRAVELLERS_HAS_GLOVES.value()) || chestStack.has(TFDataComponents.EMPERORS_CLOTH.value()))
			return;

		TravellersArmorRenderer armorRenderer = TravellersArmorRenderer.getInstance();
		if (armorRenderer == null)
			return;

		AvatarRenderer<?> avatarRenderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(avatarRenderState);
		HumanoidModel<HumanoidRenderState> model = armorRenderer.getChestModel(chestStack, avatarRenderer.getModel());

		boolean rightArm = arm == HumanoidArm.RIGHT;
		ModelPart armPart = rightArm ? model.rightArm : model.leftArm;
		armPart.resetPose();
		armPart.visible = true;
		armPart.zRot = rightArm ? 0.1F : -0.1F;

		Identifier gloveLocation = TFCommon.prefix("textures/entity/equipment/humanoid/travellers.png");
		submitNodeCollector.submitModelPart(armPart, poseStack, RenderTypes.armorCutoutNoCull(gloveLocation), lightCoords, OverlayTexture.NO_OVERLAY, null);
	}

	public static void killVignette() {
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.level != null && TFDimension.DIMENSION_KEY.equals(minecraft.level.dimension())) {
			minecraft.gui.hud.vignetteBrightness = 0.0F;
		}

		if (minecraft.player != null && HostileMountEvents.isRidingUnfriendly(minecraft.player)) {
			minecraft.gui.hud.setOverlayMessage(Component.empty(), false);
		}
	}

	public static void handleStealth() {
		if (Minecraft.getInstance().level == null)
			return;
		for (Entity entity : Minecraft.getInstance().level.entitiesForRendering()) {
			if (!(entity instanceof Player player))
				continue;
			TravellersGearLogic.travellersStealth(player, player1 -> player1.setInvisible(true));
		}
	}

	public static void updateGradualGlideState() {
		LocalPlayer player = Minecraft.getInstance().player;
		if (player == null)
			return;
		boolean wasGraduallyGliding = player.getAttachedOrCreate(TFDataAttachments.IS_GRADUALLY_GLIDING);
		boolean shiftHeld = player.isShiftKeyDown();
		boolean isGraduallyGliding = TFCommon.config().getManualTravellersWingsGradualGlideDefault() == shiftHeld && player.getKnownMovement().y() < 0 && !player.onGround();
		if (isGraduallyGliding == wasGraduallyGliding)
			return;

		player.setAttached(TFDataAttachments.IS_GRADUALLY_GLIDING, isGraduallyGliding);
		player.connection.send(new ServerboundCustomPayloadPacket(new GradualGlidePacket(isGraduallyGliding, player.getUUID())));
	}

	public static boolean isZoomKeyHeld(Player player) {
		return TFKeyBinds.ZOOM_KEY.isDown() && !player.isScoping();
	}

	public static void endAuroraFrame() {
		clientGameEvents.auroraRenderer.endFrame();
	}
}
