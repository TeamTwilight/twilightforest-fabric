package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.TFCommonEvents;

@Mixin(FishingHook.class)
abstract class FishingHookMixin {

	@Inject(
		method = "checkCollision()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/projectile/FishingHook;hitTargetOrDeflectSelf(Lnet/minecraft/world/phys/HitResult;)Lnet/minecraft/world/entity/projectile/ProjectileDeflection;"
		),
		cancellable = true,
		allow = 1
	)
	private void tf$checkCollision(
		CallbackInfo ci,
		@Local(name = "hitResult") HitResult hitResult
	) {
		FishingHook self = (FishingHook) (Object) this;
		if (hitResult.getType() != HitResult.Type.MISS && !TFCommonEvents.PROJECTILE_IMPACT.invoker().projectileImpact(self, hitResult))
			ci.cancel();
	}
}
