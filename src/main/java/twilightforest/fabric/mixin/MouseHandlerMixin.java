package twilightforest.fabric.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import twilightforest.asmhooks.ClientHooks;

@Mixin(MouseHandler.class)
abstract class MouseHandlerMixin {

	@Shadow
	@Final
	private Minecraft minecraft;

	@ModifyVariable(
		method = "turnPlayer(D)V",
		at = @At(
			value = "STORE",
			ordinal = 0
		),
		name = "ss"
	)
	private double tf$turnPlayer(double ss) {
		return ClientHooks.slowZoomSensitivity(ss);
	}
}
