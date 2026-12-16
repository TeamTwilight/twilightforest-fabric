package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.PathfinderMob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.init.TFDataAttachments;

@Mixin(PathfinderMob.class)
abstract class PathfinderMobMixin {

	@ModifyReturnValue(
		method = "shouldStayCloseToLeashHolder()Z",
		at = @At("RETURN"),
		allow = 1
	)
	private boolean tf$shouldStayCloseToLeashHolder(boolean original) {
		PathfinderMob self = (PathfinderMob) (Object) this;
		return original && !self.hasAttached(TFDataAttachments.LEASH_PATHFINDER_OVERRIDE);
	}
}
