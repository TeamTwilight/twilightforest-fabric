package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.TFCommonHooks;
import twilightforest.fabric.util.PartEntity;

import java.util.function.Consumer;

@Mixin(ServerLevel.class)
abstract class ServerLevelMixin {

	@WrapWithCondition(
		method = "lambda$tick$0",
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
		TFCommonHooks.updateShields(instance);
		TFCommonHooks.preventHostileMountCrouching(instance);
		TFCommonHooks.updateOtherModifiers(instance);
	}
}
