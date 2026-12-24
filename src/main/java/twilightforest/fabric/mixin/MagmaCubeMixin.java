package twilightforest.fabric.mixin;

import net.minecraft.world.entity.monster.cubemob.MagmaCube;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.asmhooks.EntityHooks;

@Mixin(MagmaCube.class)
abstract class MagmaCubeMixin {

	@Inject(
		method = "jumpFromGround()V",
		at = @At("TAIL")
	)
	private void tf$jumpFromGround(CallbackInfo ci) {
		MagmaCube self = (MagmaCube) (Object) this;
		EntityHooks.addCloudJumpParticles(self);
		EntityHooks.cancelSlimySolesJump(self);
	}
}
