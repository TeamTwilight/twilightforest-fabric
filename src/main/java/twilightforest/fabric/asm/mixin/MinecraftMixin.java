package twilightforest.fabric.asm.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Timer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.injections.TFMinecraftExtension;

@Mixin(Minecraft.class)
abstract class MinecraftMixin implements TFMinecraftExtension {

	@Shadow
	private volatile boolean pause;

	@Shadow
	private float pausePartialTick;

	@Shadow
	@Final
	private Timer timer;

	@Unique
	private float tf$realPartialTick;

	@Override
	public float twilightforest$getPartialTick() {
		return this.tf$realPartialTick;
	}

	@Inject(
		method = "runTick(Z)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V",
			ordinal = 1
		)
	)
	private void tf$runTick(
		boolean renderLevel,
		CallbackInfo ci
	) {
		this.tf$realPartialTick = this.pause ? this.pausePartialTick : this.timer.partialTick;
	}
}
