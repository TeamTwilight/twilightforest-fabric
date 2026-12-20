package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.block.ChiseledCanopyShelfBlock;
import twilightforest.block.entity.bookshelf.ChiseledCanopyShelfBlockEntity;
import twilightforest.init.TFBlocks;

@Mixin(FireBlock.class)
abstract class FireBlockMixin {

	@ModifyExpressionValue(
		method = "tick(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/core/HolderSet;)Z"
		)
	)
	private boolean tf$tick(
		boolean original,
		@Local(argsOnly = true, name = "state") BlockState state
	) {
		return state.is(TFBlocks.FIERY_BLOCK) || original;
	}

	@ModifyExpressionValue(
		method = "checkBurnOut(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;ILnet/minecraft/util/RandomSource;I)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/Level;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;",
			ordinal = 1
		)
	)
	private BlockState tf$checkBurnOut(
		BlockState original,
		@Local(argsOnly = true, name = "level") Level level,
		@Local(argsOnly = true, name = "pos") BlockPos pos
	) {
		if (original.is(TFBlocks.CHISELED_CANOPY_BOOKSHELF) && level.getBlockState(pos).getValue(ChiseledCanopyShelfBlock.SPAWNER) && level instanceof ServerLevel serverLevel && level.getBlockEntity(pos) instanceof ChiseledCanopyShelfBlockEntity shelf) {
			for (int i = 0; i < ChiseledCanopyShelfBlock.SLOT_OCCUPIED_PROPERTIES.size(); i++) {
				BooleanProperty property = ChiseledCanopyShelfBlock.SLOT_OCCUPIED_PROPERTIES.get(i);
				if (original.hasProperty(property) && original.getValue(property)) {
					shelf.getSpawner().attemptSpawnTome(i, serverLevel, pos, true, null, 5);
				}
			}
			level.destroyBlock(pos, false);
		}
		return original;
	}
}
