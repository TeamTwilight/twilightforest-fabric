package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.TFCommonEvents;

@Mixin(ShulkerBullet.class)
abstract class ShulkerBulletMixin {

	@Definition(id = "hitResult", local = @Local(name = "hitResult"))
	@Definition(id = "getType", method = "Lnet/minecraft/world/phys/HitResult;getType()Lnet/minecraft/world/phys/HitResult$Type;")
	@Definition(id = "MISS", field = "Lnet/minecraft/world/phys/HitResult$Type;MISS:Lnet/minecraft/world/phys/HitResult$Type;")
	@Expression("hitResult.getType() != MISS")
	@ModifyExpressionValue(
		method = "tick()V",
		at = @At("MIXINEXTRAS:EXPRESSION"),
		allow = 1
	)
	private boolean tf$tick(
		boolean original,
		@Local(name = "hitResult") HitResult result
	) {
		ShulkerBullet self = (ShulkerBullet) (Object) this;
		return original && TFCommonEvents.PROJECTILE_IMPACT.invoker().projectileImpact(self, result);
	}
}
