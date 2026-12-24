package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.ClientHooks;

@Mixin(ModelFeatureRenderer.class)
abstract class ModelFeatureRendererMixin {

	@WrapOperation(
		method = "prepareModel(Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$Submit;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/model/Model;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"
		)
	)
	private <S> void tf$prepareModel(
		Model<S> instance,
		PoseStack poseStack,
		VertexConsumer buffer,
		int lightCoords,
		int overlayCoords,
		int color,
		Operation<Void> original,
		@Local(argsOnly = true, name = "submit") ModelFeatureRenderer.Submit<S> submit
	) {
		ClientHooks.setHeadVisibility(submit, false);
		original.call(instance, poseStack, buffer, lightCoords, overlayCoords, color);
		ClientHooks.setHeadVisibility(submit, true);
	}
}
