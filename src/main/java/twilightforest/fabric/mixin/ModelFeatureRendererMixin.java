package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ModelFeatureRenderer.class)
abstract class ModelFeatureRendererMixin {

	@Unique
	private static final RenderStateDataKey<Boolean> TWILIGHTFOREST_HIDE_HEAD_KEY = RenderStateDataKey.create(() -> "hide_head");

	@WrapOperation(
		method = "prepareModel(Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$Submit;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/model/Model;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"
		),
		allow = 1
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
		tf$setHeadVisibility(submit, false);
		original.call(instance, poseStack, buffer, lightCoords, overlayCoords, color);
		tf$setHeadVisibility(submit, true);
	}

	@Unique
	private static void tf$setHeadVisibility(ModelFeatureRenderer.Submit<?> submit, boolean visible) {
		if (!(submit.model() instanceof HeadedModel headed) || !(submit.state() instanceof EntityRenderState state) || !Boolean.TRUE.equals(state.getData(TWILIGHTFOREST_HIDE_HEAD_KEY)))
			return;
		headed.getHead().visible = visible;
	}
}
