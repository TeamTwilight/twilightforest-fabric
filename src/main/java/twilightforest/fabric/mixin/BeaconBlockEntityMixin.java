package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BeaconBlockEntity.class)
abstract class BeaconBlockEntityMixin {

	@ModifyExpressionValue(
		method = "tick(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/entity/BeaconBlockEntity;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/DyeColor;getTextureDiffuseColor()I"
		),
		allow = 1
	)
	private static int tf$tick(
		int original,
		@Local(argsOnly = true, name = "level") Level level,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(name = "checkPos") BlockPos checkPos,
		@Local(name = "state") BlockState state
	) {
		return state.twilightforest$getBeaconColorMultiplier(
			level,
			checkPos,
			pos
		);
	}
}
