package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.level.block.entity.BlockEntityType;
import twilightforest.TFCommon;
import twilightforest.block.entity.*;
import twilightforest.block.entity.bookshelf.ChiseledCanopyShelfBlockEntity;
import twilightforest.block.entity.spawner.*;
import twilightforest.fabric.util.RegistryUtil;

import java.util.Set;

public class TFBlockEntities {

	public static final Holder<BlockEntityType<AntibuilderBlockEntity>> ANTIBUILDER = RegistryUtil.registerBlockEntityType("antibuilder",
		new BlockEntityType<>(AntibuilderBlockEntity::new, Set.of(TFBlocks.ANTIBUILDER.value())));
	public static final Holder<BlockEntityType<CinderFurnaceBlockEntity>> CINDER_FURNACE = RegistryUtil.registerBlockEntityType("cinder_furnace",
		new BlockEntityType<>(CinderFurnaceBlockEntity::new, Set.of(TFBlocks.CINDER_FURNACE.value())));
	public static final Holder<BlockEntityType<CarminiteReactorBlockEntity>> CARMINITE_REACTOR = RegistryUtil.registerBlockEntityType("carminite_reactor",
		new BlockEntityType<>(CarminiteReactorBlockEntity::new, Set.of(TFBlocks.CARMINITE_REACTOR.value())));
	public static final Holder<BlockEntityType<ReactorDebrisBlockEntity>> REACTOR_DEBRIS = RegistryUtil.registerBlockEntityType("reactor_debris",
		new BlockEntityType<>(ReactorDebrisBlockEntity::new, Set.of(TFBlocks.REACTOR_DEBRIS.value())));
	public static final Holder<BlockEntityType<FireJetBlockEntity>> FLAME_JET = RegistryUtil.registerBlockEntityType("flame_jet",
		new BlockEntityType<>(FireJetBlockEntity::new, Set.of(TFBlocks.FIRE_JET.value(), TFBlocks.ENCASED_FIRE_JET.value())));
	public static final Holder<BlockEntityType<GhastTrapBlockEntity>> GHAST_TRAP = RegistryUtil.registerBlockEntityType("ghast_trap",
		new BlockEntityType<>(GhastTrapBlockEntity::new, Set.of(TFBlocks.GHAST_TRAP.value())));
	public static final Holder<BlockEntityType<TFSmokerBlockEntity>> SMOKER = RegistryUtil.registerBlockEntityType("smoker",
		new BlockEntityType<>(TFSmokerBlockEntity::new, Set.of(TFBlocks.SMOKER.value(), TFBlocks.ENCASED_SMOKER.value())));
	public static final Holder<BlockEntityType<CarminiteBuilderBlockEntity>> TOWER_BUILDER = RegistryUtil.registerBlockEntityType("tower_builder",
		new BlockEntityType<>(CarminiteBuilderBlockEntity::new, Set.of(TFBlocks.CARMINITE_BUILDER.value())));
	public static final Holder<BlockEntityType<TrophyBlockEntity>> TROPHY = RegistryUtil.registerBlockEntityType("trophy",
		new BlockEntityType<>(TrophyBlockEntity::new, Set.of(TFBlocks.NAGA_TROPHY.value(), TFBlocks.LICH_TROPHY.value(), TFBlocks.MINOSHROOM_TROPHY.value(),
			TFBlocks.HYDRA_TROPHY.value(), TFBlocks.KNIGHT_PHANTOM_TROPHY.value(), TFBlocks.UR_GHAST_TROPHY.value(), TFBlocks.ALPHA_YETI_TROPHY.value(),
			TFBlocks.SNOW_QUEEN_TROPHY.value(), TFBlocks.QUEST_RAM_TROPHY.value(), TFBlocks.NAGA_WALL_TROPHY.value(), TFBlocks.LICH_WALL_TROPHY.value(),
			TFBlocks.MINOSHROOM_WALL_TROPHY.value(), TFBlocks.HYDRA_WALL_TROPHY.value(), TFBlocks.KNIGHT_PHANTOM_WALL_TROPHY.value(), TFBlocks.UR_GHAST_WALL_TROPHY.value(),
			TFBlocks.ALPHA_YETI_WALL_TROPHY.value(), TFBlocks.SNOW_QUEEN_WALL_TROPHY.value(), TFBlocks.QUEST_RAM_WALL_TROPHY.value())));
	public static final Holder<BlockEntityType<AlphaYetiSpawnerBlockEntity>> ALPHA_YETI_SPAWNER = RegistryUtil.registerBlockEntityType("alpha_yeti_spawner",
		new BlockEntityType<>(AlphaYetiSpawnerBlockEntity::new, Set.of(TFBlocks.ALPHA_YETI_BOSS_SPAWNER.value())));
	public static final Holder<BlockEntityType<FinalBossSpawnerBlockEntity>> FINAL_BOSS_SPAWNER = RegistryUtil.registerBlockEntityType("final_boss_spawner",
		new BlockEntityType<>(FinalBossSpawnerBlockEntity::new, Set.of(TFBlocks.FINAL_BOSS_BOSS_SPAWNER.value())));
	public static final Holder<BlockEntityType<HydraSpawnerBlockEntity>> HYDRA_SPAWNER = RegistryUtil.registerBlockEntityType("hydra_boss_spawner",
		new BlockEntityType<>(HydraSpawnerBlockEntity::new, Set.of(TFBlocks.HYDRA_BOSS_SPAWNER.value())));
	public static final Holder<BlockEntityType<KnightPhantomSpawnerBlockEntity>> KNIGHT_PHANTOM_SPAWNER = RegistryUtil.registerBlockEntityType("knight_phantom_spawner",
		new BlockEntityType<>(KnightPhantomSpawnerBlockEntity::new, Set.of(TFBlocks.KNIGHT_PHANTOM_BOSS_SPAWNER.value())));
	public static final Holder<BlockEntityType<LichSpawnerBlockEntity>> LICH_SPAWNER = RegistryUtil.registerBlockEntityType("lich_spawner",
		new BlockEntityType<>(LichSpawnerBlockEntity::new, Set.of(TFBlocks.LICH_BOSS_SPAWNER.value())));
	public static final Holder<BlockEntityType<MinoshroomSpawnerBlockEntity>> MINOSHROOM_SPAWNER = RegistryUtil.registerBlockEntityType("minoshroom_spawner",
		new BlockEntityType<>(MinoshroomSpawnerBlockEntity::new, Set.of(TFBlocks.MINOSHROOM_BOSS_SPAWNER.value())));
	public static final Holder<BlockEntityType<NagaSpawnerBlockEntity>> NAGA_SPAWNER = RegistryUtil.registerBlockEntityType("naga_spawner",
		new BlockEntityType<>(NagaSpawnerBlockEntity::new, Set.of(TFBlocks.NAGA_BOSS_SPAWNER.value())));
	public static final Holder<BlockEntityType<SnowQueenSpawnerBlockEntity>> SNOW_QUEEN_SPAWNER = RegistryUtil.registerBlockEntityType("snow_queen_spawner",
		new BlockEntityType<>(SnowQueenSpawnerBlockEntity::new, Set.of(TFBlocks.SNOW_QUEEN_BOSS_SPAWNER.value())));
	public static final Holder<BlockEntityType<UrGhastSpawnerBlockEntity>> UR_GHAST_SPAWNER = RegistryUtil.registerBlockEntityType("tower_boss_spawner",
		new BlockEntityType<>(UrGhastSpawnerBlockEntity::new, Set.of(TFBlocks.UR_GHAST_BOSS_SPAWNER.value())));

