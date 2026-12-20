package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.TFClientHooks;
import twilightforest.init.custom.TravellersModifiersManager;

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
		LocalPlayer self = (LocalPlayer) (Object) this;
		TFClientHooks.handleAgileRanger(self, this.input);
		TFClientHooks.handleStraightAhead(self, this.input);
		TFClientHooks.speedUpControlledWhileSneaking(self, this.input);
		TFClientHooks.handleSidestep(self, this.input);
	}

	@ModifyExpressionValue(
		method = "shouldStopSwimSprinting()Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/player/LocalPlayer;isInWater()Z"
		),
		allow = 1
	)
	private boolean twilightforest$shouldStopSwimSprinting(boolean original) {
		return tf$unrestrainedSprintingInWater(original, (LocalPlayer) (Object) this);
	}

	@ModifyExpressionValue(
		method = "isSprintingPossible(Z)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/player/LocalPlayer;isInShallowWater()Z"
		),
		allow = 1
	)
	private boolean twilightforest$isSprintingPossible(boolean original) {
		return tf$unrestrainedSprintingInWater(original, (LocalPlayer) (Object) this);
	}

	@Unique
	private static boolean tf$unrestrainedSprintingInWater(boolean isInWater, LivingEntity livingEntity) {
		if (!TravellersModifiersManager.isModifierActive(livingEntity, TravellersModifiersManager.UNRESTRAINED_MODIFIER))
			return isInWater;
		return !livingEntity.canStandOnFluid(livingEntity.level().getFluidState(livingEntity.blockPosition())) && isInWater;
	}
}
