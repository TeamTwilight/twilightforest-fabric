package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockEntityRendererExtension;
import twilightforest.fabric.util.ExtensionUtil;

@Mixin(BlockEntityRenderDispatcher.class)
abstract class BlockEntityRenderDispatcherMixin {

	@Definition(id = "shouldRenderOffScreen", method = "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderer;shouldRenderOffScreen()Z")
	@Expression("? != ?.shouldRenderOffScreen()")
	@ModifyExpressionValue(
		method = "tryExtractRenderState",
		at = @At("MIXINEXTRAS:EXPRESSION")
	)
	private <E extends BlockEntity, S extends BlockEntityRenderState> boolean tf$tryExtractRenderState(
		boolean original,
		@Local(argsOnly = true, name = "blockEntity") E blockEntity,
		@Local(name = "renderer") BlockEntityRenderer<E, S> renderer
	) {
		if (ExtensionUtil.overridesMethod(renderer, TwilightForestBlockEntityRendererExtension.class, "twilightforest$getRenderBoundingBox", BlockEntity.class)) {
			Frustum cullFrustum = Minecraft.getInstance().gameRenderer.mainCamera().getCullFrustum();
			if (!cullFrustum.isVisible(renderer.twilightforest$getRenderBoundingBox(blockEntity)))
				return true;
		}
		return original;
	}
}
