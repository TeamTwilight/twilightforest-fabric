package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.level.block.piston.PistonStructureResolver;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.init.TFBlocks;

@Mixin(PistonStructureResolver.class)
abstract class PistonStructureResolverMixin {

	@ModifyReturnValue(
		method = "isSticky(Lnet/minecraft/world/level/block/state/BlockState;)Z",
		at = @At("RETURN")
	)
	private static boolean tf$isSticky(
		boolean original,
		@Local(argsOnly = true, name = "state") BlockState state
	) {
		return state.is(TFBlocks.MAZE_SLIME_BLOCK) || original;
	}

	@ModifyReturnValue(
		method = "canStickToEachOther(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;)Z",
		at = @At(
			value = "RETURN",
			ordinal = 2
		)
	)
	private static boolean tf$canStickToEachOther(
		boolean original,
		@Local(argsOnly = true, name = "state1") BlockState state1,
		@Local(argsOnly = true, name = "state2") BlockState state2
	) {
		return state1.is(TFBlocks.MAZE_SLIME_BLOCK) && state2.is(TFBlocks.MAZESTONE) || original;
	}
}
