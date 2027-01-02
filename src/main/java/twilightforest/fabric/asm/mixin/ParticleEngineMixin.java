package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.data.tags.BlockTagGenerator;
import twilightforest.fabric.asm.hooks.CloudBlockHooks;

@Mixin(ParticleEngine.class)
abstract class ParticleEngineMixin {

	@Shadow
	protected ClientLevel level;

	@ModifyExpressionValue(
		method = "destroy(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;shouldSpawnTerrainParticles()Z"
		)
	)
	private boolean tf$destroy(
		boolean original,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(argsOnly = true, name = "state") BlockState state
	) {
		if (state.is(BlockTagGenerator.CLOUDS)) {
			CloudBlockHooks.addDestroyEffects(state, this.level, pos, (ParticleEngine) (Object) this);
			return false;
		}
		return original;
	}
}
