package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockExtension;
import twilightforest.fabric.util.ExtensionUtil;

@Mixin(WitherBoss.class)
abstract class WitherBossMixin {

	@ModifyExpressionValue(
		method = "customServerAiStep(Lnet/minecraft/server/level/ServerLevel;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/boss/wither/WitherBoss;canDestroy(Lnet/minecraft/world/level/block/state/BlockState;)Z"
		)
	)
	private boolean tf$customServerAiStep(
		boolean original,
		@Local(name = "blockPos") BlockPos blockPos,
		@Local(name = "state") BlockState state
	) {
		if (ExtensionUtil.overridesMethod(state.getBlock(), TwilightForestBlockExtension.class, "twilightforest$canEntityDestroy", BlockState.class, BlockGetter.class, BlockPos.class, Entity.class)) {
			WitherBoss self = (WitherBoss) (Object) this;
			return state.twilightforest$canEntityDestroy(self.level(), blockPos, self);
		}
		return original;
	}
}
