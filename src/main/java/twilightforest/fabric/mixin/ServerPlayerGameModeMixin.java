package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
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

@Mixin(ServerPlayerGameMode.class)
abstract class ServerPlayerGameModeMixin {

	@Shadow
	protected ServerLevel level;

	@Shadow
	@Final
	protected ServerPlayer player;

	@ModifyExpressionValue(
		method = "destroyBlock(Lnet/minecraft/core/BlockPos;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;removeBlock(Lnet/minecraft/core/BlockPos;Z)Z"
		)
	)
	private boolean tf$destroyBlock(
		boolean original,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(name = "adjustedState") BlockState adjustedState
	) {
		return ExtensionUtil.overridesMethod(adjustedState.getBlock(), TwilightForestBlockExtension.class, "twilightforest$onDestroyedByPlayer", BlockState.class, Level.class, BlockPos.class, Player.class, ItemStack.class, boolean.class, FluidState.class)
			? adjustedState.twilightforest$onDestroyedByPlayer(this.level, pos, this.player, this.player.getMainHandItem().copy(), this.player.hasCorrectToolForDrops(adjustedState), this.level.getFluidState(pos))
			: original;
	}
}
