package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.TFCommonEvents;

@Mixin(AbstractArrow.class)
abstract class AbstractArrowMixin {

	@Inject(
		method = "stepMoveAndHit(Lnet/minecraft/world/phys/BlockHitResult;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/projectile/arrow/AbstractArrow;hitTargetOrDeflectSelf(Lnet/minecraft/world/phys/HitResult;)Lnet/minecraft/world/entity/projectile/ProjectileDeflection;"
		),
		cancellable = true,
		allow = 1
	)
	private void tf$stepMoveAndHit$Block(
		BlockHitResult blockHitResult,
		CallbackInfo ci
	) {
		AbstractArrow self = (AbstractArrow) (Object) this;
		if (!TFCommonEvents.PROJECTILE_IMPACT.invoker().projectileImpact(self, blockHitResult))
			ci.cancel();
	}

	@Inject(
		method = "stepMoveAndHit(Lnet/minecraft/world/phys/BlockHitResult;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/projectile/arrow/AbstractArrow;hitTargetsOrDeflectSelf(Ljava/util/Collection;)Lnet/minecraft/world/entity/projectile/ProjectileDeflection;"
		),
		cancellable = true,
		allow = 1
	)
	private void tf$stepMoveAndHit$Entity(
		BlockHitResult blockHitResult,
		CallbackInfo ci,
		@Local(name = "firstEntityHit") EntityHitResult firstEntityHit
	) {
		AbstractArrow self = (AbstractArrow) (Object) this;
		if (firstEntityHit.getType() == HitResult.Type.MISS || !TFCommonEvents.PROJECTILE_IMPACT.invoker().projectileImpact(self, firstEntityHit))
			ci.cancel();
	}
}
