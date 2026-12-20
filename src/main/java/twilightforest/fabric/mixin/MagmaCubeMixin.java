package twilightforest.fabric.mixin;

import net.minecraft.world.entity.monster.cubemob.MagmaCube;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.TFCommonHooks;

@Mixin(MagmaCube.class)
abstract class MagmaCubeMixin {

	@Inject(
		method = "jumpFromGround()V",
		at = @At("TAIL"),
		allow = 1
	)
	private void tf$jumpFromGround(CallbackInfo ci) {
		MagmaCube self = (MagmaCube) (Object) this;
		TFCommonHooks.addCloudJumpParticles(self);
		TFCommonHooks.cancelSlimySolesJump(self);
	}
}
