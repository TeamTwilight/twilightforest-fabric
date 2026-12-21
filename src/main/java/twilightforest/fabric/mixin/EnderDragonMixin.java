package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockExtension;
import twilightforest.fabric.util.ExtensionUtil;

@Mixin(EnderDragon.class)
abstract class EnderDragonMixin {

	@ModifyExpressionValue(
		method = "checkWalls(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/AABB;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/tags/TagKey;)Z",
			ordinal = 1
		)
	)
	private boolean tf$checkWalls(
		boolean original,
		@Local(argsOnly = true, name = "level") ServerLevel level,
		@Local(name = "blockPos") BlockPos blockPos,
		@Local(name = "state") BlockState state
	) {
		if (ExtensionUtil.overridesMethod(state.getBlock(), TwilightForestBlockExtension.class, "twilightforest$canEntityDestroy", BlockState.class, BlockGetter.class, BlockPos.class, Entity.class)) {
			EnderDragon self = (EnderDragon) (Object) this;
			return original || !state.twilightforest$canEntityDestroy(level, blockPos, self);
		}
		return original;
	}
}
