package twilightforest.fabric.interfaces.extensions;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jspecify.annotations.Nullable;
import twilightforest.fabric.util.ExtensionUtil;

public interface TwilightForestBlockEntityRenderDispatcherExtension {

	default <E extends BlockEntity, S extends BlockEntityRenderState> @Nullable S twilightforest$tryExtractRenderState(E blockEntity, float partialTicks, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress, boolean isGloballyRendered, net.minecraft.client.renderer.culling.@Nullable Frustum frustum) {
		throw ExtensionUtil.createInjectionError(this.getClass(), TwilightForestBlockEntityRenderDispatcherExtension.class);
	}
}
