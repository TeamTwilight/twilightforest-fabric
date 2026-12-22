package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.BlockHooks;

@Mixin(LeashFenceKnotEntity.class)
abstract class LeashFenceKnotEntityMixin {

	@ModifyReturnValue(
		method = "survives()Z",
		at = @At("RETURN")
	)
	private boolean tf$survives(boolean original) {
		return BlockHooks.leashFenceKnotSurvives(original, (LeashFenceKnotEntity) (Object) this);
	}
}
