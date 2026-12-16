package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.RemoveBlockGoal;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.chunk.ChunkAccess;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RemoveBlockGoal.class)
abstract class RemoveBlockGoalMixin {

	@Shadow
	@Final
	private Mob removerMob;

	@ModifyReturnValue(
		method = "isValidTarget(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;)Z",
		at = @At(
			value = "RETURN",
			ordinal = 1
		),
		allow = 1
	)
	private boolean tf$isValidTarget(
		boolean original,
		@Local(argsOnly = true, name = "level") LevelReader level,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(name = "chunk") ChunkAccess chunk
	) {
		return original && chunk.getBlockState(pos).twilightforest$canEntityDestroy(level, pos, this.removerMob);
	}
}
