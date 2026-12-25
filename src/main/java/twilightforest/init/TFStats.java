package twilightforest.init;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;
import twilightforest.TwilightForestMod;
import twilightforest.fabric.registry.LazyHolder;
import twilightforest.fabric.registry.LazyRegistrar;

import java.util.ArrayList;
import java.util.List;

public class TFStats {

	public static final LazyRegistrar<ResourceLocation> STATS = LazyRegistrar.create(Registries.CUSTOM_STAT, TwilightForestMod.ID);
	private static final List<Runnable> STAT_SETUP = new ArrayList<>();

	public static final LazyHolder<ResourceLocation, ResourceLocation> BUGS_SQUISHED = makeTFStat("bugs_squished");
	public static final LazyHolder<ResourceLocation, ResourceLocation> UNCRAFTING_TABLE_INTERACTIONS = makeTFStat("uncrafting_table_interactions");
	public static final LazyHolder<ResourceLocation, ResourceLocation> TROPHY_PEDESTALS_ACTIVATED = makeTFStat("trophy_pedestals_activated");
	public static final LazyHolder<ResourceLocation, ResourceLocation> E115_SLICES_EATEN = makeTFStat("e115_slices_eaten");
	public static final LazyHolder<ResourceLocation, ResourceLocation> TORCHBERRIES_HARVESTED = makeTFStat("torchberries_harvested");
	public static final LazyHolder<ResourceLocation, ResourceLocation> BLOCKS_CRUMBLED = makeTFStat("blocks_crumbled");
	public static final LazyHolder<ResourceLocation, ResourceLocation> LIFE_CHARMS_ACTIVATED = makeTFStat("life_charms_activated");
	public static final LazyHolder<ResourceLocation, ResourceLocation> KEEPING_CHARMS_ACTIVATED = makeTFStat("keeping_charms_activated");
	public static final LazyHolder<ResourceLocation, ResourceLocation> SKULL_CANDLES_MADE = makeTFStat("skull_candles_made");
	public static final LazyHolder<ResourceLocation, ResourceLocation> TF_SHIELDS_BROKEN = makeTFStat("tf_shields_broken");

	private static LazyHolder<ResourceLocation, ResourceLocation> makeTFStat(String key) {
		ResourceLocation resourcelocation = TwilightForestMod.prefix(key);
		STAT_SETUP.add(() -> Stats.CUSTOM.get(resourcelocation, StatFormatter.DEFAULT));
		return STATS.register(key, () -> resourcelocation);
	}

	public static void init() {
		STAT_SETUP.forEach(Runnable::run);
	}
}
