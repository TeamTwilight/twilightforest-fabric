package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.WritableLevelData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.asmhooks.ClientHooks;
import twilightforest.asmhooks.EntityHooks;
import twilightforest.client.TwilightForestRenderInfo;
import twilightforest.fabric.interfaces.extensions.TwilightForestClientLevelExtension;
import twilightforest.fabric.util.PartEntity;
import twilightforest.init.TFDimension;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Mixin(ClientLevel.class)
abstract class ClientLevelMixin extends Level implements TwilightForestClientLevelExtension {
	protected ClientLevelMixin(WritableLevelData levelData, ResourceKey<Level> dimension, RegistryAccess registryAccess, Holder<DimensionType> dimensionTypeRegistration, boolean isClientSide, boolean isDebug, long biomeZoomSeed, int maxChainedNeighborUpdates) {
		super(levelData, dimension, registryAccess, dimensionTypeRegistration, isClientSide, isDebug, biomeZoomSeed, maxChainedNeighborUpdates);
	}

	@Unique
	private final List<PartEntity<?>> tf$multipartParts = new ArrayList<>();

	@Override
	public Collection<? extends PartEntity<?>> twilightforest$parts() {
		return tf$multipartParts;
	}

	@Override
	public void twilightforest$addClientMultipart(PartEntity<?> partEntity) {
		tf$multipartParts.add(partEntity);
	}

	@Override
	public void twilightforest$removeClientMultipart(PartEntity<?> partEntity) {
		tf$multipartParts.remove(partEntity);
	}

	@Shadow
	@Final
	private Minecraft minecraft;

	@Inject(
		method = "tickWeatherEffects()V",
		at = @At("HEAD"),
		cancellable = true
	)
	private void tf$tickWeatherEffects(CallbackInfo ci) {
		ClientLevel self = (ClientLevel) (Object) this;
		if (self.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE) && TwilightForestRenderInfo.tickRain(self, self.getGameTime(), this.minecraft.gameRenderer.mainCamera()))
			ci.cancel();
	}

	@WrapOperation(
		method = "tickNonPassenger(Lnet/minecraft/world/entity/Entity;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;tick()V"
		)
	)
	private void tf$tickNonPassenger(
		Entity instance,
		Operation<Void> original
	) {
		original.call(instance);
		EntityHooks.updateShields(instance);
		EntityHooks.preventHostileMountCrouching(instance);
		EntityHooks.updateOtherModifiers(instance);
	}

	@ModifyExpressionValue(
		method = "addBreakingBlockEffects(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;Z)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;shouldSpawnTerrainParticles()Z"
		)
	)
	private boolean tf$addBreakingBlockEffects(
		boolean original,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(argsOnly = true, name = "direction") Direction direction,
		@Local(name = "blockState") BlockState blockState
	) {
		return ClientHooks.addBreakingBlockEffects(original, (ClientLevel) (Object) this, pos, direction, blockState);
	}

	@ModifyExpressionValue(
		method = "addDestroyBlockEffect(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;shouldSpawnTerrainParticles()Z"
		)
	)
	private boolean tf$addDestroyBlockEffect(
		boolean original,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(argsOnly = true, name = "blockState") BlockState blockState
	) {
		return ClientHooks.addDestroyBlockEffects(original, (ClientLevel) (Object) this, pos, blockState);
	}
}
