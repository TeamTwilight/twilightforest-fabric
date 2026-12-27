package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.events.CapabilityEvents;
import twilightforest.events.HostileMountEvents;

@Mixin(Entity.class)
abstract class EntityMixin {

	@WrapOperation(
		method = "rideTick()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;tick()V"
		)
	)
	private void tf$rideTick(
		Entity instance,
		Operation<Void> original
	) {
		original.call(instance);
		CapabilityEvents.updateShields(instance);
		HostileMountEvents.livingUpdate(instance);
	}
}
