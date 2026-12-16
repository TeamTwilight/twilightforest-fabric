package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MultiPlayerGameMode.class)
abstract class MultiPlayerGameModeMixin {

	@Shadow
	@Final
	private Minecraft minecraft;

	@ModifyExpressionValue(
		method = "destroyBlock(Lnet/minecraft/core/BlockPos;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/Level;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"
		),
		allow = 1
	)
	private boolean tf$destroyBlock(
		boolean original,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(name = "oldState") BlockState oldState,
		@Local(name = "level") Level level,
		@Local(name = "fluidState") FluidState fluidState
	) {
		return oldState.twilightforest$onDestroyedByPlayer(
			level,
			pos,
			this.minecraft.player,
			this.minecraft.player.getMainHandItem().copy(),
			false,
			fluidState
		);
	}
}
