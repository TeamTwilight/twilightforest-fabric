package twilightforest.fabric.mixin;

import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.TFCommonHooks;

@Mixin(Camel.class)
abstract class CamelMixin {

	@Inject(
		method = "executeRidersJump(FLnet/minecraft/world/phys/Vec3;)V",
		at = @At("TAIL"),
		allow = 1
	)
	private void tf$executeRidersJump(
		float amount,
		Vec3 input,
		CallbackInfo ci
	) {
		Camel self = (Camel) (Object) this;
		TFCommonHooks.addCloudJumpParticles(self);
		TFCommonHooks.cancelSlimySolesJump(self);
	}
}
