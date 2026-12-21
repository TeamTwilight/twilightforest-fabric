package twilightforest.fabric.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.util.PartEntity;

@Mixin(targets = "net.minecraft.server.level.ServerLevel$EntityCallbacks")
abstract class ServerLevel$EntityCallbacksMixin {

	@Shadow
	@Final
	ServerLevel this$0;

	@Inject(
		method = "onTrackingStart(Lnet/minecraft/world/entity/Entity;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;updateDynamicGameEventListener(Ljava/util/function/BiConsumer;)V"
		)
	)
	private void tf$onTrackingStart(
		Entity entity,
		CallbackInfo ci
	) {
		if (entity.twilightforest$isMultipartEntity()) {
			for (PartEntity<?> subEntity : entity.twilightforest$getParts()) {
				this$0.twilightforest$addServerMultipart(subEntity);
			}
		}
	}

	@Inject(
		method = "onTrackingEnd(Lnet/minecraft/world/entity/Entity;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;updateDynamicGameEventListener(Ljava/util/function/BiConsumer;)V"
		)
	)
	private void tf$onTrackingEnd(
		Entity entity,
		CallbackInfo ci
	) {
		if (entity.twilightforest$isMultipartEntity()) {
			for (PartEntity<?> subEntity : entity.twilightforest$getParts()) {
				this$0.twilightforest$removeServerMultipart(subEntity.getId());
			}
		}
	}
}
