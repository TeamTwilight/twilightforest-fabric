package twilightforest.client.event;

import com.ibm.icu.text.RuleBasedNumberFormat;
import com.mojang.blaze3d.vertex.*;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.SplashRenderer;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.client.event.*;
import tamaized.beanification.PostConstruct;
import tamaized.beanification.connector.fabric.RequiresEnv;
import twilightforest.TFCommon;
import tamaized.beanification.Autowired;
import twilightforest.block.GiantBlock;
import twilightforest.block.MiniatureStructureBlock;
import twilightforest.block.entity.GrowingBeanstalkBlockEntity;
import twilightforest.client.*;
import twilightforest.client.renderer.AuroraRenderer;
import twilightforest.client.renderer.TFSkyRenderer;
import twilightforest.client.renderer.TFWeatherRenderer;
import twilightforest.client.renderer.entity.MagicPaintingRenderer;
import twilightforest.config.TFConfig;
import twilightforest.fabric.TFClientEvents;
import twilightforest.item.mapdata.MapDataManager;
import twilightforest.tags.TFItemTags;
import twilightforest.events.HostileMountEvents;
import twilightforest.init.*;
import twilightforest.item.*;
import twilightforest.util.HolderMatcher;

import java.time.LocalDate;
import java.time.Month;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

@RequiresEnv(EnvType.CLIENT)
@tamaized.beanification.Component
public class ClientGameEvents {
	private final VoxelShape GIANT_BLOCK = Shapes.box(0.0D, 0.0D, 0.0D, 4.0D, 4.0D, 4.0D);
	private final MutableComponent WIP_TEXT = Component.translatable("misc.twilightforest.wip").withStyle(ChatFormatting.RED);
	private final MutableComponent EMPERORS_CLOTH_TOOLTIP = Component.translatable("item.twilightforest.emperors_cloth.desc").withStyle(ChatFormatting.GRAY);

	public static int time = 0;
	private float shakeIntensity = 0.0F;

	private int aurora = 0;
	private int lastAurora = 0;
	private final AuroraRenderer auroraRenderer = new AuroraRenderer();

	@Autowired
	@RequiresEnv(EnvType.CLIENT)
	private HolderMatcher holderMatcher;

	@SuppressWarnings("DuplicatedCode")
	@PostConstruct
	private void setup() {
		ItemTooltipCallback.EVENT.register(this::addCustomTooltips);
		ClientTickEvents.END_CLIENT_TICK.register(this::clientTick);
		ScreenEvents.AFTER_INIT.register(this::customizeSplashes);
		ScreenEvents.AFTER_INIT.register((_, screen, _, _) -> ScreenEvents.remove(screen).register(this::clearEntityRenderUtilMap));
		TFClientEvents.RENDER_FRAME_POST.register(this::endAuroraFrame);
		TFClientEvents.RENDER_FRAME_PRE.register(this::killVignette);
		HudElementRegistry.replaceElement(VanillaHudElements.MOUNT_HEALTH, hudElement -> (graphics, deltaTracker) -> this.removeHostileMountHealth(hudElement, graphics, deltaTracker));
		LevelRenderEvents.BEFORE_BLOCK_OUTLINE.register(this::renderGiantBlockOutlines);
		bus.addListener(this::shakeCamera);
		ItemTooltipCallback.EVENT.register(this::translateBookAuthor);

		ClientTickEvents.END_CLIENT_TICK.register(LockedBiomeToastHandler::tickLockedToastLogic);

		LevelExtractionEvents.END_EXTRACTION.register(TFSkyRenderer::extractLevelRender);
		LevelExtractionEvents.END_EXTRACTION.register(TFWeatherRenderer::extractUrGhastRain);

		ClientPlayConnectionEvents.DISCONNECT.register(MapDataManager::clearCache);
	}

	private void customizeSplashes(Minecraft client, Screen screen, int scaledWidth, int scaledHeight) {
		if (screen instanceof TitleScreen title) {
			SplashRenderer renderer = title.splash;
			if (renderer != null) {
				LocalDate date = LocalDate.now();
				if (date.getMonth() == Month.AUGUST && date.getDayOfMonth() == 19) {
					RuleBasedNumberFormat formatter = new RuleBasedNumberFormat(Locale.US, RuleBasedNumberFormat.ORDINAL);
					renderer.splash = Component.literal(String.format("Happy %s birthday to the Twilight Forest!", formatter.format(date.getYear() - 2011)));
				}
			}
		}
	}

