package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ExplosionDamageCalculator.class)
abstract class ExplosionDamageCalculatorMixin {

	@ModifyExpressionValue(
		method = "getBlockExplosionResistance(Lnet/minecraft/world/level/Explosion;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/material/FluidState;)Ljava/util/Optional;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/Block;getExplosionResistance()F"
		),
		allow = 1
	)
	private float tf$getBlockExplosionResistance(
		float original,
		@Local(argsOnly = true, name = "explosion") Explosion explosion,
		@Local(argsOnly = true, name = "level") BlockGetter level,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(argsOnly = true, name = "block") BlockState block
	) {
		return block.twilightforest$getExplosionResistance(
			level,
			pos,
			explosion
		);
	}
}
