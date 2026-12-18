package twilightforest.init.custom;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import twilightforest.TFCommon;
import twilightforest.TFRegistries;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.layer.*;
import twilightforest.world.components.layer.vanillalegacy.BiomeLayerType;
import twilightforest.world.components.layer.vanillalegacy.SmoothLayer;
import twilightforest.world.components.layer.vanillalegacy.ZoomLayer;

public class BiomeLayerTypes {

	public static final Codec<BiomeLayerType> CODEC = Codec.lazyInitialized(TFRegistries.BIOME_LAYER_TYPE::byNameCodec);

	public static final Holder<BiomeLayerType> RANDOM_BIOMES = RegistryUtil.registerBiomeLayerType("random_biomes", () -> RandomBiomeLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> KEY_BIOMES = RegistryUtil.registerBiomeLayerType("key_biomes", () -> KeyBiomesLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> COMPANION_BIOMES = RegistryUtil.registerBiomeLayerType("companion_biomes", () -> CompanionBiomesLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> ZOOM = RegistryUtil.registerBiomeLayerType("zoom", () -> ZoomLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> STABILIZE = RegistryUtil.registerBiomeLayerType("stabilize", () -> StabilizeLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> BORDER = RegistryUtil.registerBiomeLayerType("border", () -> BorderLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> SEAM = RegistryUtil.registerBiomeLayerType("seam", () -> SeamLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> SMOOTH = RegistryUtil.registerBiomeLayerType("smooth", () -> SmoothLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> FILTERED = RegistryUtil.registerBiomeLayerType("filtered", () -> FilteredBiomeLayer.Factory.CODEC);
	public static final Holder<BiomeLayerType> MEDIAN = RegistryUtil.registerBiomeLayerType("median", () -> MedianLayer.Factory.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering biome layer types...");
	}
}
