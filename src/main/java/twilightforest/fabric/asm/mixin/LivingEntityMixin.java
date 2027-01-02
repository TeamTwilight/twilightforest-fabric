package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.data.tags.BlockTagGenerator;
import twilightforest.fabric.asm.hooks.CloudBlockHooks;

@Mixin(LivingEntity.class)
abstract class LivingEntityMixin {

	@WrapOperation(
		method = "checkFallDamage(DZLnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I")
	)
	private <T extends ParticleOptions> int tf$checkFallDamage(
		ServerLevel instance,
		T type,
		double posX,
		double posY,
		double posZ,
		int particleCount,
		double xOffset,
		double yOffset,
		double zOffset,
		double speed,
		Operation<Integer> original,
		@Local(argsOnly = true, name = "state") BlockState state,
		@Local(argsOnly = true, name = "pos") BlockPos pos
	) {
		if (state.is(BlockTagGenerator.CLOUDS)) {
			CloudBlockHooks.addLandingEffects(instance, pos, (LivingEntity) (Object) this);
			return 0;
		}
		return original.call(instance, type, posX, posY, posZ, particleCount, xOffset, yOffset, zOffset, speed);
	}
}
