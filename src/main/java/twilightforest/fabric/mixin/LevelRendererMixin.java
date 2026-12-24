package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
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
import twilightforest.asmhooks.ClientHooks;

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
		)
	)
	private void tf$prepareTranslucents(
		CallbackInfo ci,
		@Local(name = "cameraState") CameraRenderState cameraState
	) {
		ClientHooks.prepareTranslucents(this.levelRenderState, cameraState);
	}

	@WrapWithCondition(
		method = "addSkyPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;)V -> Ljava/lang/Runnable;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/SkyRenderer;render(Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;Lnet/minecraft/client/renderer/state/level/SkyRenderState;)V"
		)
	)
	private boolean tf$addMainPass(
		SkyRenderer instance,
		GpuBufferSlice skyFog,
		SkyRenderState state
	) {
		return ClientHooks.renderSky(this.levelRenderState, state, skyFog);
	}

	@WrapWithCondition(
		method = "executeOit(Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/WeatherEffectRenderer;renderOit(Lnet/minecraft/client/renderer/oit/OitStage;Lnet/minecraft/client/renderer/state/level/WeatherRenderState;Lcom/mojang/renderpearl/api/commands/RenderPass;)V"
		)
	)
	private boolean tf$executeOit(
		WeatherEffectRenderer instance,
		OitStage stage,
		WeatherRenderState renderState,
		RenderPass renderPass
	) {
		return ClientHooks.renderWeatherOit(renderPass, stage);
	}

	@WrapOperation(
		method = "executeOit(Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/WeatherEffectRenderer;renderOit(Lnet/minecraft/client/renderer/oit/OitStage;Lnet/minecraft/client/renderer/state/level/WeatherRenderState;Lcom/mojang/renderpearl/api/commands/RenderPass;)V"
		)
	)
	private void tf$executeOit$oitTranslucent(
		WeatherEffectRenderer instance,
		OitStage stage,
		WeatherRenderState renderState,
		RenderPass renderPass,
		Operation<Void> original
	) {
		original.call(instance, stage, renderState, renderPass);
		ClientHooks.renderOitTranslucents(renderPass, stage, this.levelRenderState);
	}

	@WrapWithCondition(
		method = "executeClassicTransparency(Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;Lcom/mojang/renderpearl/api/commands/RenderPass;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/WeatherEffectRenderer;render(Lnet/minecraft/client/renderer/state/level/WeatherRenderState;Lcom/mojang/renderpearl/api/commands/RenderPass;)V"
		)
	)
	private boolean tf$executeClassicTransparency(
		WeatherEffectRenderer instance,
		WeatherRenderState renderState,
		RenderPass renderPass
	) {
		return ClientHooks.renderWeather(renderPass);
	}

	@WrapOperation(
		method = "executeClassicTransparency(Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;Lcom/mojang/renderpearl/api/commands/RenderPass;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/WeatherEffectRenderer;render(Lnet/minecraft/client/renderer/state/level/WeatherRenderState;Lcom/mojang/renderpearl/api/commands/RenderPass;)V"
		)
	)
	private void tf$executeClassicTransparency$afterWeather(
		WeatherEffectRenderer instance,
		WeatherRenderState renderState,
		RenderPass renderPass,
		Operation<Void> original
	) {
		original.call(instance, renderState, renderPass);
		ClientHooks.renderAfterWeather(renderPass, this.levelRenderState);
	}
}