	public static final Holder<BlockEntityType<CicadaBlockEntity>> CICADA = RegistryUtil.registerBlockEntityType("cicada",
		new BlockEntityType<>(CicadaBlockEntity::new, Set.of(TFBlocks.CICADA.value())));
	public static final Holder<BlockEntityType<FireflyBlockEntity>> FIREFLY = RegistryUtil.registerBlockEntityType("firefly",
		new BlockEntityType<>(FireflyBlockEntity::new, Set.of(TFBlocks.FIREFLY.value())));
	public static final Holder<BlockEntityType<MoonwormBlockEntity>> MOONWORM = RegistryUtil.registerBlockEntityType("moonworm",
		new BlockEntityType<>(MoonwormBlockEntity::new, Set.of(TFBlocks.MOONWORM.value())));

	public static final Holder<BlockEntityType<SkullChestBlockEntity>> SKULL_CHEST = RegistryUtil.registerBlockEntityType("skull_chest",
		new BlockEntityType<>(SkullChestBlockEntity::new, Set.of(TFBlocks.SKULL_CHEST.value())));
	public static final Holder<BlockEntityType<KeepsakeCasketBlockEntity>> KEEPSAKE_CASKET = RegistryUtil.registerBlockEntityType("keepsake_casket",
		new BlockEntityType<>(KeepsakeCasketBlockEntity::new, Set.of(TFBlocks.KEEPSAKE_CASKET.value())));
	public static final Holder<BlockEntityType<BrazierBlockEntity>> BRAZIER = RegistryUtil.registerBlockEntityType("brazier",
		new BlockEntityType<>(BrazierBlockEntity::new, Set.of(TFBlocks.BRAZIER.value())));

