package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import twilightforest.TFCommon;
import twilightforest.client.event.ClientGameEvents;

@Mixin(Camera.class)
abstract class CameraMixin {

	@Unique
	private float tf$roll;

	@Inject(
		method = "alignWithEntity(F)V",
		at = @At("HEAD"),
		allow = 1
	)
	private void tf$alignWithEntity(
		float partialTicks,
		CallbackInfo ci
	) {
		this.tf$roll = 0.0F;
	}

	@ModifyArgs(
		method = "alignWithEntity(F)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/Camera;setRotation(FF)V",
			ordinal = 1
		),
		allow = 1
	)
	private void tf$alignWithEntity$setRotation(
		Args args,
		@Local(argsOnly = true, name = "partialTicks") float partialTicks
	) {
		final float yaw = args.get(0);
		final float pitch = args.get(1);
		final float roll = 0.0F;
		if (TFCommon.config().getFirstPersonEffects() && !Minecraft.getInstance().isPaused() && ClientGameEvents.shakeIntensity > 0 && Minecraft.getInstance().player != null) {
			args.set(0, Mth.lerp(partialTicks, yaw, yaw + (Minecraft.getInstance().player.getRandom().nextFloat() * 2F - 1F) * ClientGameEvents.shakeIntensity));
			args.set(1, Mth.lerp(partialTicks, pitch, pitch + (Minecraft.getInstance().player.getRandom().nextFloat() * 2F - 1F) * ClientGameEvents.shakeIntensity));
			tf$roll = Mth.lerp(partialTicks, roll, roll + (Minecraft.getInstance().player.getRandom().nextFloat() * 2F - 1F) * ClientGameEvents.shakeIntensity);
			ClientGameEvents.shakeIntensity = 0F;
		}
	}

	@ModifyArgs(
		method = "setRotation(FF)V",
		at = @At(
			value = "INVOKE",
			target = "Lorg/joml/Quaternionf;rotationYXZ(FFF)Lorg/joml/Quaternionf;"
		),
		allow = 1
	)
	private void tf$setRotation(Args args) {
		args.set(2, -tf$roll * (float) (Math.PI / 180.0));
	}
}
