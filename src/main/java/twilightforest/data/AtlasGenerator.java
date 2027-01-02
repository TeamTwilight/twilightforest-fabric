package twilightforest.data;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricCodecDataProvider;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.client.renderer.texture.atlas.SpriteSources;
import net.minecraft.client.renderer.texture.atlas.sources.SingleFile;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import twilightforest.TwilightForestMod;
import twilightforest.client.MagicPaintingTextureManager;
import twilightforest.entity.MagicPaintingVariant;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class AtlasGenerator extends FabricCodecDataProvider<List<SpriteSource>> {
	public static final Map<ResourceLocation, MagicPaintingVariant> MAGIC_PAINTING_HELPER = new HashMap<>();

	private static final ResourceLocation SHIELD_PATTERNS_ATLAS = new ResourceLocation("shield_patterns");

	private final Map<ResourceLocation, SourceList> atlases = new HashMap<>();

	public AtlasGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> provider) {
		super(output, provider, PackOutput.Target.RESOURCE_PACK, "atlases", SpriteSources.FILE_CODEC);
	}

	@Override
	protected void configure(BiConsumer<ResourceLocation, List<SpriteSource>> provider, HolderLookup.Provider lookup) {
		gather();
		atlases.forEach((id, sourceList) -> provider.accept(id, sourceList.sources));
	}

	@Override
	public String getName() {
		return "TF Atlas Generator";
	}

	protected void gather() {
		this.atlas(SHIELD_PATTERNS_ATLAS).addSource(new SingleFile(TwilightForestMod.prefix("entity/knightmetal_shield"), Optional.empty()));
		this.atlas(MagicPaintingTextureManager.ATLAS_INFO_LOCATION).addSource(new SingleFile(MagicPaintingTextureManager.BACK_SPRITE_LOCATION, Optional.empty()));

		MAGIC_PAINTING_HELPER.forEach((location, parallaxVariant) -> {
			location = location.withPrefix(MagicPaintingTextureManager.MAGIC_PAINTING_PATH + "/");
			for (MagicPaintingVariant.Layer layer : parallaxVariant.layers()) {
				this.atlas(MagicPaintingTextureManager.ATLAS_INFO_LOCATION).addSource(new SingleFile(location.withSuffix("/" + layer.path()), Optional.empty()));
			}
		});
	}

	private SourceList atlas(ResourceLocation id) {
		return atlases.computeIfAbsent(id, i -> new SourceList(new ArrayList<>()));
	}

	protected record SourceList(List<SpriteSource> sources) {
		public void addSource(SpriteSource source) {
			sources.add(source);
		}
	}
}
