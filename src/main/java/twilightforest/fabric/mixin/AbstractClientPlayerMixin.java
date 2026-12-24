package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.ClientHooks;

@Mixin(AbstractClientPlayer.class)
abstract class AbstractClientPlayerMixin {

	@ModifyReturnValue(
		method = "getFieldOfViewModifier(ZF)F",
		at = @At(
			value = "RETURN",
			ordinal = 1
		)
	)
	private float tf$getFieldOfViewModifier(
		float original,
		@Local(argsOnly = true, name = "effectScale") float effectScale,
		@Local(name = "modifier") float modifier
	) {
		AbstractClientPlayer player = (AbstractClientPlayer) (Object) this;
		float newFovModifier = original;
		newFovModifier = ClientHooks.updateBowFOV(newFovModifier, player, modifier);
		newFovModifier = ClientHooks.excludeStraightAheadFromFov(newFovModifier, player, modifier, effectScale);
		newFovModifier = ClientHooks.updateZoomState(newFovModifier, player);
		return newFovModifier;
	}
}
