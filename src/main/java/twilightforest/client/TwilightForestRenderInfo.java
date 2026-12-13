package twilightforest.client;

import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import twilightforest.TFCommon;
import twilightforest.client.renderer.TFSkyRenderer;
import twilightforest.client.renderer.TFWeatherRenderer;

public class TwilightForestRenderInfo {

	public static final Identifier SKY_RENDERER = TFCommon.prefix("renderer");
	public static final Identifier WEATHER_RENDERER = TFCommon.prefix("weather");

	private static final TFWeatherRenderer weatherRenderer = new TFWeatherRenderer();
	private static @Nullable TFSkyRenderer skyRenderer;

	public static boolean renderSky(LevelRenderState levelRenderState, SkyRenderState skyRenderState, GpuBufferSlice skyFog) {
		if (skyRenderer == null) {
			skyRenderer = new TFSkyRenderer();
		}
		return skyRenderer.renderSky(levelRenderState, skyRenderState, skyFog);
	}

	public static void prepare(LevelRenderState levelRenderState, Vec3 camPos) {
		ClientLevel level = Minecraft.getInstance().level;
		if (level == null)
			return;

		weatherRenderer.prepare(level, (int) (levelRenderState.gameTime & 131071L), Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false), camPos);
	}

	public static boolean renderSnowAndRain(RenderPass renderPass) {
		return weatherRenderer.render(null, renderPass);
	}

	public static boolean renderSnowAndRainOit(OitStage stage, RenderPass renderPass) {
		return weatherRenderer.render(stage, renderPass);
	}

	public static boolean tickRain(ClientLevel level, long ticks, Camera camera) {
		return TFWeatherRenderer.tickRain(level, ticks, camera.blockPosition());
	}
}
