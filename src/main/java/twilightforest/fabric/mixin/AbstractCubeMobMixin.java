package twilightforest.fabric.mixin;

import net.minecraft.world.entity.monster.cubemob.AbstractCubeMob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.asmhooks.EntityHooks;

@Mixin(AbstractCubeMob.class)
abstract class AbstractCubeMobMixin {

	@Inject(
		method = "jumpFromGround()V",
		at = @At("TAIL")
	)
	private void tf$jumpFromGround(CallbackInfo ci) {
		AbstractCubeMob self = (AbstractCubeMob) (Object) this;
		EntityHooks.addCloudJumpParticles(self);
		EntityHooks.cancelSlimySolesJump(self);
	}
}
