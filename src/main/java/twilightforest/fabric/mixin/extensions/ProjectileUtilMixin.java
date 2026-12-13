package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ProjectileUtil.class)
abstract class ProjectileUtilMixin {

	@Definition(id = "entity", local = @Local(name = "entity"))
	@Definition(id = "getRootVehicle", method = "Lnet/minecraft/world/entity/Entity;getRootVehicle()Lnet/minecraft/world/entity/Entity;")
	@Definition(id = "except", local = @Local(argsOnly = true, name = "except"))
	@Expression("entity.getRootVehicle() == except.getRootVehicle()")
	@ModifyExpressionValue(
		method = "getEntityHitResult(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;D)Lnet/minecraft/world/phys/EntityHitResult;",
		at = @At("MIXINEXTRAS:EXPRESSION"),
		allow = 1
	)
	private static boolean tf$getEntityHitResult(
		boolean original,
		@Local(name = "entity") Entity entity
	) {
		return original && !entity.twilightforest$canRiderInteract();
	}
}
