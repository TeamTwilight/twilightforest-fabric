package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FireBlock.class)
abstract class FireBlockMixin {

	@ModifyExpressionValue(
		method = "tick(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/core/HolderSet;)Z"
		),
		allow = 1
	)
	private boolean tf$tick(
		boolean original,
		@Local(argsOnly = true, name = "state") BlockState state,
		@Local(argsOnly = true, name = "level") ServerLevel level,
		@Local(argsOnly = true, name = "pos") BlockPos pos
	) {
		return state.twilightforest$isFireSource(level, pos.below(), Direction.UP);
	}

	@WrapOperation(
		method = "checkBurnOut(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;ILnet/minecraft/util/RandomSource;I)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/Level;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;",
			ordinal = 1
		),
		allow = 1
	)
	private BlockState tf$checkBurnOut(
		Level instance,
		BlockPos pos,
		Operation<BlockState> original
	) {
		BlockState oldState = original.call(instance, pos);
		oldState.twilightforest$onCaughtFire(instance, pos, null, ItemStack.EMPTY);
		return oldState;
	}
}
