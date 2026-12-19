package twilightforest.fabric.mixin;

import net.minecraft.client.renderer.debug.DebugRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.util.ClientBeanAccess;

import java.util.List;

@Mixin(DebugRenderer.class)
abstract class DebugRendererMixin {

	@Shadow
	@Final
	private List<DebugRenderer.SimpleDebugRenderer> renderers;

	@Inject(
		method = "refreshRendererList()V",
		at = @At("TAIL"),
		allow = 1
	)
	private void twilightforest$addMultipartRenderDispatcher(CallbackInfo ci) {
		this.renderers.add(ClientBeanAccess.multipartRenderDispatcher);
	}
}
