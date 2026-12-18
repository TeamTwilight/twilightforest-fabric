package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.feature.Feature;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.feature.*;
import twilightforest.world.components.feature.templates.*;
import twilightforest.world.components.feature.trees.*;
import twilightforest.world.components.feature.trollcave.TrollBigMushgloomFeature;
import twilightforest.world.components.feature.trollcave.TrollHugeBrownMushroomFeature;
import twilightforest.world.components.feature.trollcave.TrollHugeRedMushroomFeature;

public class TFFeatureTypes {

	public static final Holder<MapCodec<? extends Feature>> SMALL_LAKE = RegistryUtil.registerFeatureType("small_lake", TFSmallLakeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> BIG_MUSHGLOOM = RegistryUtil.registerFeatureType("big_mushgloom", BigMushgloomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> CANOPY_BROWN_MUSHROOM = RegistryUtil.registerFeatureType("canopy_brown_mushroom", BrownCanopyMushroomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> CANOPY_RED_MUSHROOM = RegistryUtil.registerFeatureType("canopy_red_mushroom", RedCanopyMushroomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> MEGA_OAK = RegistryUtil.registerFeatureType("mega_oak", MegaOakTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> MEGA_CANOPY = RegistryUtil.registerFeatureType("mega_canopy", MegaCanopyTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> CAVE_STALACTITE = RegistryUtil.registerFeatureType("block_spike", BlockSpikeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> DARK_CANOPY_TREE = RegistryUtil.registerFeatureType("dark_canopy_tree", DarkCanopyTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> DRUID_HUT = RegistryUtil.registerFeatureType("druid_hut", DruidHutFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FALLEN_HOLLOW_LOG = RegistryUtil.registerFeatureType("fallen_hollow_log", FallenHollowLogFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FALLEN_LEAVES = RegistryUtil.registerFeatureType("fallen_leaves", FallenLeavesFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FALLEN_SMALL_LOG = RegistryUtil.registerFeatureType("fallen_small_log", SmallFallenLogFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FIRE_JET = RegistryUtil.registerFeatureType("fire_jet", FireJetFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FOUNDATION = RegistryUtil.registerFeatureType("foundation", FoundationFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> GRAVEYARD = RegistryUtil.registerFeatureType("graveyard", GraveyardFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> GROVE_RUINS = RegistryUtil.registerFeatureType("grove_ruins", GroveRuinsFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> HOLLOW_STUMP = RegistryUtil.registerFeatureType("hollow_stump", HollowStumpFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> HUGE_LILY_PAD = RegistryUtil.registerFeatureType("huge_lily_pad", HugeLilypadFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> HUGE_WATER_LILY = RegistryUtil.registerFeatureType("huge_water_lily", HugeWaterLilyFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> LAMPPOSTS = RegistryUtil.registerFeatureType("lampposts", LampostFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> LARGE_WINTER_TREE = RegistryUtil.registerFeatureType("large_winter_tree", LargeWinterTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> MINERS_TREE = RegistryUtil.registerFeatureType("miners_tree", MiningTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> MONOLITH = RegistryUtil.registerFeatureType("monolith", MonolithFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> MYCELIUM_BLOB = RegistryUtil.registerFeatureType("mycelium_blob", CheckAbovePatchFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> BERRY_BUSH = RegistryUtil.registerFeatureType("berry_bush", BerryBushFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> UNDERGROUND_PLANTS = RegistryUtil.registerFeatureType("underground_plants", UndergroundPlantFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> TROLL_BIG_MUSHGLOOM = RegistryUtil.registerFeatureType("troll_cave_big_mushgloom", TrollBigMushgloomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> TROLL_HUGE_RED_MUSHROOM = RegistryUtil.registerFeatureType("troll_cave_huge_red_mushroom", TrollHugeRedMushroomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> TROLL_HUGE_BROWN_MUSHROOM = RegistryUtil.registerFeatureType("troll_cave_huge_brown_mushroom", TrollHugeBrownMushroomFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> STONE_CIRCLE = RegistryUtil.registerFeatureType("stone_circle", StoneCircleFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> THORNS = RegistryUtil.registerFeatureType("thorns", ThornFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> TREE_OF_TIME = RegistryUtil.registerFeatureType("tree_of_time", TimeTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> WEBS = RegistryUtil.registerFeatureType("webs", WebFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> SIMPLE_WELL = RegistryUtil.registerFeatureType("simple_well", SimpleWellFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> FANCY_WELL = RegistryUtil.registerFeatureType("fancy_well", FancyWellFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> WOOD_ROOTS = RegistryUtil.registerFeatureType("wood_roots", WoodRootFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> SNOW_UNDER_TREES = RegistryUtil.registerFeatureType("snow_under_trees", SnowUnderTreeFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> ENCHANTED_FOREST_VINES = RegistryUtil.registerFeatureType("enchanted_forest_vines", EnchantedForestVinesFeature.MAP_CODEC);
	public static final Holder<MapCodec<? extends Feature>> WEIGHTED_LIST_SELECTOR = RegistryUtil.registerFeatureType("weighted_list", WeightedListFeature.MAP_CODEC); // TODO: Perhaps we should use WeightedRandomSelectorFeature instead?

	public static void register() {
		TFCommon.LOGGER.info("Registering feature types...");
	}
}
