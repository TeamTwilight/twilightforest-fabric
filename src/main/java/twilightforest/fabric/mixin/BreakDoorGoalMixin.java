package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.BreakDoorGoal;
import net.minecraft.world.entity.ai.goal.DoorInteractGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BreakDoorGoal.class)
abstract class BreakDoorGoalMixin extends DoorInteractGoal {
	public BreakDoorGoalMixin(Mob mob) {
		super(mob);
	}

	@ModifyReturnValue(
		method = "canUse()Z",
		at = @At(
			value = "RETURN",
			ordinal = 2
		),
		allow = 1
	)
	private boolean tf$canUse(
		boolean original
	) {
		ServerLevel serverLevel = getServerLevel(this.mob);
		if (!serverLevel.isLoaded(this.doorPos))
			return false;
		return original && serverLevel.getBlockState(this.doorPos).twilightforest$canEntityDestroy(serverLevel, this.doorPos, this.mob);
	}
}