	private void clearEntityRenderUtilMap(Screen screen) {
		EntityCache.clearCache();
	}

	/**
	 * Stop the game from rendering the mount health for unfriendly creatures
	 */
	private void removeHostileMountHealth(HudElement hudElement, GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
		if (HostileMountEvents.isRidingUnfriendly(Objects.requireNonNull(Minecraft.getInstance().player))) {
			return;
		}
		hudElement.extractRenderState(graphics, deltaTracker);
	}

	public void renderAurora(RenderPass renderPass, LevelRenderState levelRenderState) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.level == null)
			return;

		if (aurora > 0 || lastAurora > 0) {
			try (ByteBufferBuilder builder = ByteBufferBuilder.exactlySized(DefaultVertexFormat.POSITION_COLOR.getVertexSize() * 4)) {
				BufferBuilder buffer = new BufferBuilder(builder, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);

				final float scale = 2048F * (mc.options.getEffectiveRenderDistance() * 16F / 32F);
				Vec3 pos = levelRenderState.cameraRenderState.pos;
				float y = (float) (256F - pos.y());
				buffer.addVertex(-scale, y, scale).setColor(1F, 1F, 1F, 1F);
				buffer.addVertex(-scale, y, -scale).setColor(1F, 1F, 1F, 1F);
				buffer.addVertex(scale, y, -scale).setColor(1F, 1F, 1F, 1F);
				buffer.addVertex(scale, y, scale).setColor(1F, 1F, 1F, 1F);

				float alpha = Mth.lerp(mc.getDeltaTracker().getGameTimeDeltaTicks(), lastAurora, aurora) / 60F * 0.5F;
				auroraRenderer.draw(
					renderPass,
					buffer.buildOrThrow(),
					alpha,
					Mth.abs((int) mc.level.getBiomeManager().biomeZoomSeed),
					(float) pos.x(),
					(float) pos.y(),
					(float) pos.z()
				);
			}
		}
	}

	private void endAuroraFrame() {
		auroraRenderer.endFrame();
	}

	private void killVignette() {
		Minecraft minecraft = Minecraft.getInstance();
		// only fire if we're in the twilight forest
		if (minecraft.level != null && TFDimension.DIMENSION_KEY.equals(minecraft.level.dimension())) {
			minecraft.gui.hud.vignetteBrightness = 0.0F;
		}

		if (minecraft.player != null && HostileMountEvents.isRidingUnfriendly(minecraft.player)) {
			minecraft.gui.hud.setOverlayMessage(Component.empty(), false);
		}
	}

	private void clientTick(Minecraft client) {
		if (!client.isPaused()) {
			time++;

			lastAurora = aurora;
			if (client.level != null && client.getCameraEntity() != null && !TFConfig.getValidAuroraBiomes(client.level.registryAccess()).isEmpty()) {
				RegistryAccess access = client.level.registryAccess();
				Holder<Biome> biome = client.level.getBiome(client.getCameraEntity().blockPosition());
				if (TFConfig.getValidAuroraBiomes(access).stream().anyMatch(c -> holderMatcher.match(c, biome)))
					aurora++;
				else
					aurora--;
				aurora = Mth.clamp(aurora, 0, 60);
			} else {
				aurora = 0;
			}

			BugModelAnimationHelper.animate();

			if (client.level != null) {
				if (client.level.getSkyFlashTime() > 0) {
					MagicPaintingRenderer.lastLightning = client.level.getGameTime();
				}

				if (TFConfig.firstPersonEffects && client.player != null) {
					HashSet<ChunkPos> chunksInRange = new HashSet<>();
					for (int x = -16; x <= 16; x += 16) {
						for (int z = -16; z <= 16; z += 16) {
							chunksInRange.add(new ChunkPos((int) (client.player.getX() + x) >> 4, (int) (client.player.getZ() + z) >> 4));
						}
					}
					for (ChunkPos pos : chunksInRange) {
						if (client.level.getChunk(pos.x(), pos.z(), ChunkStatus.FULL, false) != null) {
							List<BlockEntity> beanstalksInChunk = client.level.getChunk(pos.x(), pos.z()).getBlockEntities().values().stream()
								.filter(blockEntity -> blockEntity instanceof GrowingBeanstalkBlockEntity beanstalkBlock && beanstalkBlock.isBeanstalkRumbling())
								.toList();
							if (!beanstalksInChunk.isEmpty()) {
								BlockEntity beanstalk = beanstalksInChunk.getFirst();
								Player player = client.player;
								shakeIntensity = (float) (1.0F - client.player.distanceToSqr(Vec3.atCenterOf(beanstalk.getBlockPos())) / Math.pow(16, 2));
								if (shakeIntensity > 0) {
									player.snapTo(player.getX(), player.getY(), player.getZ(),
										player.getYRot() + (player.getRandom().nextFloat() - 0.5F) * shakeIntensity,
										player.getXRot() + (player.getRandom().nextFloat() * 2.5F - 1.25F) * shakeIntensity);
									shakeIntensity = 0.0F;
									break;
								}
							}
						}
					}
				}
			}
		}
	}

	private void shakeCamera(ViewportEvent.ComputeCameraAngles event) {
		if (TFConfig.firstPersonEffects && !Minecraft.getInstance().isPaused() && shakeIntensity > 0 && Minecraft.getInstance().player != null) {
			event.setYaw(Mth.lerp(event.getPartialTick(), event.getYaw(), event.getYaw() + (Minecraft.getInstance().player.getRandom().nextFloat() * 2F - 1F) * shakeIntensity));
			event.setPitch(Mth.lerp(event.getPartialTick(), event.getPitch(), event.getPitch() + (Minecraft.getInstance().player.getRandom().nextFloat() * 2F - 1F) * shakeIntensity));
			event.setRoll(Mth.lerp(event.getPartialTick(), event.getRoll(), event.getRoll() + (Minecraft.getInstance().player.getRandom().nextFloat() * 2F - 1F) * shakeIntensity));
			shakeIntensity = 0F;
		}
	}

	private void addCustomTooltips(ItemStack stack, Item.TooltipContext tooltipContext, TooltipFlag tooltipFlag, List<Component> lines) {
		if (stack.has(TFDataComponents.EMPERORS_CLOTH.value())) {
			lines.add(1, EMPERORS_CLOTH_TOOLTIP);
		}

		if (stack.is(TFItemTags.WIP)) {
			lines.add(WIP_TEXT);
		}
	}

	private void translateBookAuthor(ItemStack stack, Item.TooltipContext tooltipContext, TooltipFlag tooltipFlag, List<Component> lines) {
		if (stack.getItem() instanceof WrittenBookItem && stack.has(DataComponents.WRITTEN_BOOK_CONTENT)) {
			if (stack.has(TFDataComponents.TRANSLATABLE_BOOK.value())) {
				for (int i = 0; i < lines.size(); i++) {
					Component component = lines.get(i);
					if (component.toString().contains("book.byAuthor")) {
						lines.set(i, (Component.translatable("book.byAuthor", Component.translatable(TFCommon.ID + ".book.author"))).withStyle(component.getStyle()));
					}
				}
			}
		}
	}

	private boolean renderGiantBlockOutlines(LevelRenderContext context, BlockOutlineRenderState blockOutlineRenderState) {
		BlockPos pos = blockOutlineRenderState.pos();
		BlockState state = Minecraft.getInstance().level.getBlockState(pos);

		if (state.getBlock() instanceof MiniatureStructureBlock) {
			return false;
		}

		LocalPlayer player = Minecraft.getInstance().player;
		if (player != null && (player.getMainHandItem().getItem() instanceof GiantPickItem || (player.getMainHandItem().getItem() instanceof BlockItem blockItem && blockItem.getBlock() instanceof GiantBlock))) {
			if (!state.isAir() && player.level().getWorldBorder().isWithinBounds(pos)) {
				BlockPos offsetPos = new BlockPos(pos.getX() & ~0b11, pos.getY() & ~0b11, pos.getZ() & ~0b11);
				Vec3 xyz = Vec3.atLowerCornerOf(offsetPos).subtract(context.levelState().cameraRenderState.pos);
				int outlineColor = blockOutlineRenderState.highContrast() ? 0xff_57_ff_e1 : 0x66_00_00_00;
				context.poseStack().pushPose();
				context.poseStack().translate(xyz.x(), xyz.y(), xyz.z());
				context.submitNodeCollector().submitShapeOutline(
					context.poseStack(),
					GIANT_BLOCK,
					RenderTypes.lines(),
					outlineColor,
					Minecraft.getInstance().gameRenderer.gameRenderState().windowRenderState.appropriateLineWidth,
					blockOutlineRenderState.isTranslucent()
				);
				context.poseStack().popPose();
			}
			return false;
		}
		return true;
	}
}
