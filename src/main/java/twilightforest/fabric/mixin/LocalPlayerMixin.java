package twilightforest.fabric.mixin;

import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.TFClientEvents;

@Mixin(LocalPlayer.class)
abstract class LocalPlayerMixin {

	@Shadow
	public ClientInput input;

	@Inject(
		method = "aiStep()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/player/ClientInput;tick()V",
			shift = At.Shift.AFTER
		),
		allow = 1
	)
	private void tf$aiStep(CallbackInfo ci) {
		TFClientEvents.MOVEMENT_INPUT_UPDATE.invoker().movementInputUpdate((LocalPlayer) (Object) this, this.input);
	}
}
