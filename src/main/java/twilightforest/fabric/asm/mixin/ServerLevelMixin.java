package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.events.CapabilityEvents;
import twilightforest.events.HostileMountEvents;
import twilightforest.fabric.common.PartEntity;

import java.util.function.Consumer;

@Mixin(ServerLevel.class)
abstract class ServerLevelMixin {

	@WrapWithCondition(
		method = "tick(Ljava/util/function/BooleanSupplier;)V -> Ljava/util/function/Consumer;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;guardEntityTick(Ljava/util/function/Consumer;Lnet/minecraft/world/entity/Entity;)V"
		)
	)
	private <T extends Entity> boolean tf$tick(
		ServerLevel instance,
		Consumer<T> consumer,
		Entity entity
	) {
		return !entity.isRemoved() && !(entity instanceof PartEntity<?>);
	}

	@WrapOperation(
		method = "tickNonPassenger(Lnet/minecraft/world/entity/Entity;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;tick()V"
		)
	)
	private void tf$tickNonPassenger(
		Entity instance,
		Operation<Void> original
	) {
		original.call(instance);
		CapabilityEvents.updateShields(instance);
		HostileMountEvents.livingUpdate(instance);
	}
}
