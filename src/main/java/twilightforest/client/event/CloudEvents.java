package twilightforest.client.event;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.FilterMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ParticleStatus;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.Nullable;
import tamaized.beanification.Component;
import tamaized.beanification.PostConstruct;
import tamaized.beanification.connector.fabric.RequiresEnv;
import twilightforest.block.CloudBlock;
import twilightforest.client.renderer.TFWeatherRenderer;
import twilightforest.config.ConfigProxy;
import twilightforest.util.Vec2i;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Component
@RequiresEnv(EnvType.CLIENT)
public class CloudEvents {

	private final List<PrecipitationRenderHelper> RENDER_HELPER = new ArrayList<>();

	private @Nullable AbstractTexture rainTexture;
	private @Nullable AbstractTexture snowTexture;

	@PostConstruct
	private void setup() {
		ClientTickEvents.END_CLIENT_TICK.register(this::tickWeatherEffects);
	}

	record PrecipitationRenderHelper(BlockPos cloudPos, Biome.Precipitation precipitation, float precipitationLevel, int rainOnY) {
	}

	private void tickWeatherEffects(Minecraft client) {
		if (!client.isPaused()) {
			if (client.level != null && ConfigProxy.CONFIG.getClientCloudBlockPrecipitationDistance() > 0) { // Semi vanilla copy of the weather tick, but made to work with cloud blocks instead
				Vec3 vec3 = client.gameRenderer.mainCamera().position();
				if (client.level.getGameTime() % 10L == 0L) {
					RENDER_HELPER.clear();

					double camX = vec3.x();
					double camY = vec3.y();
					double camZ = vec3.z();

					int floorX = Mth.floor(camX);
					int floorY = Mth.floor(camY);
					int floorZ = Mth.floor(camZ);

					int renderDistance = client.options.weatherRadius().get();
					int precipitationDistance = ConfigProxy.CONFIG.getClientCloudBlockPrecipitationDistance();
					BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

					for (int roofZ = floorZ - renderDistance; roofZ <= floorZ + renderDistance; ++roofZ) {
						for (int roofX = floorX - renderDistance; roofX <= floorX + renderDistance; ++roofX) {
							int lastBadYLevel = Integer.MIN_VALUE;
							for (int roofY = floorY - renderDistance; roofY < floorY + precipitationDistance + renderDistance; roofY++) {
								boolean skipLoop = roofY == lastBadYLevel + 1; // Cloud can't rain if there is an invalid blockState right below it, so might as well skip the loop
								pos.set(roofX, roofY, roofZ);
								if (Heightmap.Types.MOTION_BLOCKING.isOpaque().test(client.level.getBlockState(pos)))
									lastBadYLevel = roofY; // Check if we skip next loop
								if (skipLoop)
									continue;

								if (client.level.getBlockState(pos).getBlock() instanceof CloudBlock cloudBlock) {
									Pair<Biome.Precipitation, Float> precipitationRainLevelPair = cloudBlock.getCurrentPrecipitation(pos, client.level, client.level.getRainLevel(1.0F));
									if (precipitationRainLevelPair.getLeft() == Biome.Precipitation.NONE)
										continue; // No rain no gain

									int highestRainyBlock = roofY;
									for (int y = roofY - 1; y > roofY - precipitationDistance; y--) {
										if (!Heightmap.Types.MOTION_BLOCKING.isOpaque().test(client.level.getBlockState(pos.atY(y))))
											highestRainyBlock = y;
										else
											break;
									}
									if (highestRainyBlock == roofY)
										continue;

									RENDER_HELPER.add(new PrecipitationRenderHelper(pos.immutable(), precipitationRainLevelPair.getLeft(), precipitationRainLevelPair.getRight(), highestRainyBlock));
								}
							}
						}
					}
					RENDER_HELPER.sort(Comparator.comparing(PrecipitationRenderHelper::precipitation));
				}

				if (!RENDER_HELPER.isEmpty()) {
					RandomSource randomsource = RandomSource.create(client.level.getGameTime() * 312987231L);
					BlockPos particlePos = null;
					int weatherRadius = client.options.weatherRadius().get();
					int weatherDiameter = 2 * weatherRadius + 1;
					int weatherArea = weatherDiameter * weatherDiameter;
					int particleCount = (int) (0.225F * weatherArea) / (client.options.particles().get() == ParticleStatus.DECREASED ? 2 : 1);

					boolean yetToMakeASound = true;
					BlockPos camPos = BlockPos.containing(vec3);

					List<Vec2i> particleChecks = new ArrayList<>();
					for (int i = 0; i < particleCount; ++i) {
						particleChecks.add(new Vec2i(randomsource.nextInt(weatherDiameter) - weatherRadius + camPos.getX(), randomsource.nextInt(weatherDiameter) - weatherRadius + camPos.getZ()));
					}

					for (PrecipitationRenderHelper helper : RENDER_HELPER) {
						if (helper.precipitation() == Biome.Precipitation.RAIN) {
							for (Vec2i vec2 : particleChecks) {
								if (vec2.x == helper.cloudPos().getX() && vec2.z == helper.cloudPos().getZ()) {
									BlockPos highestRainyPos = helper.cloudPos().atY(helper.rainOnY());
									if (!Heightmap.Types.MOTION_BLOCKING.isOpaque().test(client.level.getBlockState(highestRainyPos.below())))
										continue;

									if (yetToMakeASound && particlePos != null && randomsource.nextInt(3) < client.level.rainSoundTime++) {
										client.level.rainSoundTime = 0;
										if (particlePos.getY() > camPos.getY() + 1 && client.level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, camPos).getY() > Mth.floor((float) camPos.getY())) {
											client.level.playLocalSound(particlePos, SoundEvents.WEATHER_RAIN_ABOVE, SoundSource.WEATHER, 0.1F, 0.5F, false);
										} else {
											client.level.playLocalSound(particlePos, SoundEvents.WEATHER_RAIN, SoundSource.WEATHER, 0.2F, 1.0F, false);
										}
										yetToMakeASound = false;
									}

									if (highestRainyPos.getY() > client.level.getMinY() && highestRainyPos.getY() <= camPos.getY() + 10 && highestRainyPos.getY() >= camPos.getY() - 10) {
										particlePos = highestRainyPos.below();
										if (client.options.particles().get() == ParticleStatus.MINIMAL)
											break;

										double particleX = randomsource.nextDouble();
										double particleZ = randomsource.nextDouble();
										BlockState blockstate = client.level.getBlockState(particlePos);
										FluidState fluidstate = client.level.getFluidState(particlePos);
										VoxelShape voxelshape = blockstate.getCollisionShape(client.level, particlePos);
										double voxelMax = voxelshape.max(Direction.Axis.Y, particleX, particleZ);
										double fluidMax = fluidstate.getHeight(client.level, particlePos);
										double particleY = Math.max(voxelMax, fluidMax);
										ParticleOptions particleoptions = !fluidstate.is(FluidTags.LAVA) && !blockstate.is(Blocks.MAGMA_BLOCK) && !CampfireBlock.isLitCampfire(blockstate) ? ParticleTypes.RAIN : ParticleTypes.SMOKE;
										client.level.addParticle(particleoptions, (double) particlePos.getX() + particleX, (double) particlePos.getY() + particleY, (double) particlePos.getZ() + particleZ, 0.0D, 0.0D, 0.0D);
									}
								}
							}
						}
					}
				}
			}
		}
	}

	public void prepareTextures() {
		rainTexture = Minecraft.getInstance().getTextureManager().getTexture(TFWeatherRenderer.RAIN_TEXTURES);
		snowTexture = Minecraft.getInstance().getTextureManager().getTexture(TFWeatherRenderer.SNOW_TEXTURES);
	}

	public void renderPrecipitationClassic(RenderPass renderPass, LevelRenderState levelRenderState) {
		RenderPipeline pipeline = RenderPipelines.WEATHER;
		renderPrecipitation(renderPass, pipeline, levelRenderState);
	}

	public void renderPrecipitationOit(RenderPass renderPass, LevelRenderState levelRenderState, OitStage stage) {
		RenderPipeline pipeline = RenderPipelines.OIT_WEATHER.getPipeline(stage);
		renderPrecipitation(renderPass, pipeline, levelRenderState);
	}

	private void renderPrecipitation(RenderPass renderPass, RenderPipeline renderPipeline, LevelRenderState levelRenderState) {
		if (ConfigProxy.CONFIG.getClientCloudBlockPrecipitationDistance() > 0 && !RENDER_HELPER.isEmpty()) {
			Minecraft minecraft = Minecraft.getInstance();
			if (minecraft.level == null)
				return;
			float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
			int ticks = (int) (minecraft.level.getGameTime() & 131071L);

			Vec3 vec3 = levelRenderState.cameraRenderState.pos;
			double camX = vec3.x();
			double camY = vec3.y();
			double camZ = vec3.z();

			int floorY = Mth.floor(camY);

			int renderDistance = minecraft.options.weatherRadius().get();

			float fullTick = (float) ticks + partialTick;
			BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
			ByteBufferBuilder byteBufferBuilder = ByteBufferBuilder.exactlySized(RENDER_HELPER.size() * DefaultVertexFormat.PARTICLE.getVertexSize() * 4);
			BufferBuilder bufferBuilder = new BufferBuilder(byteBufferBuilder, PrimitiveTopology.QUADS, DefaultVertexFormat.PARTICLE);
			int rainColumns = 0;
			int snowColumns = 0;

			for (PrecipitationRenderHelper helper : RENDER_HELPER) {
				BlockPos pos = helper.cloudPos();
				int roofX = pos.getX();
				int roofZ = pos.getZ();

				int botY = Math.max(helper.rainOnY(), floorY - renderDistance);
				int topY = Math.min(pos.getY(), floorY + renderDistance);
				if (topY - botY <= 0)
					continue;

				double xDiff = (double) roofX + 0.5D - camX;
				double zDiff = (double) roofZ + 0.5D - camZ;
				double columnDistance = Math.sqrt(xDiff * xDiff + zDiff * zDiff);
				double rainX = columnDistance == 0.0D ? 0.0D : -zDiff / columnDistance * 0.5D;
				double rainZ = columnDistance == 0.0D ? 0.0D : xDiff / columnDistance * 0.5D;

				RandomSource random = RandomSource.create((long) roofX * roofX * 3121 + roofX * 45238971L ^ (long) roofZ * roofZ * 418711 + roofZ * 13761L);
				if (helper.precipitation() == Biome.Precipitation.RAIN) {
					int offset = ticks + roofX * roofX * 3121 + roofX * 45238971 + roofZ * roofZ * 418711 + roofZ * 13761 & 31;
					float uvOffset = -((float) offset + partialTick) / 32.0F * (3.0F + random.nextFloat());
					float distance = (float) (columnDistance / (double) renderDistance);
					float alpha = ((1.0F - distance * distance) * 0.5F + 0.5F) * helper.precipitationLevel();
					mutableBlockPos.set(roofX, Math.max(helper.rainOnY(), floorY), roofZ);
					int lightCoords = LightCoordsUtil.getLightCoords(minecraft.level, mutableBlockPos);

					bufferBuilder.addVertex((float) (roofX - camX - rainX + 0.5D), (float) (topY - camY), (float) (roofZ - camZ - rainZ + 0.5D)).setUv(0.0F, (float) botY * 0.25F + uvOffset).setColor(1.0F, 1.0F, 1.0F, alpha).setLight(lightCoords);
					bufferBuilder.addVertex((float) (roofX - camX + rainX + 0.5D), (float) (topY - camY), (float) (roofZ - camZ + rainZ + 0.5D)).setUv(1.0F, (float) botY * 0.25F + uvOffset).setColor(1.0F, 1.0F, 1.0F, alpha).setLight(lightCoords);
					bufferBuilder.addVertex((float) (roofX - camX + rainX + 0.5D), (float) (botY - camY), (float) (roofZ - camZ + rainZ + 0.5D)).setUv(1.0F, (float) topY * 0.25F + uvOffset).setColor(1.0F, 1.0F, 1.0F, alpha).setLight(lightCoords);
					bufferBuilder.addVertex((float) (roofX - camX - rainX + 0.5D), (float) (botY - camY), (float) (roofZ - camZ - rainZ + 0.5D)).setUv(0.0F, (float) topY * 0.25F + uvOffset).setColor(1.0F, 1.0F, 1.0F, alpha).setLight(lightCoords);
					rainColumns++;
				} else if (helper.precipitation() == Biome.Precipitation.SNOW) {
					float offset = -((float) (ticks & 511) + partialTick) / 512.0F;
					float uOffset = (float) (random.nextDouble() + (double) fullTick * 0.01D * (double) ((float) random.nextGaussian()));
					float vOffset = (float) (random.nextDouble() + (double) (fullTick * (float) random.nextGaussian()) * 0.001D);
					float distance = (float) (columnDistance / (double) renderDistance);
					float alpha = ((1.0F - distance * distance) * 0.3F + 0.5F) * helper.precipitationLevel();
					mutableBlockPos.set(roofX, Math.max(helper.rainOnY(), floorY), roofZ);

					int lightCoords = LightCoordsUtil.getLightCoords(minecraft.level, mutableBlockPos);
					int u = lightCoords & '\uffff';
					int v = lightCoords >> 16 & '\uffff';
					u = (u * 3 + 240) / 4;
					v = (v * 3 + 240) / 4;

					bufferBuilder.addVertex((float) (roofX - camX - rainX + 0.5D), (float) (topY - camY), (float) (roofZ - camZ - rainZ + 0.5D)).setUv(0.0F + uOffset, (float) botY * 0.25F + offset + vOffset).setColor(1.0F, 1.0F, 1.0F, alpha).setUv2(u, v);
					bufferBuilder.addVertex((float) (roofX - camX + rainX + 0.5D), (float) (topY - camY), (float) (roofZ - camZ + rainZ + 0.5D)).setUv(1.0F + uOffset, (float) botY * 0.25F + offset + vOffset).setColor(1.0F, 1.0F, 1.0F, alpha).setUv2(u, v);
					bufferBuilder.addVertex((float) (roofX - camX + rainX + 0.5D), (float) (botY - camY), (float) (roofZ - camZ + rainZ + 0.5D)).setUv(1.0F + uOffset, (float) topY * 0.25F + offset + vOffset).setColor(1.0F, 1.0F, 1.0F, alpha).setUv2(u, v);
					bufferBuilder.addVertex((float) (roofX - camX - rainX + 0.5D), (float) (botY - camY), (float) (roofZ - camZ - rainZ + 0.5D)).setUv(0.0F + uOffset, (float) topY * 0.25F + offset + vOffset).setColor(1.0F, 1.0F, 1.0F, alpha).setUv2(u, v);
					snowColumns++;
				}
			}

			try (byteBufferBuilder; MeshData mesh = bufferBuilder.build()) {
				if (mesh != null)
					drawPrecipitation(renderPass, renderPipeline, mesh, rainColumns, snowColumns);
			}
		}
	}

	private void drawPrecipitation(RenderPass renderPass, RenderPipeline renderPipeline, MeshData mesh, int rainColumns, int snowColumns) {
		Minecraft minecraft = Minecraft.getInstance();
		GpuDevice device = RenderSystem.getDevice();
		RenderSystem.AutoStorageIndexBuffer indices = RenderSystem.getSequentialBuffer(mesh.drawState().primitiveTopology());
		GpuBuffer indexBuffer = indices.getBuffer(mesh.drawState().indexCount());
		GpuBufferSlice dynamicTransforms = RenderSystem.getDynamicUniforms().writeTransform(RenderSystem.getModelViewMatrixCopy());

		try (GpuBuffer vertexBuffer = device.createBuffer(() -> "Twilight Forest cloud precipitation vertices", GpuBuffer.USAGE_VERTEX, mesh.vertexBuffer())) {
			renderPass.setPipeline(RenderSystem.getCompiledPipeline(renderPipeline));
			RenderSystem.bindDefaultUniforms(renderPass);
			renderPass.setUniform("DynamicTransforms", dynamicTransforms);
			renderPass.setUniform("Sampler2", minecraft.gameRenderer.lightmap(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
			renderPass.setIndexBuffer(indexBuffer, indices.type());
			renderPass.setVertexBuffer(0, vertexBuffer.slice());
			drawColumns(renderPass, rainTexture, 0, rainColumns);
			drawColumns(renderPass, snowTexture, rainColumns, snowColumns);
		}
	}

	private void drawColumns(RenderPass renderPass, AbstractTexture texture, int startColumn, int columnCount) {
		renderPass.setUniform("Sampler0", texture.getTextureView(), texture.getSampler());
		renderPass.drawIndexed(columnCount * 6, 1, startColumn * 6, 0, 0);
	}
}
