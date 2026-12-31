package twilightforest.asmhooks;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.component.UseEffects;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import tamaized.beanification.Autowired;
import tamaized.beanification.connector.fabric.RequiresEnv;
import twilightforest.TFCommon;
import twilightforest.client.TwilightForestRenderInfo;
import twilightforest.client.event.ClientGameEvents;
import twilightforest.client.event.CloudEvents;
import twilightforest.client.renderer.armor.TravellersArmorRenderer;
import twilightforest.config.ConfigProxy;
import twilightforest.events.HostileMountEvents;
import twilightforest.fabric.mixin.ClientInputAccessor;
import twilightforest.init.*;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.item.EnderBowItem;
import twilightforest.item.IceBowItem;
import twilightforest.item.SeekerBowItem;
import twilightforest.item.TripleBowItem;
import twilightforest.item.travellers_gear.TravellersArmorBeltItem;
import twilightforest.item.travellers_gear.TravellersGearLogic;
import twilightforest.item.travellers_gear.modifiers.TravellersModifier;
import twilightforest.network.*;
import twilightforest.tags.TFBlockTags;
import twilightforest.tags.TFItemTags;

@Environment(EnvType.CLIENT)
public final class ClientHooks {

	@Autowired
	@RequiresEnv(EnvType.CLIENT)
	private static CloudEvents cloudEvents;

	@Autowired
	@RequiresEnv(EnvType.CLIENT)
	private static ClientGameEvents clientGameEvents;

	public static final RenderStateDataKey<Boolean> HIDE_HEAD_KEY = RenderStateDataKey.create(() -> "hide_head");

	public static double slowZoomSensitivity(double o) {
		Player player = Minecraft.getInstance().player;
		if (Minecraft.getInstance().options.smoothCamera || player == null)
			return o;
		ItemStack headStack = player.getItemBySlot(EquipmentSlot.HEAD);
		Float zoomModifier = headStack.get(TFDataComponents.ZOOM_ABILITY_MODIFIER.value());
		if (zoomModifier == null || !isZoomKeyHeld(player))
			return  o;
		double mod = 0.5D - 1 / (6 * o);
		double fovMod = zoomModifier + 0.05F;
		return mod * o / fovMod;
	}

	public static void setHeadVisibility(ModelFeatureRenderer.Submit<?> submit, boolean visible) {
		if (!(submit.model() instanceof HeadedModel headed) || !(submit.state() instanceof EntityRenderState state) || !Boolean.TRUE.equals(state.getData(HIDE_HEAD_KEY)))
			return;
		headed.getHead().visible = visible;
	}

