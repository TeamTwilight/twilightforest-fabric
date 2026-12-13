package twilightforest.fabric.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.WritableLevelData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.client.TwilightForestRenderInfo;
import twilightforest.init.TFDimension;

@Mixin(ClientLevel.class)
abstract class ClientLevelMixin extends Level {

	@Shadow
	@Final
	private Minecraft minecraft;

	protected ClientLevelMixin(WritableLevelData levelData, ResourceKey<Level> dimension, RegistryAccess registryAccess, Holder<DimensionType> dimensionTypeRegistration, boolean isClientSide, boolean isDebug, long biomeZoomSeed, int maxChainedNeighborUpdates) {
		super(levelData, dimension, registryAccess, dimensionTypeRegistration, isClientSide, isDebug, biomeZoomSeed, maxChainedNeighborUpdates);
	}

	@Inject(
		method = "tickWeatherEffects()V",
		at = @At("HEAD"),
		cancellable = true,
		allow = 1
	)
	private void tf$tickWeatherEffects(CallbackInfo ci) {
		ClientLevel self = (ClientLevel) (Object) this;
		if (Minecraft.getInstance().level.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE) && TwilightForestRenderInfo.tickRain(self, this.getGameTime(), this.minecraft.gameRenderer.mainCamera()))
			ci.cancel();
	}
}
