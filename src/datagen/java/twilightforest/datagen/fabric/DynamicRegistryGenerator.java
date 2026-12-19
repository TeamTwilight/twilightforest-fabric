package twilightforest.datagen.fabric;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import twilightforest.TFRegistries;
import twilightforest.init.custom.WoodPalettes;

import java.util.concurrent.CompletableFuture;

public class DynamicRegistryGenerator extends FabricDynamicRegistryProvider {

	public DynamicRegistryGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void configure(HolderLookup.Provider registries, Entries entries) {
		entries.addAll(registries.lookupOrThrow(Registries.FEATURE));
		entries.addAll(registries.lookupOrThrow(Registries.PLACED_FEATURE));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.STRUCTURE_SPELEOTHEM_SETTINGS));
		entries.addAll(registries.lookupOrThrow(Registries.STRUCTURE));
		entries.addAll(registries.lookupOrThrow(Registries.STRUCTURE_SET));
		entries.addAll(registries.lookupOrThrow(Registries.CARVER));
		entries.addAll(registries.lookupOrThrow(Registries.DENSITY_FUNCTION));
		entries.addAll(registries.lookupOrThrow(Registries.NOISE_SETTINGS));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.BIOME_STACK));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.BIOME_TERRAIN_DATA));
		entries.addAll(registries.lookupOrThrow(Registries.DIMENSION_TYPE));
		entries.addAll(registries.lookupOrThrow(Registries.LEVEL_STEM));
		entries.addAll(registries.lookupOrThrow(Registries.BIOME));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.WOOD_PALETTES));
		addVanillaWoodPalettes(registries, entries);
		entries.addAll(registries.lookupOrThrow(Registries.DAMAGE_TYPE));
		entries.addAll(registries.lookupOrThrow(Registries.TRIM_MATERIAL));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.RESTRICTIONS));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.MAGIC_PAINTINGS));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.CHUNK_BLANKET_PROCESSORS));
		entries.addAll(registries.lookupOrThrow(Registries.BANNER_PATTERN));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.DWARF_RABBIT_VARIANT));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.TRAVELLERS_MODIFIERS));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.TINY_BIRD_VARIANT));
		entries.addAll(registries.lookupOrThrow(Registries.JUKEBOX_SONG));
		entries.addAll(registries.lookupOrThrow(Registries.ENCHANTMENT));
		entries.addAll(registries.lookupOrThrow(TFRegistries.Keys.TEMPLATE_MARKER_HANDLER_LIST));
		entries.addAll(registries.lookupOrThrow(Registries.TIMELINE));
		entries.addAll(registries.lookupOrThrow(Registries.WORLD_CLOCK));
		entries.addAll(registries.lookupOrThrow(Registries.LOOT_TABLE));
		entries.addAll(registries.lookupOrThrow(Registries.ADVANCEMENT));
		entries.addAll(registries.lookupOrThrow(Registries.RECIPE));
		entries.addAll(registries.lookupOrThrow(Registries.CONTEXT_INT_PROVIDER));
	}

	private static void addVanillaWoodPalettes(HolderLookup.Provider registries, Entries entries) {
		var palettes = registries.lookupOrThrow(TFRegistries.Keys.WOOD_PALETTES);
		entries.add(palettes.getOrThrow(WoodPalettes.OAK));
		entries.add(palettes.getOrThrow(WoodPalettes.SPRUCE));
		entries.add(palettes.getOrThrow(WoodPalettes.BIRCH));
		entries.add(palettes.getOrThrow(WoodPalettes.JUNGLE));
		entries.add(palettes.getOrThrow(WoodPalettes.ACACIA));
		entries.add(palettes.getOrThrow(WoodPalettes.DARK_OAK));
		entries.add(palettes.getOrThrow(WoodPalettes.CRIMSON));
		entries.add(palettes.getOrThrow(WoodPalettes.WARPED));
		entries.add(palettes.getOrThrow(WoodPalettes.VANGROVE));
	}

	@Override
	public String getName() {
		return "TF Dynamic Registries";
	}
}