	public static void prepareTranslucents(LevelRenderState levelRenderState, CameraRenderState cameraRenderState) {
		if (Minecraft.getInstance().level.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE))
			TwilightForestRenderInfo.prepare(levelRenderState, cameraRenderState.pos);
		cloudEvents.prepareTextures();
	}

	public static boolean renderSky(LevelRenderState levelRenderState, SkyRenderState skyRenderState, GpuBufferSlice skyFog) {
		return !Minecraft.getInstance().level.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE) || !TwilightForestRenderInfo.renderSky(levelRenderState, skyRenderState, skyFog);
	}

	public static boolean renderWeather(RenderPass renderPass) {
		return !Minecraft.getInstance().level.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE) || !TwilightForestRenderInfo.renderSnowAndRain(renderPass);
	}

	public static boolean renderWeatherOit(RenderPass renderPass, OitStage stage) {
		return !Minecraft.getInstance().level.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE) || !TwilightForestRenderInfo.renderSnowAndRainOit(stage, renderPass);
	}

	public static void renderAfterWeather(RenderPass renderPass, LevelRenderState levelRenderState) {
		cloudEvents.renderPrecipitationClassic(renderPass, levelRenderState);
		clientGameEvents.renderAurora(renderPass, levelRenderState);
	}

	public static void renderOitTranslucents(RenderPass renderPass, OitStage stage, LevelRenderState levelRenderState) {
		cloudEvents.renderPrecipitationOit(renderPass, levelRenderState, stage);
	}

	public static void renderGlovesInFirstPerson(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, PlayerRenderState renderState, HumanoidArm arm) {
		if (!ConfigProxy.CONFIG.getFirstPersonGloveOverlay())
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
		boolean isGraduallyGliding = ConfigProxy.CONFIG.getManualTravellersWingsGradualGlideDefault() == shiftHeld && player.getKnownMovement().y() < 0 && !player.onGround();
		if (isGraduallyGliding == wasGraduallyGliding)
			return;

		player.setAttached(TFDataAttachments.IS_GRADUALLY_GLIDING, isGraduallyGliding);
		player.connection.send(new ServerboundCustomPayloadPacket(new GradualGlidePacket(isGraduallyGliding, player.getUUID())));
	}

	public static void endAuroraFrame() {
		clientGameEvents.auroraRenderer.endFrame();
	}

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

	public static void wipeOreMeterOnLeftClick(LocalPlayer player) {
		ItemStack item = player.getItemInHand(InteractionHand.MAIN_HAND);
		if (item.is(TFItems.ORE_METER.value()) && (item.has(TFDataComponents.ORE_DATA.value()) || item.has(TFDataComponents.ORE_FILTER.value()))) {
			ClientPlayNetworking.send(new WipeOreMeterPacket(InteractionHand.MAIN_HAND));
			item.remove(TFDataComponents.ORE_DATA.value());
			item.remove(TFDataComponents.ORE_FILTER.value());
			player.level().playSound(player, player.blockPosition(), TFSounds.ORE_METER_CLEAR.value(), SoundSource.PLAYERS, 1.25F, player.level().getRandom().nextFloat() * 0.2F + 0.6F);
		}
	}

	public static boolean isZoomKeyHeld(Player player) {
		return TFKeyBinds.ZOOM_KEY.isDown() && !player.isScoping();
	}

	public static float updateBowFOV(float o, AbstractClientPlayer player, float modifier) {
		if (player.isUsingItem()) {
			Item useItem = player.getUseItem().getItem();
			if (useItem instanceof TripleBowItem || useItem instanceof EnderBowItem || useItem instanceof IceBowItem || useItem instanceof SeekerBowItem) {
				float f = player.getTicksUsingItem() / 20.0F;
				f = f > 1.0F ? 1.0F : f * f;
				return (float) Mth.lerp(Minecraft.getInstance().options.fovEffectScale().get(), 1.0F, (modifier * (1.0F - f * 0.15F)));
			}
		}
		return o;
	}

	public static float excludeStraightAheadFromFov(float o, AbstractClientPlayer player, float modifier, float scale) {
		AttributeInstance attributeInstance = player.getAttributes().getInstance(Attributes.MOVEMENT_SPEED);
		if (attributeInstance == null)
			return o;
		AttributeModifier straightAheadModifier = attributeInstance.getModifier(TFAttributeModifiers.STRAIGHT_AHEAD_ATTRIBUTE_MODIFIER_LOCATION);
		if (straightAheadModifier == null || straightAheadModifier.amount() == 0)
			return o;
		float walkingSpeed = player.getAbilities().getWalkingSpeed();
		if (walkingSpeed == 0)
			return o;

		float speed = (float) attributeInstance.getValue();
		float speedWithoutModifier = speed / (1.0F + (float) straightAheadModifier.amount());
		float ratio = (speedWithoutModifier / walkingSpeed + 1.0F) / (speed / walkingSpeed + 1.0F);
		return o + scale * modifier * (ratio - 1.0F);
	}

	public static float updateZoomState(float o, AbstractClientPlayer player) {
		if (!(player instanceof LocalPlayer localPlayer))
			return o;
		float newModifier = o;
		boolean wasUsingZoom = localPlayer.getAttachedOrCreate(TFDataAttachments.IS_USING_GOGGLES_ZOOM_MODIFIER);
		ItemStack headStack = localPlayer.getItemBySlot(EquipmentSlot.HEAD);
		Float zoomModifier = headStack.get(TFDataComponents.ZOOM_ABILITY_MODIFIER.value());
		boolean isUsingZoom = isZoomKeyHeld(localPlayer) && TravellersModifiersManager.isModifierActive(localPlayer, headStack, TravellersModifiersManager.ZOOM_ABILITY) && zoomModifier != null;
		if (isUsingZoom)
			newModifier = newModifier * zoomModifier;
		if (isUsingZoom == wasUsingZoom)
			return newModifier;

		localPlayer.setAttached(TFDataAttachments.IS_USING_GOGGLES_ZOOM_MODIFIER, isUsingZoom);
		localPlayer.playSound(isUsingZoom ? TFSounds.GOGGLES_ZOOM_IN.value() : TFSounds.GOGGLES_ZOOM_OUT.value());
		localPlayer.connection.send(new ServerboundCustomPayloadPacket(new GogglesZoomPacket(isUsingZoom, localPlayer.getUUID())));
		return newModifier;
	}

	public static boolean addBreakingBlockEffects(boolean o, ClientLevel level, BlockPos blockPos, Direction direction, BlockState blockState) {
		if (blockState.is(TFBlockTags.CLOUDS)) {
			if (level.getRandom().nextBoolean()) {
				BlockState blockstate = level.getBlockState(blockPos);
				if (blockstate.getRenderShape() != RenderShape.INVISIBLE) {
					int posX = blockPos.getX();
					int posY = blockPos.getY();
					int posZ = blockPos.getZ();

					AABB aabb = blockstate.getShape(level, blockPos).bounds();
					double x = (double) posX + level.getRandom().nextDouble() * (aabb.maxX - aabb.minX - (double) 0.2F) + (double) 0.1F + aabb.minX;
					double y = (double) posY + level.getRandom().nextDouble() * (aabb.maxY - aabb.minY - (double) 0.2F) + (double) 0.1F + aabb.minY;
					double z = (double) posZ + level.getRandom().nextDouble() * (aabb.maxZ - aabb.minZ - (double) 0.2F) + (double) 0.1F + aabb.minZ;

					if (direction == Direction.DOWN)
						y = (double) posY + aabb.minY - (double) 0.1F;
					if (direction == Direction.UP)
						y = (double) posY + aabb.maxY + (double) 0.1F;

					if (direction == Direction.NORTH)
						z = (double) posZ + aabb.minZ - (double) 0.1F;
					if (direction == Direction.SOUTH)
						z = (double) posZ + aabb.maxZ + (double) 0.1F;

					if (direction == Direction.WEST)
						x = (double) posX + aabb.minX - (double) 0.1F;
					if (direction == Direction.EAST)
						x = (double) posX + aabb.maxX + (double) 0.1F;

					Particle particle = Minecraft.getInstance().particleEngine.createParticle(TFParticleType.CLOUD_PUFF.value(), x, y, z, (double) direction.getStepX() * 0.01D, (double) direction.getStepY() * 0.01D, (double) direction.getStepZ() * 0.01D);
					if (particle == null)
						return true;
					Minecraft.getInstance().particleEngine.add(particle);
				}
			}
			return false;
		}
		return o;
	}

	public static boolean addDestroyBlockEffects(boolean o, ClientLevel level, BlockPos blockPos, BlockState blockState) {
		if (blockState.is(TFBlockTags.CLOUDS)) {
			blockState.getShape(level, blockPos).forAllBoxes((boxX, boxY, boxZ, boxX1, boxY1, boxZ1) -> {
				double xSize = Math.min(1.0D, boxX1 - boxX);
				double ySize = Math.min(1.0D, boxY1 - boxY);
				double zSize = Math.min(1.0D, boxZ1 - boxZ);

				int xMax = Math.max(2, Mth.ceil(xSize / 0.25D));
				int yMax = Math.max(2, Mth.ceil(ySize / 0.25D));
				int zMax = Math.max(2, Mth.ceil(zSize / 0.25D));

				for (int xSlice = 0; xSlice < xMax; ++xSlice) {
					if (level.getRandom().nextInt(3) == 1)
						continue;
					for (int ySlice = 0; ySlice < yMax; ++ySlice) {
						if (level.getRandom().nextInt(3) == 1)
							continue;
						for (int zSlice = 0; zSlice < zMax; ++zSlice) {
							if (level.getRandom().nextInt(3) == 1)
								continue;

							double speedX = ((double) xSlice + 0.5D) / (double) xMax;
							double speedY = ((double) ySlice + 0.5D) / (double) yMax;
							double speedZ = ((double) zSlice + 0.5D) / (double) zMax;

							double x = speedX * xSize + boxX;
							double y = speedY * ySize + boxY;
							double z = speedZ * zSize + boxZ;

							speedX = (speedX - 0.5D) * 0.05D;
							speedY = (speedY - 0.5D) * 0.05D;
							speedZ = (speedZ - 0.5D) * 0.05D;

							Particle particle = Minecraft.getInstance().particleEngine.createParticle(TFParticleType.CLOUD_PUFF.value(), (double) blockPos.getX() + x, (double) blockPos.getY() + y, (double) blockPos.getZ() + z, speedX, speedY, speedZ);
							if (particle == null)
								return;
							Minecraft.getInstance().particleEngine.add(particle);
						}
					}
				}
			});
			return false;
		}
		return o;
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
}
