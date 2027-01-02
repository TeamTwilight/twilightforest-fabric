package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Timer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.data.tags.BlockTagGenerator;
import twilightforest.fabric.asm.hooks.CloudBlockHooks;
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

	@Shadow
	@Nullable
	public ClientLevel level;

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

	@WrapWithCondition(
		method = "continueAttack(Z)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/particle/ParticleEngine;crack(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)V"
		)
	)
	private boolean tf$continueAttack(
		ParticleEngine instance,
		BlockPos pos,
		Direction side,
		@Local(name = "blockHitResult") BlockHitResult blockHitResult
	) {
		if (this.level.getBlockState(pos).is(BlockTagGenerator.CLOUDS)) {
			CloudBlockHooks.addHitEffects(this.level, blockHitResult, instance);
			return false;
		}
		return true;
	}
}
