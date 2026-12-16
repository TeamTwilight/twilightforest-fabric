package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.TFClientEvents;
import twilightforest.fabric.interfaces.extensions.TwilightForestMinecraftExtension;
import twilightforest.init.TFDataComponents;
import twilightforest.init.TFItems;
import twilightforest.init.TFSounds;
import twilightforest.network.WipeOreMeterPacket;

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
			target = "Lnet/minecraft/client/renderer/block/BlockModelResolver;<init>(Lnet/minecraft/client/resources/model/ModelManager;)V"
		),
		allow = 1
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
		),
		allow = 1
	)
	private void tf$renderFrame(
		GameRenderer instance,
		Operation<Void> original
	) {
		TFClientEvents.RENDER_FRAME_PRE.invoker().renderFramePre();
		original.call(instance);
		TFClientEvents.RENDER_FRAME_POST.invoker().renderFramePost();
	}

	@WrapOperation(
		method = "startAttack()Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/player/LocalPlayer;resetAttackStrengthTicker()V"
		),
		allow = 1
	)
	private void tf$startAttack(
		LocalPlayer instance,
		Operation<Void> original
	) {
		original.call(instance);
		ItemStack item = instance.getItemInHand(InteractionHand.MAIN_HAND);
		if (item.is(TFItems.ORE_METER.value()) && (item.has(TFDataComponents.ORE_DATA.value()) || item.has(TFDataComponents.ORE_FILTER.value()))) {
			ClientPlayNetworking.send(new WipeOreMeterPacket(InteractionHand.MAIN_HAND));
			item.remove(TFDataComponents.ORE_DATA.value());
			item.remove(TFDataComponents.ORE_FILTER.value());
			instance.level().playSound(instance, instance.blockPosition(), TFSounds.ORE_METER_CLEAR.value(), SoundSource.PLAYERS, 1.25F, instance.level().getRandom().nextFloat() * 0.2F + 0.6F);
		}
	}
}
