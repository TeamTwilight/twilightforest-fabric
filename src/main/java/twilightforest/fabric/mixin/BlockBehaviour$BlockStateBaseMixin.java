package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockBehaviour.BlockStateBase.class)
abstract class BlockBehaviour$BlockStateBaseMixin {

	@Shadow
	protected abstract BlockState asState();

	@Shadow
	public abstract Block getBlock();

	@ModifyReturnValue(
		method = "getPistonPushReaction()Lnet/minecraft/world/level/material/PushReaction;",
		at = @At("RETURN"),
		allow = 1
	)
	private PushReaction tf$getPistonPushReaction(PushReaction original) {
		PushReaction pushReaction = this.getBlock().twilightforest$getPistonPushReaction(this.asState());
		return pushReaction != null
			? pushReaction
			: original;
	}
}
