package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.TFCommonEvents;

@Mixin(ThrowableProjectile.class)
abstract class ThrowableProjectileMixin {

	@Definition(id = "result", local = @Local(name = "result"))
	@Definition(id = "getType", method = "Lnet/minecraft/world/phys/HitResult;getType()Lnet/minecraft/world/phys/HitResult$Type;")
	@Definition(id = "MISS", field = "Lnet/minecraft/world/phys/HitResult$Type;MISS:Lnet/minecraft/world/phys/HitResult$Type;")
	@Expression("result.getType() != MISS")
	@ModifyExpressionValue(
		method = "tick()V",
		at = @At("MIXINEXTRAS:EXPRESSION"),
		allow = 1
	)
	private boolean tf$tick(
		boolean original,
		@Local(name = "result") HitResult result
	) {
		ThrowableProjectile self = (ThrowableProjectile) (Object) this;
		return original && TFCommonEvents.PROJECTILE_IMPACT.invoker().projectileImpact(self, result);
	}
}
