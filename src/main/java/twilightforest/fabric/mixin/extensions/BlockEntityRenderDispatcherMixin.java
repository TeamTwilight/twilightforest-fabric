package twilightforest.fabric.mixin.extensions;

import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockEntityRenderDispatcherExtension;

@Mixin(BlockEntityRenderDispatcher.class)
abstract class BlockEntityRenderDispatcherMixin implements TwilightForestBlockEntityRenderDispatcherExtension {

	@Shadow
	public abstract @Nullable <E extends BlockEntity, S extends BlockEntityRenderState> BlockEntityRenderer<E, S> getRenderer(E blockEntity);

	@Shadow
	private Vec3 cameraPos;

	@Override
	public @Nullable <E extends BlockEntity, S extends BlockEntityRenderState> S twilightforest$tryExtractRenderState(E blockEntity, float partialTicks, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress, boolean isGloballyRendered, @Nullable Frustum frustum) {
		BlockEntityRenderer<E, S> renderer = this.getRenderer(blockEntity);
		if (renderer == null) {
			return null;
		}

		if (!blockEntity.hasLevel() || !blockEntity.getType().isValid(blockEntity.getBlockState())) {
			return null;
		}

		if (frustum != null && !frustum.isVisible(renderer.twilightforest$getRenderBoundingBox(blockEntity))) {
			return null;
		}

		if (isGloballyRendered != renderer.shouldRenderOffScreen()) {
			return null;
		}

		if (!renderer.shouldRender(blockEntity, this.cameraPos)) {
			return null;
		}

		Vec3 cameraPosition = this.cameraPos;
		S state = renderer.createRenderState();
		renderer.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
		return state;
	}
}
