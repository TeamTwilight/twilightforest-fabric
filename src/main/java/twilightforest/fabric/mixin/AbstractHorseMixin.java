package twilightforest.fabric.mixin;

import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.TFCommonHooks;

@Mixin(AbstractHorse.class)
abstract class AbstractHorseMixin {

	@Inject(
		method = "executeRidersJump(FLnet/minecraft/world/phys/Vec3;)V",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/world/entity/animal/equine/AbstractHorse;needsSync:Z",
			opcode = Opcodes.PUTFIELD,
			shift = At.Shift.AFTER
		),
		allow = 1
	)
	private void tf$executeRidersJump(
		float amount,
		Vec3 input,
		CallbackInfo ci
	) {
		AbstractHorse self = (AbstractHorse) (Object) this;
		TFCommonHooks.addCloudJumpParticles(self);
		TFCommonHooks.cancelSlimySolesJump(self);
	}
}
