package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.MushroomBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.init.TFBlocks;

@Mixin(MushroomBlock.class)
abstract class MushroomBlockMixin {

	@ModifyReturnValue(
		method = "canSurvive(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;)Z",
		at = @At(
			value = "RETURN",
			ordinal = 1
		),
		allow = 1
	)
	private boolean tf$canSurvive(
		boolean original,
		@Local(argsOnly = true, name = "level") LevelReader level,
		@Local(argsOnly = true, name = "pos") BlockPos pos
	) {
		if (original)
			return true;

		if (!level.getBlockState(pos.below()).isSolidRender())
			return false;

		for (int x = -1; x <= 1; x++) {
			for (int z = -1; z <= 1; z++) {
				if (x == 0 && z == 0)
					continue;
				BlockPos checkPos = pos.offset(x, -1, z);
				if (!level.hasChunkAt(checkPos))
					continue;
				if (level.getBlockState(checkPos).is(TFBlocks.TWILIGHT_PORTAL.value()))
					return true;
			}
		}

		return false;
	}
}
