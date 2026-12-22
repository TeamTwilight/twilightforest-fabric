package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.commands.SpreadPlayersCommand;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Relative;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.events.HostileMountEvents;

import java.util.Set;

@Mixin(SpreadPlayersCommand.class)
abstract class SpreadPlayersCommandMixin {

	@WrapOperation(
		method = "setPlayerPositions(Ljava/util/Collection;Lnet/minecraft/server/level/ServerLevel;[Lnet/minecraft/server/commands/SpreadPlayersCommand$Position;IZ)D",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;teleportTo(Lnet/minecraft/server/level/ServerLevel;DDDLjava/util/Set;FFZ)Z"
		)
	)
	private static boolean tf$setPlayerPositions(
		Entity instance,
		ServerLevel level,
		double x,
		double y,
		double z,
		Set<Relative> relatives,
		float newYRot,
		float newXRot,
		boolean resetCamera,
		Operation<Boolean> original
	) {
		if (!HostileMountEvents.preventTeleportingOffHostileMounts(instance))
			return false;
		return original.call(instance, level, x, y, z, relatives, newYRot, newXRot, resetCamera);
	}
}
