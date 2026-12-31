package twilightforest.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import org.jspecify.annotations.Nullable;
import twilightforest.TFCommon;
import twilightforest.TFRegistries;
import twilightforest.datagen.assets.*;
import twilightforest.datagen.assets.models.ModelGenerator;
import twilightforest.datagen.data.custom.*;
import twilightforest.datagen.data.custom.stalactites.StalactiteGenerator;
import twilightforest.datagen.data.custom.structuredefinitions.CampStructureDefinitionGenerator;
import twilightforest.datagen.data.custom.structuredefinitions.FinalCastleStructureDefinitionGenerator;
import twilightforest.datagen.data.custom.structuredefinitions.LichTowerStructureDefinitionGenerator;
import twilightforest.datagen.data.custom.structuredefinitions.NagaCourtyardStructureDefinitionGenerator;
import twilightforest.datagen.data.reloadable.TFAdvancementSubProvider;
import twilightforest.datagen.data.reloadable.TFContextIntProviders;
import twilightforest.datagen.data.reloadable.TFRecipeProvider;
import twilightforest.datagen.data.reloadable.loot.*;
import twilightforest.datagen.data.tags.*;
import twilightforest.datagen.data.world.*;
import twilightforest.datagen.fabric.DynamicRegistryGenerator;
import twilightforest.loot.TFLootTables;

import java.util.List;
import java.util.Set;

public class DataGenerators implements DataGeneratorEntrypoint {

	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		// Tags
		pack.addProvider(BannerPatternTagGenerator::new);
		pack.addProvider(BiomeTagGenerator::new);
		pack.addProvider(BlockEntityTypeTagGenerator::new);
		pack.addProvider(BlockTagGenerator::new);
		pack.addProvider(DamageTypeTagGenerator::new);
		pack.addProvider(DimensionTypeTagGenerator::new);
		pack.addProvider(EntityTypeTagGenerator::new);
		pack.addProvider(ItemTagGenerator::new);
		pack.addProvider(PaintingVariantTagGenerator::new);
		pack.addProvider(StructureTagGenerator::new);
		pack.addProvider(TimelineTagGenerator::new);
		pack.addProvider(WoodPaletteTagGenerator::new);

		// Everything else
		pack.addProvider((FabricDataGenerator.Pack.Factory<QuestGenerator>) QuestGenerator::new);
		pack.addProvider((FabricDataGenerator.Pack.Factory<StalactiteGenerator>) StalactiteGenerator::new);
		pack.addProvider(CampStructureDefinitionGenerator::new);
		pack.addProvider(FinalCastleStructureDefinitionGenerator::new);
		pack.addProvider(LichTowerStructureDefinitionGenerator::new);
		pack.addProvider(NagaCourtyardStructureDefinitionGenerator::new);

		// Dynamic registries
		pack.addProvider(DynamicRegistryGenerator::new);

