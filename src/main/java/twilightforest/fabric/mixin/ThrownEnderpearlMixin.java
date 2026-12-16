package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.events.HostileMountEvents;

@Mixin(ThrownEnderpearl.class)
public class ThrownEnderpearlMixin {

	@ModifyExpressionValue(
		method = "onHit(Lnet/minecraft/world/phys/HitResult;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;isAcceptingMessages()Z"
		),
		allow = 1
	)
	private boolean tf$onHit(
		boolean original,
		@Local(name = "player") ServerPlayer player
	) {
		return HostileMountEvents.preventTeleportingOffHostileMounts(player) && original;
	}
}
