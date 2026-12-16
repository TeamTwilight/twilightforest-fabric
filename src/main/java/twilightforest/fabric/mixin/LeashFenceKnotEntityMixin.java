package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.block.WroughtIronFenceBlock;
import twilightforest.init.TFBlocks;

@Mixin(LeashFenceKnotEntity.class)
abstract class LeashFenceKnotEntityMixin {

	@ModifyReturnValue(
		method = "survives()Z",
		at = @At("RETURN"),
		allow = 1
	)
	private boolean tf$survives(boolean original) {
		if (original)
			return true;
		LeashFenceKnotEntity self = (LeashFenceKnotEntity) (Object) this;
		BlockState fenceState = self.level().getBlockState(self.getPos());
		return fenceState.is(TFBlocks.WROUGHT_IRON_FENCE.value()) && fenceState.getValue(WroughtIronFenceBlock.POST) != WroughtIronFenceBlock.PostState.NONE;
	}
}
