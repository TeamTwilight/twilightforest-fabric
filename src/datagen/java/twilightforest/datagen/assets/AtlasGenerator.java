package twilightforest.datagen.assets;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricCodecDataProvider;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.client.renderer.texture.atlas.SpriteSources;
import net.minecraft.client.renderer.texture.atlas.sources.PalettedPermutations;
import net.minecraft.client.renderer.texture.atlas.sources.SingleFile;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.AtlasIds;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import twilightforest.TFCommon;
import twilightforest.client.MagicPaintingAtlasInfo;
import twilightforest.entity.MagicPaintingVariant;
import twilightforest.init.TFTrimMaterials;
import twilightforest.init.custom.MagicPaintingVariants;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class AtlasGenerator extends FabricCodecDataProvider<List<SpriteSource>> {

	private static final Codec<List<SpriteSource>> CODEC = SpriteSources.CODEC.listOf().fieldOf("sources").codec();

	private final Map<Identifier, SourceList> atlases = new HashMap<>();

	public AtlasGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
		super(output, provider, PackOutput.Target.RESOURCE_PACK, "atlases", CODEC);
	}

	@Override
	public String getName() {
		return "TF Atlas Provider";
	}

	@Override
	protected void configure(BiConsumer<Identifier, List<SpriteSource>> provider, HolderLookup.Provider registryLookup) {
		gather();
		atlases.forEach((id, sourceList) ->
			provider.accept(id, sourceList.sources)
		);
	}

	private void gather() {
		atlas(AtlasIds.SHIELD_PATTERNS).addSource(new SingleFile(TFCommon.prefix("entity/knightmetal_shield"), Optional.of(TFCommon.prefix("entity/shield/knightmetal_shield"))));
		atlas(MagicPaintingAtlasInfo.ATLAS_INFO_LOCATION).addSource(new SingleFile(MagicPaintingAtlasInfo.BACK_SPRITE_LOCATION, Optional.empty()));

		MagicPaintingVariants.MAGIC_PAINTING_ATLAS_HELPER.forEach((location, parallaxVariant) -> {
			location = location.withPrefix(MagicPaintingAtlasInfo.MAGIC_PAINTING_PATH + "/");
			for (MagicPaintingVariant.Layer layer : parallaxVariant.layers()) {
				atlas(MagicPaintingAtlasInfo.ATLAS_INFO_LOCATION).addSource(new SingleFile(location.withSuffix("/" + layer.path()), Optional.empty()));
			}
		});

		Identifier trimPalette = Identifier.withDefaultNamespace("trim_base");
		Map<String, Identifier> trimPermutations = trimPermutations();
		atlas(AtlasIds.ITEMS).addSource(new PalettedPermutations(
			List.of(
				ItemModelGenerators.TRIM_PREFIX_HELMET,
				ItemModelGenerators.TRIM_PREFIX_CHESTPLATE,
				ItemModelGenerators.TRIM_PREFIX_LEGGINGS,
				ItemModelGenerators.TRIM_PREFIX_BOOTS
			),
			trimPalette,
			trimPermutations
		));
	}

	private Map<String, Identifier> trimPermutations() {
		return ImmutableMap.of(
			"ironwood", TFTrimMaterials.IRONWOOD_PALETTE,
			"steeleaf", TFTrimMaterials.STEELEAF_PALETTE,
			"knightmetal", TFTrimMaterials.KNIGHTMETAL_PALETTE,
			"fiery", TFTrimMaterials.FIERY_PALETTE,
			"naga_scale", TFTrimMaterials.NAGA_SCALE_PALETTE,
			"carminite", TFTrimMaterials.CARMINITE_PALETTE
		);
	}

	private SourceList atlas(Identifier id) {
		return atlases.computeIfAbsent(id, _ -> new SourceList());
	}

	private static final class SourceList {
		private final List<SpriteSource> sources = new ArrayList<>();

		private SourceList() {
		}

		public void addSource(SpriteSource source) {
			sources.add(source);
		}
	}
}
