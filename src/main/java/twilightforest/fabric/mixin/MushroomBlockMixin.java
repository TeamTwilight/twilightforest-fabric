package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.MushroomBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.BlockHooks;

@Mixin(MushroomBlock.class)
abstract class MushroomBlockMixin {

	@ModifyReturnValue(
		method = "canSurvive(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;)Z",
		at = @At(
			value = "RETURN",
			ordinal = 1
		)
	)
	private boolean tf$canSurvive(
		boolean original,
		@Local(argsOnly = true, name = "level") LevelReader level,
		@Local(argsOnly = true, name = "pos") BlockPos pos
	) {
		return BlockHooks.modifySoilDecisionForMushroomBlockSurvivability(original, level, pos);
	}
}
