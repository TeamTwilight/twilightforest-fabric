package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.PathfinderMob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.EntityHooks;

@Mixin(PathfinderMob.class)
abstract class PathfinderMobMixin {

	@ModifyReturnValue(
		method = "shouldStayCloseToLeashHolder()Z",
		at = @At("RETURN")
	)
	private boolean tf$shouldStayCloseToLeashHolder(boolean original) {
		return EntityHooks.overrideStayCloseToHolder(original, (PathfinderMob) (Object) this);
	}
}
