package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.RemoveBlockGoal;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockExtension;
import twilightforest.fabric.util.ExtensionUtil;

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
		)
	)
	private boolean tf$isValidTarget(
		boolean original,
		@Local(argsOnly = true, name = "level") LevelReader level,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(name = "chunk") ChunkAccess chunk
	) {
		BlockState state = chunk.getBlockState(pos);
		if (ExtensionUtil.overridesMethod(state.getBlock(), TwilightForestBlockExtension.class, "twilightforest$canEntityDestroy", BlockState.class, BlockGetter.class, BlockPos.class, Entity.class)) {
			return state.twilightforest$canEntityDestroy(level, pos, this.removerMob) && original;
		}
		return original;
	}
}
