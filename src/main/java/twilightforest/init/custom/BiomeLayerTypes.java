package twilightforest.init.custom;

import com.mojang.serialization.Codec;
import twilightforest.TFRegistries;
import twilightforest.TwilightForestMod;
import twilightforest.fabric.registry.LazyHolder;
import twilightforest.fabric.registry.LazyRegistrar;
import twilightforest.world.components.layer.*;
import twilightforest.world.components.layer.vanillalegacy.BiomeLayerType;
import twilightforest.world.components.layer.vanillalegacy.SmoothLayer;
import twilightforest.world.components.layer.vanillalegacy.ZoomLayer;

import java.util.function.Supplier;

public class BiomeLayerTypes {
	public static final LazyRegistrar<BiomeLayerType> BIOME_LAYER_TYPES = LazyRegistrar.create(TFRegistries.Keys.BIOME_LAYER_TYPE, TwilightForestMod.ID);
	public static final Codec<BiomeLayerType> CODEC = Codec.lazyInitialized(TFRegistries.BIOME_LAYER_TYPE::byNameCodec);

	public static final LazyHolder<BiomeLayerType, BiomeLayerType> RANDOM_BIOMES = registerType("random_biomes", () -> () -> RandomBiomeLayer.Factory.CODEC);
	public static final LazyHolder<BiomeLayerType, BiomeLayerType> KEY_BIOMES = registerType("key_biomes", () -> () -> KeyBiomesLayer.Factory.CODEC);
	public static final LazyHolder<BiomeLayerType, BiomeLayerType> COMPANION_BIOMES = registerType("companion_biomes", () -> () -> CompanionBiomesLayer.Factory.CODEC);
	public static final LazyHolder<BiomeLayerType, BiomeLayerType> ZOOM = registerType("zoom", () -> () -> ZoomLayer.Factory.CODEC);
	public static final LazyHolder<BiomeLayerType, BiomeLayerType> STABILIZE = registerType("stabilize", () -> () -> StabilizeLayer.Factory.CODEC);
	public static final LazyHolder<BiomeLayerType, BiomeLayerType> BORDER = registerType("border", () -> () -> BorderLayer.Factory.CODEC);
	public static final LazyHolder<BiomeLayerType, BiomeLayerType> SEAM = registerType("seam", () -> () -> SeamLayer.Factory.CODEC);
	public static final LazyHolder<BiomeLayerType, BiomeLayerType> SMOOTH = registerType("smooth", () -> () -> SmoothLayer.Factory.CODEC);
	public static final LazyHolder<BiomeLayerType, BiomeLayerType> FILTERED = registerType("filtered", () -> () -> FilteredBiomeLayer.Factory.CODEC);
	public static final LazyHolder<BiomeLayerType, BiomeLayerType> MEDIAN = registerType("median", () -> () -> MedianLayer.Factory.CODEC);

	private static LazyHolder<BiomeLayerType, BiomeLayerType> registerType(String name, Supplier<BiomeLayerType> factory) {
		return BIOME_LAYER_TYPES.register(name, factory);
	}
}
