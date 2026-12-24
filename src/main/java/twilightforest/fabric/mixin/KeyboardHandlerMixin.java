package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.asmhooks.ClientHooks;

@Mixin(KeyboardHandler.class)
abstract class KeyboardHandlerMixin {

	@Inject(
		method = "keyPress(JILnet/minecraft/client/input/KeyEvent;)V",
		at = @At("TAIL")
	)
	private void tf$keyPress(
		long handle,
		int action,
		KeyEvent event,
		CallbackInfo ci,
		@Local(name = "window") Window window
	) {
		if (handle != 0L && handle == window.handle()) {
			ClientHooks.handleDoubleJump(event, action);
			ClientHooks.cycleItemDisplayMap(event, action);
			ClientHooks.swapHotbar(event, action);
			ClientHooks.toggleRedThreadVision(event, action);
		}
	}
}
