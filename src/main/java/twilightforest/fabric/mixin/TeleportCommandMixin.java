package twilightforest.fabric.mixin;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.commands.LookAt;
import net.minecraft.server.commands.TeleportCommand;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Relative;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.events.HostileMountEvents;

import java.util.Set;

@Mixin(TeleportCommand.class)
abstract class TeleportCommandMixin {

	@Inject(
		method = "performTeleport(Lnet/minecraft/commands/CommandSourceStack;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/server/level/ServerLevel;DDDLjava/util/Set;FFLnet/minecraft/server/commands/LookAt;)V",
		at = @At("HEAD"),
		cancellable = true,
		allow = 1
	)
	private static void tfperformTeleport(
		CommandSourceStack source,
		Entity victim,
		ServerLevel level,
		double x,
		double y,
		double z,
		Set<Relative> relatives,
		float yRot,
		float xRot,
		@Nullable LookAt lookAt,
		CallbackInfo ci
	) {
		if (!HostileMountEvents.preventTeleportingOffHostileMounts(victim))
			ci.cancel();
	}
}
