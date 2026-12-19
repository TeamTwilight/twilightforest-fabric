package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.client.renderer.state.level.WeatherRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.client.TwilightForestRenderInfo;
import twilightforest.fabric.util.ClientBeanAccess;
import twilightforest.init.TFDimension;

@Mixin(LevelRenderer.class)
abstract class LevelRendererMixin {

	@Shadow
	@Final
	private LevelRenderState levelRenderState;

	@Inject(
		method = "prepareTranslucents()V",
		at = @At(
			value = "INVOKE",
			target = "Lcom/mojang/blaze3d/systems/RenderSystem;resizeAllAutoStorageIndexBuffers()V"
		),
		allow = 1
	)
	private void tf$prepareTranslucents(
		CallbackInfo ci,
		@Local(name = "cameraState") CameraRenderState cameraState
	) {
		if (Minecraft.getInstance().level.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE)) {
			TwilightForestRenderInfo.prepare(this.levelRenderState, cameraState.pos);
			ClientBeanAccess.cloudEvents.prepareTextures();
		}
	}

	@WrapOperation(
		method = "addSkyPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;)V -> Ljava/lang/Runnable;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/SkyRenderer;render(Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lnet/minecraft/client/renderer/state/level/SkyRenderState;)V"
		),
		allow = 1
	)
	private void tf$addMainPass(
		SkyRenderer instance,
		GpuBufferSlice skyFog,
		SkyRenderState state,
		Operation<Void> original
	) {
		if (Minecraft.getInstance().level.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE) && TwilightForestRenderInfo.renderSky(this.levelRenderState, state, skyFog))
			return;
		original.call(instance, skyFog, state);
	}

	@WrapOperation(
		method = "executeOit(Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/WeatherEffectRenderer;renderOit(Lnet/minecraft/client/renderer/oit/OitStage;Lnet/minecraft/client/renderer/state/level/WeatherRenderState;Lcom/mojang/renderpearl/api/commands/RenderPass;)V"
		),
		allow = 1
	)
	private void tf$executeOit(
		WeatherEffectRenderer instance,
		OitStage stage,
		WeatherRenderState renderState,
		RenderPass renderPass,
		Operation<Void> original
	) {
		if (Minecraft.getInstance().level.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE) && TwilightForestRenderInfo.renderSnowAndRainOit(stage, renderPass))
			return;
		original.call(instance, stage, renderState, renderPass);
		ClientBeanAccess.cloudEvents.renderPrecipitationOit(renderPass, this.levelRenderState, stage);
	}

	@WrapOperation(
		method = "executeClassicTransparency(Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;Lcom/mojang/renderpearl/api/commands/RenderPass;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/WeatherEffectRenderer;render(Lnet/minecraft/client/renderer/state/level/WeatherRenderState;Lcom/mojang/renderpearl/api/commands/RenderPass;)V"
		),
		allow = 1
	)
	private void tf$executeClassicTransparency(
		WeatherEffectRenderer instance,
		WeatherRenderState renderState,
		RenderPass renderPass,
		Operation<Void> original
	) {
		if (Minecraft.getInstance().level.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE) && TwilightForestRenderInfo.renderSnowAndRain(renderPass))
			return;
		original.call(instance, renderState, renderPass);
		ClientBeanAccess.cloudEvents.renderPrecipitationClassic(renderPass, this.levelRenderState);
		ClientBeanAccess.clientGameEvents.renderAurora(renderPass, this.levelRenderState);
	}
}
