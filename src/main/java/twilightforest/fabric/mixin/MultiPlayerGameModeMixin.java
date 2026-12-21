package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockExtension;
import twilightforest.fabric.util.ExtensionUtil;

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
		)
	)
	private boolean tf$destroyBlock(
		boolean original,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(name = "oldState") BlockState oldState,
		@Local(name = "level") Level level,
		@Local(name = "fluidState") FluidState fluidState
	) {
		return ExtensionUtil.overridesMethod(oldState.getBlock(), TwilightForestBlockExtension.class, "twilightforest$onDestroyedByPlayer", BlockState.class, Level.class, BlockPos.class, Player.class, ItemStack.class, boolean.class, FluidState.class)
			? oldState.twilightforest$onDestroyedByPlayer(level, pos, this.minecraft.player, this.minecraft.player.getMainHandItem().copy(), false, fluidState)
			: original;
	}
}
