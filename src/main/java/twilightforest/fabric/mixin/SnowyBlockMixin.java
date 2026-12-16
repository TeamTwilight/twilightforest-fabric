package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.level.block.SnowyBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.block.SnowLoggable;

@Mixin(SnowyBlock.class)
abstract class SnowyBlockMixin {

	@ModifyReturnValue(
		method = "isSnowySetting",
		at = @At("RETURN"),
		allow = 1
	)
	private static boolean tf$isSnowySetting(
		boolean original,
		@Local(argsOnly = true, name = "aboveState") BlockState aboveState
	) {
		return original || (aboveState.getBlock() instanceof SnowLoggable && aboveState.getValue(SnowLoggable.SNOW_LAYERS) > 0);
	}
}
