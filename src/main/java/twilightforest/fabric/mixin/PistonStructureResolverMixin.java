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
}
