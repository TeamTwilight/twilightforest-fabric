package twilightforest.fabric.asm.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.common.PartEntity;

@Mixin(EntityRenderDispatcher.class)
abstract class EntityRenderDispatcherMixin {

	@Inject(
		method = "renderHitbox(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/world/entity/Entity;F)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLineBox(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/world/phys/AABB;FFFF)V",
			ordinal = 0,
			shift = At.Shift.AFTER
		)
	)
	private static void tf$renderHitbox(
		PoseStack poseStack,
		VertexConsumer buffer,
		Entity entity,
		float partialTicks,
		CallbackInfo ci
	) {
		if (entity.twilightforest$isMultipartEntity()) {
			double d0 = -Mth.lerp(partialTicks, entity.xOld, entity.getX());
			double d1 = -Mth.lerp(partialTicks, entity.yOld, entity.getY());
			double d2 = -Mth.lerp(partialTicks, entity.zOld, entity.getZ());
			for (PartEntity<?> part : entity.twilightforest$getParts()) {
				poseStack.pushPose();
				double d3 = d0 + Mth.lerp(partialTicks, part.xOld, part.getX());
				double d4 = d1 + Mth.lerp(partialTicks, part.yOld, part.getY());
				double d5 = d2 + Mth.lerp(partialTicks, part.zOld, part.getZ());
				poseStack.translate(d3, d4, d5);
				LevelRenderer.renderLineBox(poseStack, buffer, part.getBoundingBox().move(-part.getX(), -part.getY(), -part.getZ()), 0.25F, 1.0F, 0.0F, 1.0F);
				poseStack.popPose();
			}
		}
	}
}
