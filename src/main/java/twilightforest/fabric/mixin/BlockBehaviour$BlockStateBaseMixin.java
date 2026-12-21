package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockExtension;
import twilightforest.fabric.util.ExtensionUtil;

@Mixin(BlockBehaviour.BlockStateBase.class)
abstract class BlockBehaviour$BlockStateBaseMixin {

	@Shadow
	protected abstract BlockState asState();

	@Shadow
	public abstract Block getBlock();

	@ModifyReturnValue(
		method = "getPistonPushReaction()Lnet/minecraft/world/level/material/PushReaction;",
		at = @At("RETURN")
	)
	private PushReaction tf$getPistonPushReaction(PushReaction original) {
		Block block = this.getBlock();
		if (ExtensionUtil.overridesMethod(block, TwilightForestBlockExtension.class, "twilightforest$getPistonPushReaction", BlockState.class)) {
			PushReaction pushReaction = this.getBlock().twilightforest$getPistonPushReaction(this.asState());
			if (pushReaction != null)
				return pushReaction;
		}
		return original;
	}
}