	public static final Holder<BlockEntityType<TFChestBlockEntity>> TF_CHEST = RegistryUtil.registerBlockEntityType("chest",
		new BlockEntityType<>(TFChestBlockEntity::new,
			Set.of(TFBlocks.TWILIGHT_OAK_CHEST.value(), TFBlocks.CANOPY_CHEST.value(), TFBlocks.MANGROVE_CHEST.value(),
			TFBlocks.DARK_CHEST.value(), TFBlocks.TIME_CHEST.value(), TFBlocks.TRANSFORMATION_CHEST.value(),
			TFBlocks.MINING_CHEST.value(), TFBlocks.SORTING_CHEST.value())));

	public static final Holder<BlockEntityType<TFTrappedChestBlockEntity>> TF_TRAPPED_CHEST = RegistryUtil.registerBlockEntityType("trapped_chest",
		new BlockEntityType<>(TFTrappedChestBlockEntity::new,
			Set.of(TFBlocks.TWILIGHT_OAK_TRAPPED_CHEST.value(), TFBlocks.CANOPY_TRAPPED_CHEST.value(), TFBlocks.MANGROVE_TRAPPED_CHEST.value(),
			TFBlocks.DARK_TRAPPED_CHEST.value(), TFBlocks.TIME_TRAPPED_CHEST.value(), TFBlocks.TRANSFORMATION_TRAPPED_CHEST.value(),
			TFBlocks.MINING_TRAPPED_CHEST.value(), TFBlocks.SORTING_TRAPPED_CHEST.value())));

	public static final Holder<BlockEntityType<SkullCandleBlockEntity>> SKULL_CANDLE = RegistryUtil.registerBlockEntityType("skull_candle",
		new BlockEntityType<>(SkullCandleBlockEntity::new,
			Set.of(TFBlocks.ZOMBIE_SKULL_CANDLE.value(), TFBlocks.ZOMBIE_WALL_SKULL_CANDLE.value(),
			TFBlocks.SKELETON_SKULL_CANDLE.value(), TFBlocks.SKELETON_WALL_SKULL_CANDLE.value(),
			TFBlocks.WITHER_SKELE_SKULL_CANDLE.value(), TFBlocks.WITHER_SKELE_WALL_SKULL_CANDLE.value(),
			TFBlocks.CREEPER_SKULL_CANDLE.value(), TFBlocks.CREEPER_WALL_SKULL_CANDLE.value(),
			TFBlocks.PLAYER_SKULL_CANDLE.value(), TFBlocks.PLAYER_WALL_SKULL_CANDLE.value(),
			TFBlocks.PIGLIN_SKULL_CANDLE.value(), TFBlocks.PIGLIN_WALL_SKULL_CANDLE.value())));

	public static final Holder<BlockEntityType<ChiseledCanopyShelfBlockEntity>> CHISELED_CANOPY_BOOKSHELF = RegistryUtil.registerBlockEntityType("chiseled_canopy_bookshelf",
		new BlockEntityType<>(ChiseledCanopyShelfBlockEntity::new, Set.of(TFBlocks.CHISELED_CANOPY_BOOKSHELF.value())));

	public static final Holder<BlockEntityType<GrowingBeanstalkBlockEntity>> BEANSTALK_GROWER = RegistryUtil.registerBlockEntityType("beanstalk_grower",
		new BlockEntityType<>(GrowingBeanstalkBlockEntity::new, Set.of(TFBlocks.BEANSTALK_GROWER.value())));

	public static final Holder<BlockEntityType<RedThreadBlockEntity>> RED_THREAD = RegistryUtil.registerBlockEntityType("red_thread",
		new BlockEntityType<>(RedThreadBlockEntity::new, Set.of(TFBlocks.RED_THREAD.value())));