		// Assets
		pack.addProvider(AtlasGenerator::new);
		pack.addProvider((FabricDataGenerator.Pack.Factory<EquipmentAssetsGenerator>) EquipmentAssetsGenerator::new);
		pack.addProvider(ModelGenerator::new);
		pack.addProvider((FabricDataGenerator.Pack.Factory<ParticleGenerator>) ParticleGenerator::new);
		pack.addProvider((FabricDataGenerator.Pack.Factory<SoundGenerator>) SoundGenerator::new);
		pack.addProvider(LangGenerator::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder
			.add(Registries.FEATURE, TFFeatureGenerator::bootstrap)
			.add(Registries.PLACED_FEATURE, TFPlacedFeatureGenerator::bootstrap)
			.add(TFRegistries.Keys.STRUCTURE_SPELEOTHEM_SETTINGS, StructureSpeleothemConfigGenerator::bootstrap)
			.add(Registries.STRUCTURE, TFStructureGenerator::bootstrap)
			.add(Registries.STRUCTURE_SET, TFStructureSetGenerator::bootstrap)
			.add(Registries.CARVER, TFCaveCarverGenerator::bootstrap)
			.add(Registries.DENSITY_FUNCTION, TFDensityFunctionGenerator::bootstrap)
			.add(Registries.NOISE_SETTINGS, TFDimensionGenerator::bootstrapNoise)
			.add(TFRegistries.Keys.BIOME_STACK, TFBiomeLayerGenerator::bootstrap)
			.add(TFRegistries.Keys.BIOME_TERRAIN_DATA, TFBiomeLayerGenerator::bootstrapData)
			.add(Registries.DIMENSION_TYPE, TFDimensionGenerator::bootstrapType)
			.add(Registries.LEVEL_STEM, TFDimensionGenerator::bootstrapStem)
			.add(Registries.BIOME, TFBiomeGenerator::bootstrap)
			.add(TFRegistries.Keys.WOOD_PALETTES, WoodPaletteGenerator::bootstrap)
			.add(Registries.DAMAGE_TYPE, TFDamageTypeGenerator::bootstrap)
			.add(Registries.TRIM_MATERIAL, TFTrimMaterialGenerator::bootstrap)
			.add(TFRegistries.Keys.RESTRICTIONS, RestrictionGenerator::bootstrap)
			.add(TFRegistries.Keys.MAGIC_PAINTINGS, MagicPaintingVariantGenerator::bootstrap)
			.add(TFRegistries.Keys.CHUNK_BLANKET_PROCESSORS, ChunkBlanketProcessorGenerator::bootstrap)
			.add(Registries.BANNER_PATTERN, TFBannerPatternGenerator::bootstrap)
			.add(TFRegistries.Keys.DWARF_RABBIT_VARIANT, DwarfRabbitVariantGenerator::bootstrap)
			.add(TFRegistries.Keys.TRAVELLERS_MODIFIERS, TravellersModifierGenerator::bootstrap)
			.add(TFRegistries.Keys.TINY_BIRD_VARIANT, TinyBirdVariantGenerator::bootstrap)
			.add(Registries.JUKEBOX_SONG, TFJukeboxSongGenerator::bootstrap)
			.add(Registries.ENCHANTMENT, TFEnchantmentsGenerator::bootstrap)
			.add(TFRegistries.Keys.TEMPLATE_MARKER_HANDLER_LIST, TemplateMarkerHandlerGenerator::bootstrap)
			.add(Registries.TIMELINE, TFTimelineGenerator::bootstrap)
			.add(Registries.WORLD_CLOCK, TFWorldClockGenerator::bootstrap);
	}

	@Override
	public void buildReloadableRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder
			.add(
				Registries.LOOT_TABLE,
				new LootTableProvider(
					TFLootTables.allBuiltin(),
					List.of(
						new LootTableProvider.SubProviderEntry(TFBlockLoot::new, LootContextParamSets.BLOCK),
						new LootTableProvider.SubProviderEntry(TFBlockInteractLoot::new, LootContextParamSets.BLOCK_INTERACT),
						new LootTableProvider.SubProviderEntry(TFChestLoot::new, LootContextParamSets.CHEST),
						new LootTableProvider.SubProviderEntry(TFEntityLoot::new, LootContextParamSets.ENTITY),
						new LootTableProvider.SubProviderEntry(TFEntityInteractLoot::new, LootContextParamSets.ENTITY_INTERACT),
						new LootTableProvider.SubProviderEntry(TFSpecialLoot::new, LootContextParamSets.EMPTY)
					)
				)
			).add(
				Registries.ADVANCEMENT,
				new AdvancementProvider(
					List.of(TFAdvancementSubProvider::new)
				)
			).add(
				new MultiRegistryBootstrap() {
					@Override
					public Set<ResourceKey<? extends Registry<?>>> requestedRegistries() {
						return Set.of(Registries.RECIPE, Registries.ADVANCEMENT);
					}

					@Override
					public void run(MultiRegistryBootstrap.BootstrapGetter registries) {
						new TFRecipeProvider(registries.get(Registries.RECIPE), registries.get(Registries.ADVANCEMENT)).buildRecipes();
					}
				}
			).add(
				Registries.CONTEXT_INT_PROVIDER,
				TFContextIntProviders::bootstrap
			);
	}

	@Override
	public @Nullable String getEffectiveModId() {
		return TFCommon.ID;
	}
}
