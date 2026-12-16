package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LevelExtractor.class)
abstract class LevelExtractorMixin {

	@WrapOperation(
		method = "extractVisibleBlockEntities(Lnet/minecraft/client/Camera;FLnet/minecraft/client/renderer/state/level/LevelRenderState;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderDispatcher;tryExtractRenderState(Lnet/minecraft/world/level/block/entity/BlockEntity;FLnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;Z)Lnet/minecraft/client/renderer/blockentity/state/BlockEntityRenderState;"
		),
		allow = 2
	)
	private <E extends BlockEntity, S extends BlockEntityRenderState> @Nullable S tf$extractVisibleBlockEntities(
		BlockEntityRenderDispatcher instance,
		E blockEntity,
		float partialTicks,
		ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress,
		boolean isGloballyRendered,
		Operation<S> original,
		@Local(argsOnly = true, name = "camera") Camera camera
	) {
		return instance.twilightforest$tryExtractRenderState(blockEntity, partialTicks, breakProgress, isGloballyRendered, camera.getCullFrustum());
	}
}
