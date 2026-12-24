package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.resources.model.ModelManager;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.ClientHooks;
import twilightforest.fabric.interfaces.extensions.TwilightForestMinecraftExtension;

@Mixin(Minecraft.class)
abstract class MinecraftMixin implements TwilightForestMinecraftExtension {

	@Unique
	private @Nullable BlockModelResolver tf$blockModelResolver;

	@Override
	public @Nullable BlockModelResolver twilightforest$getBlockModelResolver() {
		return tf$blockModelResolver;
	}

	@WrapOperation(
		method = "<init>(Lnet/minecraft/client/main/GameConfig;)V",
		at = @At(
			value = "NEW",
			target = "Lnet/minecraft/client/renderer/block/BlockModelResolver;"
		)
	)
	private BlockModelResolver tf$init(
		ModelManager modelManager,
		Operation<BlockModelResolver> original
	) {
		BlockModelResolver created = original.call(modelManager);
		tf$blockModelResolver = created;
		return created;
	}

	@WrapOperation(
		method = "renderFrame(Z)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/GameRenderer;render()V"
		)
	)
	private void tf$renderFrame(
		GameRenderer instance,
		Operation<Void> original
	) {
		ClientHooks.killVignette();
		ClientHooks.handleStealth();
		ClientHooks.updateGradualGlideState();
		original.call(instance);
		ClientHooks.endAuroraFrame();
	}

	@WrapOperation(
		method = "startAttack()Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/player/LocalPlayer;resetAttackStrengthTicker()V"
		)
	)
	private void tf$startAttack(
		LocalPlayer instance,
		Operation<Void> original
	) {
		original.call(instance);
		ClientHooks.wipeOreMeterOnLeftClick(instance);
	}
}
