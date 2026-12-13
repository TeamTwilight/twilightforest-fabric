package twilightforest.fabric.mixin.events;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twilightforest.fabric.TFRenderStateExtensions;

@Mixin(EntityRenderer.class)
abstract class EntityRendererMixin {

	@Inject(
		method = "createRenderState(Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;",
		at = @At("TAIL"),
		allow = 1
	)
	@SuppressWarnings("unchecked")
	private <T extends Entity, S extends EntityRenderState> void tf$createRenderState(
		T entity,
		float partialTicks,
		CallbackInfoReturnable<S> cir
	) {
		TFRenderStateExtensions.onUpdateEntityRenderState((EntityRenderer<T, S>) (Object)this, entity, cir.getReturnValue());
	}
}