	public static final Holder<BlockEntityType<CandelabraBlockEntity>> CANDELABRA = RegistryUtil.registerBlockEntityType("candelabra",
		new BlockEntityType<>(CandelabraBlockEntity::new, Set.of(TFBlocks.CANDELABRA.value())));

	public static final Holder<BlockEntityType<JarBlockEntity>> JAR = RegistryUtil.registerBlockEntityType("jar",
		new BlockEntityType<>(JarBlockEntity::new, Set.of(TFBlocks.FIREFLY_JAR.value(), TFBlocks.CICADA_JAR.value())));

	public static final Holder<BlockEntityType<MasonJarBlockEntity>> MASON_JAR = RegistryUtil.registerBlockEntityType("mason_jar",
		new BlockEntityType<>(MasonJarBlockEntity::new, Set.of(TFBlocks.MASON_JAR.value())));

	public static final Holder<BlockEntityType<SinisterSpawnerBlockEntity>> SINISTER_SPAWNER = RegistryUtil.registerBlockEntityType("sinister_spawner",
		new BlockEntityType<>(SinisterSpawnerBlockEntity::new, Set.of(TFBlocks.SINISTER_SPAWNER.value())));

	public static final Holder<BlockEntityType<DryingRackBlockEntity>> DRYING_RACK = RegistryUtil.registerBlockEntityType("drying_rack",
		new BlockEntityType<>(DryingRackBlockEntity::new, Set.of(
			TFBlocks.OAK_DRYING_RACK.value(),
			TFBlocks.SPRUCE_DRYING_RACK.value(),
			TFBlocks.BIRCH_DRYING_RACK.value(),
			TFBlocks.JUNGLE_DRYING_RACK.value(),
			TFBlocks.ACACIA_DRYING_RACK.value(),
			TFBlocks.DARK_OAK_DRYING_RACK.value(),
			TFBlocks.CRIMSON_DRYING_RACK.value(),
			TFBlocks.WARPED_DRYING_RACK.value(),
			TFBlocks.VANGROVE_DRYING_RACK.value(),
			TFBlocks.BAMBOO_DRYING_RACK.value(),
			TFBlocks.CHERRY_DRYING_RACK.value(),
			TFBlocks.PALE_OAK_DRYING_RACK.value(),
			TFBlocks.POPLAR_DRYING_RACK.value(),
			TFBlocks.TWILIGHT_OAK_DRYING_RACK.value(),
			TFBlocks.CANOPY_DRYING_RACK.value(),
			TFBlocks.MANGROVE_DRYING_RACK.value(),
			TFBlocks.DARK_DRYING_RACK.value(),
			TFBlocks.TIME_DRYING_RACK.value(),
			TFBlocks.TRANSFORMATION_DRYING_RACK.value(),
			TFBlocks.MINING_DRYING_RACK.value(),
			TFBlocks.SORTING_DRYING_RACK.value())));

	public static final Holder<BlockEntityType<OminousCandleBlockEntity>> OMINOUS_CANDLE = RegistryUtil.registerBlockEntityType("ominous_candle",
		new BlockEntityType<>(OminousCandleBlockEntity::new,
			Set.of(TFBlocks.OMINOUS_CANDLE.value(),
			TFBlocks.OMINOUS_WHITE_CANDLE.value(),
			TFBlocks.OMINOUS_ORANGE_CANDLE.value(),
			TFBlocks.OMINOUS_MAGENTA_CANDLE.value(),
			TFBlocks.OMINOUS_LIGHT_BLUE_CANDLE.value(),
			TFBlocks.OMINOUS_YELLOW_CANDLE.value(),
			TFBlocks.OMINOUS_LIME_CANDLE.value(),
			TFBlocks.OMINOUS_PINK_CANDLE.value(),
			TFBlocks.OMINOUS_GRAY_CANDLE.value(),
			TFBlocks.OMINOUS_LIGHT_GRAY_CANDLE.value(),
			TFBlocks.OMINOUS_CYAN_CANDLE.value(),
			TFBlocks.OMINOUS_PURPLE_CANDLE.value(),
			TFBlocks.OMINOUS_BLUE_CANDLE.value(),
			TFBlocks.OMINOUS_BROWN_CANDLE.value(),
			TFBlocks.OMINOUS_GREEN_CANDLE.value(),
			TFBlocks.OMINOUS_RED_CANDLE.value(),
			TFBlocks.OMINOUS_BLACK_CANDLE.value())));

	public static void register() {
		TFCommon.LOGGER.info("Registering block entity types...");
	}
}
