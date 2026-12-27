package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import twilightforest.events.CapabilityEvents;
import twilightforest.events.TFTickHandler;

@Mixin(Player.class)
abstract class PlayerMixin {

	@WrapMethod(method = "tick()V")
	private void tf$tick(Operation<Void> original) {
		original.call();
		Player self = (Player) (Object) this;
		TFTickHandler.playerTick(self);
		CapabilityEvents.updatePlayerCaps(self);
	}
}
