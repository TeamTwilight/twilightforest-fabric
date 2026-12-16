package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import net.minecraft.world.entity.projectile.hurtingprojectile.AbstractHurtingProjectile;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.TFCommonEvents;

@Mixin(AbstractHurtingProjectile.class)
abstract class AbstractHurtingProjectileMixin {

	@Definition(id = "hitResult", local = @Local(name = "hitResult"))
	@Definition(id = "getType", method = "Lnet/minecraft/world/phys/HitResult;getType()Lnet/minecraft/world/phys/HitResult$Type;")
	@Definition(id = "MISS", field = "Lnet/minecraft/world/phys/HitResult$Type;MISS:Lnet/minecraft/world/phys/HitResult$Type;")
	@Expression("hitResult.getType() != MISS")
	@ModifyExpressionValue(
		method = "tick()V",
		at = @At(
			value = "MIXINEXTRAS:EXPRESSION",
			ordinal = 0
		),
		allow = 1
	)
	private boolean tf$tick(
		boolean original,
		@Local(name = "hitResult") HitResult hitResult,
		@Share(value = "impacted", namespace = "tf") LocalBooleanRef impacted
	) {
		AbstractHurtingProjectile self = (AbstractHurtingProjectile) (Object) this;
		impacted.set(original && TFCommonEvents.PROJECTILE_IMPACT.invoker().projectileImpact(self, hitResult));
		return impacted.get();
	}

	@Definition(id = "hitResult", local = @Local(name = "hitResult"))
	@Definition(id = "getType", method = "Lnet/minecraft/world/phys/HitResult;getType()Lnet/minecraft/world/phys/HitResult$Type;")
	@Definition(id = "MISS", field = "Lnet/minecraft/world/phys/HitResult$Type;MISS:Lnet/minecraft/world/phys/HitResult$Type;")
	@Expression("hitResult.getType() != MISS")
	@ModifyExpressionValue(
		method = "tick()V",
		at = @At(
			value = "MIXINEXTRAS:EXPRESSION",
			ordinal = 1
		),
		allow = 1
	)
	private boolean tf$tick$hitTargetOrDeflectSelf(
		boolean original,
		@Share(value = "impacted", namespace = "tf") LocalBooleanRef impacted
	) {
		return original && impacted.get();
	}
}
