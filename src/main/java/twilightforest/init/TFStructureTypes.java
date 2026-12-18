package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.structure.StructureType;
import tamaized.beanification.Autowired;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.structures.type.*;

public class TFStructureTypes {

	@Autowired
	private static RegistryUtil registryUtil;

	public static final Holder<StructureType<?>> LANDMARK_WRAPPED = RegistryUtil.registerStructureType("landmark", () -> LandmarkWrappedStructure.CODEC);
	public static final Holder<StructureType<?>> PROGRESSION_WRAPPED = RegistryUtil.registerStructureType("progression", () -> ProgressionWrappedStructure.CODEC);
	public static final Holder<StructureType<?>> FALLEN_TRUNK = RegistryUtil.registerStructureType("fallen_trunk", () -> FallenTrunkStructure.CODEC);
	public static final Holder<StructureType<?>> HOLLOW_TREE = RegistryUtil.registerStructureType("hollow_tree", () -> HollowTreeStructure.CODEC);
	public static final Holder<StructureType<?>> CAMP = RegistryUtil.registerStructureType("camp", () -> CampStructure.CODEC);
	public static final Holder<StructureType<?>> HEDGE_MAZE = RegistryUtil.registerStructureType("hedge_maze", () -> HedgeMazeStructure.CODEC);
	public static final Holder<StructureType<?>> HOLLOW_HILL = RegistryUtil.registerStructureType("hollow_hill", () -> HollowHillStructure.CODEC);
	public static final Holder<StructureType<?>> QUEST_GROVE = RegistryUtil.registerStructureType("quest_grove", () -> QuestGroveStructure.CODEC);
	public static final Holder<StructureType<?>> MUSHROOM_TOWER = RegistryUtil.registerStructureType("mushroom_tower", () -> MushroomTowerStructure.CODEC);
	public static final Holder<StructureType<?>> NAGA_COURTYARD = RegistryUtil.registerStructureType("naga_courtyard", () -> NagaCourtyardStructure.CODEC);
	public static final Holder<StructureType<?>> LICH_TOWER = RegistryUtil.registerStructureType("lich_tower", () -> LichTowerStructure.CODEC);
	public static final Holder<StructureType<?>> LABYRINTH = RegistryUtil.registerStructureType("labyrinth", () -> LabyrinthStructure.CODEC);
	public static final Holder<StructureType<?>> HYDRA_LAIR = RegistryUtil.registerStructureType("hydra_lair", () -> HydraLairStructure.CODEC);
	public static final Holder<StructureType<?>> KNIGHT_STRONGHOLD = RegistryUtil.registerStructureType("knight_stronghold", () -> KnightStrongholdStructure.CODEC);
	public static final Holder<StructureType<?>> DARK_TOWER = RegistryUtil.registerStructureType("dark_tower", () -> DarkTowerStructure.CODEC);
	public static final Holder<StructureType<?>> YETI_CAVE = RegistryUtil.registerStructureType("yeti_cave", () -> YetiCaveStructure.CODEC);
	public static final Holder<StructureType<?>> AURORA_PALACE = RegistryUtil.registerStructureType("aurora_palace", () -> AuroraPalaceStructure.CODEC);
	public static final Holder<StructureType<?>> TROLL_CAVE = RegistryUtil.registerStructureType("troll_cave", () -> TrollCaveStructure.CODEC);
	public static final Holder<StructureType<?>> GIANT_HOUSE = RegistryUtil.registerStructureType("giant_house", () -> GiantHouseStructure.CODEC);
	public static final Holder<StructureType<?>> FINAL_CASTLE = RegistryUtil.registerStructureType("final_castle", () -> FinalCastleStructure.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering structure types...");
	}
}
