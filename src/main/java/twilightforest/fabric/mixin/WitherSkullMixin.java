package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockExtension;
import twilightforest.fabric.util.ExtensionUtil;

@Mixin(WitherSkull.class)
abstract class WitherSkullMixin {

	@ModifyExpressionValue(
		method = "getBlockExplosionResistance(Lnet/minecraft/world/level/Explosion;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/material/FluidState;F)F",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/boss/wither/WitherBoss;canDestroy(Lnet/minecraft/world/level/block/state/BlockState;)Z"
		)
	)
	private boolean tf$getBlockExplosionResistance(
		boolean original,
		@Local(argsOnly = true, name = "level") BlockGetter level,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(argsOnly = true, name = "block") BlockState block
	) {
		return ExtensionUtil.overridesMethod(block.getBlock(), TwilightForestBlockExtension.class, "twilightforest$canEntityDestroy", BlockState.class, BlockGetter.class, BlockPos.class, Entity.class)
			? block.twilightforest$canEntityDestroy(level, pos, (WitherSkull) (Object) this)
			: original;
	}
}
