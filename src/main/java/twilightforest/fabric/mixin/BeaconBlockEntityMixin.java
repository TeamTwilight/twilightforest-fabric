package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.init.TFBlocks;
import twilightforest.util.ColorUtil;
import twilightforest.util.SimplexNoiseHelper;

@Mixin(BeaconBlockEntity.class)
abstract class BeaconBlockEntityMixin {

	@ModifyExpressionValue(
		method = "tick(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/entity/BeaconBlockEntity;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/DyeColor;getTextureDiffuseColor()I"
		)
	)
	private static int tf$tick(
		int original,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(name = "state") BlockState state
	) {
		return state.is(TFBlocks.AURORALIZED_GLASS)
			? ColorUtil.hsvToRGB(SimplexNoiseHelper.rippleFractalNoise(2, 128.0f, pos.above(128), 0.37f, 0.67f, 1.5f), 1.0f, 1.0f)
			: original;
	}
}
