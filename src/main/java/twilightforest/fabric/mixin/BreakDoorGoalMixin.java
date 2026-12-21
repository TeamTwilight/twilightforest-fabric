package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.BreakDoorGoal;
import net.minecraft.world.entity.ai.goal.DoorInteractGoal;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockExtension;
import twilightforest.fabric.util.ExtensionUtil;

@Mixin(BreakDoorGoal.class)
abstract class BreakDoorGoalMixin extends DoorInteractGoal {
	public BreakDoorGoalMixin(Mob mob) {
		super(mob);
	}

	@ModifyExpressionValue(
		method = "canUse()Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/gamerules/GameRules;get(Lnet/minecraft/world/level/gamerules/GameRule;)Ljava/lang/Object;"
		)
	)
	@SuppressWarnings("unchecked")
	private <T> T tf$canUse(T original) {
		ServerLevel serverLevel = getServerLevel(this.mob);
		BlockState state =  serverLevel.getBlockState(this.doorPos);
		if (ExtensionUtil.overridesMethod(state.getBlock(), TwilightForestBlockExtension.class, "twilightforest$canEntityDestroy", BlockState.class, BlockGetter.class, BlockPos.class, Entity.class)) {
			return (!serverLevel.isLoaded(this.doorPos))
				? (T) (Object) false
				: (T) (Object) state.twilightforest$canEntityDestroy(serverLevel, this.doorPos, this.mob);
		}
		return original;
	}
}
