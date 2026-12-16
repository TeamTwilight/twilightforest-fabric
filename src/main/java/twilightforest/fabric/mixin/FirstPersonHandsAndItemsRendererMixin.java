package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.TFClientEvents;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
abstract class FirstPersonHandsAndItemsRendererMixin {

	@WrapOperation(
		method = "renderPlayerHand(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/world/entity/HumanoidArm;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;renderRightHand(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;Z)V"
		),
		allow = 1
	)
	private void tf$renderPlayerHand$right(
		AvatarRenderer<?> instance,
		PoseStack poseStack,
		SubmitNodeCollector submitNodeCollector,
		int lightCoords,
		Identifier skinTexture,
		boolean hasSleeve,
		Operation<Void> original,
		@Local(argsOnly = true, name = "arm") HumanoidArm arm,
		@Local(argsOnly = true, name = "playerState") PlayerRenderState playerState
	) {
		TFClientEvents.RENDER_ARM.invoker().renderArm(poseStack, submitNodeCollector, lightCoords, playerState, arm);
		original.call(instance, poseStack, submitNodeCollector, lightCoords, skinTexture, hasSleeve);
	}

	@WrapOperation(
		method = "renderPlayerHand(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/world/entity/HumanoidArm;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/entity/player/AvatarRenderer;renderLeftHand(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;Z)V"
		),
		allow = 1
	)
	private void tf$renderPlayerHand$left(
		AvatarRenderer<?> instance,
		PoseStack poseStack,
		SubmitNodeCollector submitNodeCollector,
		int lightCoords,
		Identifier skinTexture,
		boolean hasSleeve,
		Operation<Void> original,
		@Local(argsOnly = true, name = "arm") HumanoidArm arm,
		@Local(argsOnly = true, name = "playerState") PlayerRenderState playerState
	) {
		TFClientEvents.RENDER_ARM.invoker().renderArm(poseStack, submitNodeCollector, lightCoords, playerState, arm);
		original.call(instance, poseStack, submitNodeCollector, lightCoords, skinTexture, hasSleeve);
	}
}
