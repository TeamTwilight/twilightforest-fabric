package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.monster.Shulker;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.events.HostileMountEvents;

@Mixin(Shulker.class)
abstract class ShulkerMixin {

	@ModifyExpressionValue(
		method = "teleportSomewhere()Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/monster/Shulker;findAttachableSurface(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/core/Direction;"
		),
		allow = 1
	)
	private @Nullable Direction tf$teleportSomewhere(
		@Nullable Direction original
	) {
		if (original != null)
			if (!HostileMountEvents.preventTeleportingOffHostileMounts((Shulker) (Object) this))
				return null;
		return original;
	}
}
