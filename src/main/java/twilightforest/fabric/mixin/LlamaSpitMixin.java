package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.projectile.LlamaSpit;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.TFCommonEvents;

@Mixin(LlamaSpit.class)
public class LlamaSpitMixin {

	@WrapOperation(
		method = "tick()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/projectile/LlamaSpit;hitTargetOrDeflectSelf(Lnet/minecraft/world/phys/HitResult;)Lnet/minecraft/world/entity/projectile/ProjectileDeflection;"
		),
		allow = 1
	)
	private @Nullable ProjectileDeflection tf$tick(
		LlamaSpit instance,
		HitResult hitResult,
		Operation<ProjectileDeflection> original
	) {
		return (hitResult.getType() == HitResult.Type.MISS || !TFCommonEvents.PROJECTILE_IMPACT.invoker().projectileImpact(instance, hitResult))
			? null  // Return value is never used
			: original.call(instance, hitResult);
	}
}
