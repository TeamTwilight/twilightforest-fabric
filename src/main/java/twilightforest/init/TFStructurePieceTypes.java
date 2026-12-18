package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.structures.*;
import twilightforest.world.components.structures.courtyard.*;
import twilightforest.world.components.structures.darktower.*;
import twilightforest.world.components.structures.fallentrunk.FallenTrunkPiece;
import twilightforest.world.components.structures.finalcastle.*;
import twilightforest.world.components.structures.hollowtree.*;
import twilightforest.world.components.structures.icetower.*;
import twilightforest.world.components.structures.lichtower.*;
import twilightforest.world.components.structures.lichtowerrevamp.*;
import twilightforest.world.components.structures.minotaurmaze.*;
import twilightforest.world.components.structures.mushroomtower.*;
import twilightforest.world.components.structures.stronghold.*;
import twilightforest.world.components.structures.trollcave.*;

import java.util.Locale;

public class TFStructurePieceTypes {

	// Single-Piece Structures
	//IStructurePieceTypes that can be referred to
	public static final Holder<StructurePieceType> TFHill = registerPieceType("TFHill", HollowHillComponent::new);
	public static final Holder<StructurePieceType> TFHedge = registerPieceType("TFHedge", HedgeMazeComponent::new);
	public static final Holder<StructurePieceType> TFQuestGrove = registerPieceType("TFQuest1", QuestGrove::new);
	public static final Holder<StructurePieceType> TFHydra = registerPieceType("TFHydra", HydraLairComponent::new);
	public static final Holder<StructurePieceType> TFYeti = registerPieceType("TFYeti", YetiCaveComponent::new);
	public static final Holder<StructurePieceType> TFFallenTrunk = registerPieceType("TFFallenTrunk", FallenTrunkPiece::new);
	public static final Holder<StructurePieceType> TFUtilityPiece = registerPieceType("TFUtilityPiece", UtilityPiece::new);
	public static final Holder<StructurePieceType> TFJigsawTemplate = registerPieceType("TFJigsawTemplate", TwilightJigsawPiece::defaultDeserialize);

	// Hollow Tree
	public static final Holder<StructurePieceType> TFHTLB = registerPieceType("TFHTLB", HollowTreeLargeBranch::new);
	public static final Holder<StructurePieceType> TFHTMB = registerPieceType("TFHTMB", HollowTreeMedBranch::new);
	public static final Holder<StructurePieceType> TFHTSB = registerPieceType("TFHTSB", HollowTreeSmallBranch::new);
	public static final Holder<StructurePieceType> TFHTTr = registerPieceType("TFHTTr", HollowTreeTrunk::new);
	public static final Holder<StructurePieceType> TFHTRo = registerPieceType("TFHTRo", HollowTreeRoot::new);
	public static final Holder<StructurePieceType> TFHTLD = registerPieceType("TFHTLD", HollowTreeLeafDungeon::new);

	// Mushroom Castle
	//public static final Holder<StructurePieceType> TFMT = registerPieceType("TFMT", StructureStartMushroomTower::new);
	public static final Holder<StructurePieceType> TFMTMai = registerPieceType("TFMTMai", MushroomTowerMainComponent::new);
	public static final Holder<StructurePieceType> TFMTWin = registerPieceType("TFMTWin", MushroomTowerWingComponent::new);
	public static final Holder<StructurePieceType> TFMTBri = registerPieceType("TFMTBri", MushroomTowerBridgeComponent::new);
	public static final Holder<StructurePieceType> TFMTMB = registerPieceType("TFMTMB", MushroomTowerMainBridgeComponent::new);
	public static final Holder<StructurePieceType> TFMTRoofMush = registerPieceType("TFMTRoofMush", TowerRoofMushroomComponent::new);

	// Naga Courtyard
	//public static final Holder<StructurePieceType> TFNC = registerPieceType("TFNC", StructureStartCourtyard::new);
	public static final Holder<StructurePieceType> TFNCMn = registerPieceType("TFNCMn", CourtyardMain::new);
	public static final Holder<StructurePieceType> TFNCCp = registerPieceType("TFNCCp", NagaCourtyardHedgeCapComponent::new);
	public static final Holder<StructurePieceType> TFNCCpP = registerPieceType("TFNCCpP", NagaCourtyardHedgeCapPillarComponent::new);
	public static final Holder<StructurePieceType> TFNCCr = registerPieceType("TFNCCr", NagaCourtyardHedgeCornerComponent::new);
	public static final Holder<StructurePieceType> TFNCLn = registerPieceType("TFNCLn", NagaCourtyardHedgeLineComponent::new);
	public static final Holder<StructurePieceType> TFNCT = registerPieceType("TFNCT", NagaCourtyardHedgeTJunctionComponent::new);
	public static final Holder<StructurePieceType> TFNCIs = registerPieceType("TFNCIs", NagaCourtyardHedgeIntersectionComponent::new);
	public static final Holder<StructurePieceType> TFNCPd = registerPieceType("TFNCPd", NagaCourtyardHedgePadderComponent::new);
	public static final Holder<StructurePieceType> TFNCTe = registerPieceType("TFNCTe", CourtyardTerrace::new);
	public static final Holder<StructurePieceType> TFNCHe = registerPieceType("TFNCHe", CourtyardTerraceHedge::new);
	public static final Holder<StructurePieceType> TFNCPa = registerPieceType("TFNCPa", CourtyardPathPiece::new);
	public static final Holder<StructurePieceType> TFNCWl = registerPieceType("TFNCWl", CourtyardWall::new);
	public static final Holder<StructurePieceType> TFNCWP = registerPieceType("TFNCWP", CourtyardWallPadder::new);
	public static final Holder<StructurePieceType> TFNCWC = registerPieceType("TFNCWC", CourtyardWallCornerOuter::new);
	public static final Holder<StructurePieceType> TFNCWA = registerPieceType("TFNCWA", CourtyardWallCornerInner::new);

	// Old Lich Tower
	//public static final IStructurePieceType TFLT = TFFeature.registerPiece("TFLT", StructureStartLichTower::new);
	public static final Holder<StructurePieceType> TFLTBea = registerPieceType("TFLTBea", TowerBeardComponent::new);
	public static final Holder<StructurePieceType> TFLTBA = registerPieceType("TFLTBA", TowerBeardAttachedComponent::new);
	public static final Holder<StructurePieceType> TFLTBri = registerPieceType("TFLTBri", TowerBridgeComponent::new);
	public static final Holder<StructurePieceType> TFLTMai = registerPieceType("TFLTMai", TowerMainComponent::new);
	public static final Holder<StructurePieceType> TFLTOut = registerPieceType("TFLTOut", TowerOutbuildingComponent::new);
	public static final Holder<StructurePieceType> TFLTRoo = registerPieceType("TFLTRoo", TowerRoofComponent::new);
	public static final Holder<StructurePieceType> TFLTRAS = registerPieceType("TFLTRAS", TowerRoofAttachedSlabComponent::new);
	public static final Holder<StructurePieceType> TFLTRF = registerPieceType("TFLTRF", TowerRoofFenceComponent::new);
	public static final Holder<StructurePieceType> TFLTRGF = registerPieceType("TFLTRGF", TowerRoofGableForwardsComponent::new);
	public static final Holder<StructurePieceType> TFLTRP = registerPieceType("TFLTRP", TowerRoofPointyComponent::new);
	public static final Holder<StructurePieceType> TFLTRPO = registerPieceType("TFLTRPO", TowerRoofPointyOverhangComponent::new);
	public static final Holder<StructurePieceType> TFLTRS = registerPieceType("TFLTRS", TowerRoofSlabComponent::new);
	public static final Holder<StructurePieceType> TFLTRSF = registerPieceType("TFLTRSF", TowerRoofSlabForwardsComponent::new);
	public static final Holder<StructurePieceType> TFLTRSt = registerPieceType("TFLTRSt", TowerRoofStairsComponent::new);
	public static final Holder<StructurePieceType> TFLTRStO = registerPieceType("TFLTRStO", TowerRoofStairsOverhangComponent::new);
	public static final Holder<StructurePieceType> TFLTWin = registerPieceType("TFLTWin", TowerWingComponent::new);

	// Lich Tower
	public static final Holder<StructurePieceType> LICH_TOWER_FOYER = registerPieceType("TFLT" + "TFoy", LichTowerFoyer::new);
	public static final Holder<StructurePieceType> LICH_TOWER_BASE = registerPieceType("TFLT" + "CTBase", LichTowerBase::new);
	public static final Holder<StructurePieceType> LICH_TOWER_BASE_TRIM = registerPieceType("TFLT" + "CTTrim", LichTowerBaseTrim::new);
	public static final Holder<StructurePieceType> LICH_TOWER_SEGMENT = registerPieceType("TFLT" + "CTSeg", LichTowerSegment::new);
	public static final Holder<StructurePieceType> LICH_SPAWNER_BRIDGE = registerPieceType("TFLT" + "MobBridge", LichTowerSpawnerBridge::new);
	public static final Holder<StructurePieceType> LICH_WING_BRIDGE = registerPieceType("TFLT" + "Bridge", LichTowerWingBridge::new);
	public static final Holder<StructurePieceType> LICH_WING_ROOF = registerPieceType("TFLT" + "TRoof", LichTowerWingRoof::new);
	public static final Holder<StructurePieceType> LICH_WING_BEARD = registerPieceType("TFLT" + "TBeard", LichTowerWingBeard::new);
	public static final Holder<StructurePieceType> LICH_WING_ROOM = registerPieceType("TFLT" + "TRoom", LichTowerWingRoom::new);
	public static final Holder<StructurePieceType> LICH_TOWER_DECOR = registerPieceType("TFLT" + "TDecor", LichTowerRoomDecor::new);
	public static final Holder<StructurePieceType> LICH_MAGIC_GALLERY = registerPieceType("TFLT" + "TGallery", LichTowerMagicGallery::new);
	public static final Holder<StructurePieceType> LICH_FOYER_DECORATION = registerPieceType("TFLT" + "TFoyD", LichTowerFoyerDecor::new);
	public static final Holder<StructurePieceType> LICH_BOSS_ROOM = registerPieceType("TFLT" + "TBoss", LichBossRoom::new);
	public static final Holder<StructurePieceType> LICH_BOSS_ROOF = registerPieceType("TFLT" + "TBossRoof", LichBossRoof::new);
	public static final Holder<StructurePieceType> LICH_PERIMETER_FENCE = registerPieceType("TFLT" + "Fence", LichPerimeterFence::new);
	public static final Holder<StructurePieceType> LICH_YARD_PATH = registerPieceType("TFLT" + "Path", LichYardBox::new);
	public static final Holder<StructurePieceType> LICH_YARD_GRAVE = registerPieceType("TFLT" + "Grave", LichYardGrave::new);
	public static final Holder<StructurePieceType> LICH_YARD_LIGHTS = registerPieceType("TFLT" + "Light", LichYardLights::new);

	// Labyrinth
	//public static final Holder<StructurePieceType> TFLr = registerPieceType("TFLr", StructureStartLabyrinth::new);
	public static final Holder<StructurePieceType> TFMMC = registerPieceType("TFMMC", MazeCorridorComponent::new);
	public static final Holder<StructurePieceType> TFMMCIF = registerPieceType("TFMMCIF", MazeCorridorIronFenceComponent::new);
	public static final Holder<StructurePieceType> TFMMCR = registerPieceType("TFMMCR", MazeCorridorRootsComponent::new);
	public static final Holder<StructurePieceType> TFMMCS = registerPieceType("TFMMCS", MazeCorridorShroomsComponent::new);
	public static final Holder<StructurePieceType> TFMMDE = registerPieceType("TFMMDE", MazeDeadEndComponent::new);
	public static final Holder<StructurePieceType> TFMMDEC = registerPieceType("TFMMDEC", MazeDeadEndChestComponent::new);
	public static final Holder<StructurePieceType> TFMMDEF = registerPieceType("TFMMDEF", MazeDeadEndFountainComponent::new);
	public static final Holder<StructurePieceType> TFMMDEFL = registerPieceType("TFMMDEFL", MazeDeadEndFountainLavaComponent::new);
	public static final Holder<StructurePieceType> TFMMDEP = registerPieceType("TFMMDEP", MazeDeadEndPaintingComponent::new);
	public static final Holder<StructurePieceType> TFMMDER = registerPieceType("TFMMDER", MazeDeadEndRootsComponent::new);
	public static final Holder<StructurePieceType> TFMMDES = registerPieceType("TFMMDES", MazeDeadEndShroomsComponent::new);
	public static final Holder<StructurePieceType> TFMMDET = registerPieceType("TFMMDET", MazeDeadEndTorchesComponent::new);
	public static final Holder<StructurePieceType> TFMMDETrC = registerPieceType("TFMMDETrC", MazeDeadEndTrappedChestComponent::new);
	public static final Holder<StructurePieceType> TFMMDETC = registerPieceType("TFMMDETC", MazeDeadEndTripwireChestComponent::new);
	public static final Holder<StructurePieceType> TFMMES = registerPieceType("TFMMES", MazeEntranceShaftComponent::new);
	public static final Holder<StructurePieceType> TFMMMound = registerPieceType("TFMMMound", MazeMoundComponent::new);
	public static final Holder<StructurePieceType> TFMMMR = registerPieceType("TFMMMR", MazeMushRoomComponent::new);
	public static final Holder<StructurePieceType> TFMMR = registerPieceType("TFMMR", MazeRoomComponent::new);
	public static final Holder<StructurePieceType> TFMMRB = registerPieceType("TFMMRB", MazeRoomBossComponent::new);
	public static final Holder<StructurePieceType> TFMMRC = registerPieceType("TFMMRC", MazeRoomCollapseComponent::new);
	public static final Holder<StructurePieceType> TFMMRE = registerPieceType("TFMMRE", MazeRoomExitComponent::new);
	public static final Holder<StructurePieceType> TFMMRF = registerPieceType("TFMMRF", MazeRoomFountainComponent::new);
	public static final Holder<StructurePieceType> TFMMRSC = registerPieceType("TFMMRSC", MazeRoomSpawnerChestsComponent::new);
	public static final Holder<StructurePieceType> TFMMRV = registerPieceType("TFMMRV", MazeRoomVaultComponent::new);
	public static final Holder<StructurePieceType> TFMMRuins = registerPieceType("TFMMRuins", MazeRuinsComponent::new);
	public static final Holder<StructurePieceType> TFMMUE = registerPieceType("TFMMUE", MazeUpperEntranceComponent::new);
	public static final Holder<StructurePieceType> TFMMaze = registerPieceType("TFMMaze", MinotaurMazeComponent::new);

	// Knight Stronghold
	//public static final Holder<StructurePieceType> TFKSt = registerPieceType("TFKSt", StructureStartKnightStronghold::new);
	public static final Holder<StructurePieceType> TFSSH = registerPieceType("TFSSH", StrongholdSmallHallwayComponent::new);
	public static final Holder<StructurePieceType> TFSLT = registerPieceType("TFSLT", StrongholdLeftTurnComponent::new);
	public static final Holder<StructurePieceType> TFSCr = registerPieceType("TFSCr", StrongholdCrossingComponent::new);
	public static final Holder<StructurePieceType> TFSRT = registerPieceType("TFSRT", StrongholdRightTurnComponent::new);
	public static final Holder<StructurePieceType> TFSDE = registerPieceType("TFSDE", StrongholdDeadEndComponent::new);
	public static final Holder<StructurePieceType> TFSBalR = registerPieceType("TFSBalR", StrongholdBalconyRoomComponent::new);
	public static final Holder<StructurePieceType> TFSTR = registerPieceType("TFSTR", StrongholdTrainingRoomComponent::new);
	public static final Holder<StructurePieceType> TFSSS = registerPieceType("TFSSS", StrongholdSmallStairsComponent::new);
	public static final Holder<StructurePieceType> TFSTC = registerPieceType("TFSTC", StrongholdTreasureCorridorComponent::new);
	public static final Holder<StructurePieceType> TFSAt = registerPieceType("TFSAt", StrongholdAtriumComponent::new);
	public static final Holder<StructurePieceType> TFSFo = registerPieceType("TFSFo", StrongholdFoundryComponent::new);
	public static final Holder<StructurePieceType> TFTreaR = registerPieceType("TFTreaR", StrongholdTreasureRoomComponent::new);
	public static final Holder<StructurePieceType> TFSBR = registerPieceType("TFSBR", StrongholdBossRoomComponent::new);
	public static final Holder<StructurePieceType> TFSAC = registerPieceType("TFSAC", StrongholdAccessChamberComponent::new);
	public static final Holder<StructurePieceType> TFSEnter = registerPieceType("TFSEnter", StrongholdEntranceComponent::new);
	public static final Holder<StructurePieceType> TFSUA = registerPieceType("TFSUA", StrongholdUpperAscenderComponent::new);
	public static final Holder<StructurePieceType> TFSULT = registerPieceType("TFSULT", StrongholdUpperLeftTurnComponent::new);
	public static final Holder<StructurePieceType> TFSURT = registerPieceType("TFSURT", StrongholdUpperRightTurnComponent::new);
	public static final Holder<StructurePieceType> TFSUCo = registerPieceType("TFSUCo", StrongholdUpperCorridorComponent::new);
	public static final Holder<StructurePieceType> TFSUTI = registerPieceType("TFSUTI", StrongholdUpperTIntersectionComponent::new);
	public static final Holder<StructurePieceType> TFSShield = registerPieceType("TFSShield", StrongholdShieldStructure::new);

	// Dark Tower
	//public static final Holder<StructurePieceType> TFDT = registerPieceType("TFDT", StructureStartDarkTower::new);
	public static final Holder<StructurePieceType> TFDTBal = registerPieceType("TFDTBal", DarkTowerBalconyComponent::new);
	public static final Holder<StructurePieceType> TFDTBea = registerPieceType("TFDTBea", DarkTowerBeardComponent::new);
	public static final Holder<StructurePieceType> TFDTBB = registerPieceType("TFDTBB", DarkTowerBossBridgeComponent::new);
	public static final Holder<StructurePieceType> TFDTBT = registerPieceType("TFDTBT", DarkTowerBossTrapComponent::new);
	public static final Holder<StructurePieceType> TFDTBri = registerPieceType("TFDTBri", DarkTowerBridgeComponent::new);
	public static final Holder<StructurePieceType> TFDTEnt = registerPieceType("TFDTEnt", DarkTowerEntranceComponent::new);
	public static final Holder<StructurePieceType> TFDTEB = registerPieceType("TFDTEB", DarkTowerEntranceBridgeComponent::new);
	public static final Holder<StructurePieceType> TFDTMai = registerPieceType("TFDTMai", DarkTowerMainComponent::new);
	public static final Holder<StructurePieceType> TFDTMB = registerPieceType("TFDTMB", DarkTowerMainBridgeComponent::new);
	public static final Holder<StructurePieceType> TFDTRooS = registerPieceType("TFDTRooS", DarkTowerRoofComponent::new);
	public static final Holder<StructurePieceType> TFDTRA = registerPieceType("TFDTRA", DarkTowerRoofAntennaComponent::new);
	public static final Holder<StructurePieceType> TFDTRC = registerPieceType("TFDTRC", DarkTowerRoofCactusComponent::new);
	public static final Holder<StructurePieceType> TFDTRFP = registerPieceType("TFDTRFP", DarkTowerRoofFourPostComponent::new);
	public static final Holder<StructurePieceType> TFDTRR = registerPieceType("TFDTRR", DarkTowerRoofRingsComponent::new);
	public static final Holder<StructurePieceType> TFDTWin = registerPieceType("TFDTWin", DarkTowerWingComponent::new);

	// Aurora Palace
	//public static final Holder<StructurePieceType> TFAP = registerPieceType("TFAP", StructureStartAuroraPalace::new);
	public static final Holder<StructurePieceType> TFITMai = registerPieceType("TFITMai", IceTowerMainComponent::new);
	public static final Holder<StructurePieceType> TFITWin = registerPieceType("TFITWin", IceTowerWingComponent::new);
	public static final Holder<StructurePieceType> TFITRoof = registerPieceType("TFITRoof", IceTowerRoofComponent::new);
	public static final Holder<StructurePieceType> TFITBea = registerPieceType("TFITBea", IceTowerBeardComponent::new);
	public static final Holder<StructurePieceType> TFITBoss = registerPieceType("TFITBoss", IceTowerBossWingComponent::new);
	public static final Holder<StructurePieceType> TFITEnt = registerPieceType("TFITEnt", IceTowerEntranceComponent::new);
	public static final Holder<StructurePieceType> TFITBri = registerPieceType("TFITBri", IceTowerBridgeComponent::new);
	public static final Holder<StructurePieceType> TFITSt = registerPieceType("TFITSt", IceTowerStairsComponent::new);

	// Troll Cave
	//public static final Holder<StructurePieceType> TFTC = registerPieceType("TFTC", StructureStartTrollCave::new);
	public static final Holder<StructurePieceType> TFTCMai = registerPieceType("TFTCMai", TrollCaveMainComponent::new);
	public static final Holder<StructurePieceType> TFTCCon = registerPieceType("TFTCCon", TrollCaveConnectComponent::new);
	public static final Holder<StructurePieceType> TFTCGard = registerPieceType("TFTCGard", TrollCaveGardenComponent::new);
	public static final Holder<StructurePieceType> TFTCloud = registerPieceType("TFTCloud", TrollCloudComponent::new);
	public static final Holder<StructurePieceType> TFClCa = registerPieceType("TFClCa", CloudCastleComponent::new);
	public static final Holder<StructurePieceType> TFClTr = registerPieceType("TFClTr", CloudTreeComponent::new);
	public static final Holder<StructurePieceType> TFTCVa = registerPieceType("TFTCVa", TrollVaultComponent::new);
	public static final Holder<StructurePieceType> TFCloud = registerPieceType("TFCloud", CloudComponent::new);

	// Final Castle
	//public static final Holder<StructurePieceType> TFFC = registerPieceType("TFFC", StructureStartFinalCastle::new);
	public static final Holder<StructurePieceType> TFFCMain = registerPieceType("TFFCMain", FinalCastleMainComponent::new);
	public static final Holder<StructurePieceType> TFFCStTo = registerPieceType("TFFCStTo", FinalCastleStairTowerComponent::new);
	public static final Holder<StructurePieceType> TFFCLaTo = registerPieceType("TFFCLaTo", FinalCastleLargeTowerComponent::new);
	public static final Holder<StructurePieceType> TFFCMur = registerPieceType("TFFCMur", FinalCastleMuralComponent::new);
	public static final Holder<StructurePieceType> TFFCToF48 = registerPieceType("TFFCToF48", FinalCastleFoundation48Component::new);
	public static final Holder<StructurePieceType> TFFCRo48Cr = registerPieceType("TFFCRo48Cr", FinalCastleRoof48CrenellatedComponent::new);
	public static final Holder<StructurePieceType> TFFCBoGaz = registerPieceType("TFFCBoGaz", FinalCastleBossGazeboComponent::new);
	public static final Holder<StructurePieceType> TFFCSiTo = registerPieceType("TFFCSiTo", FinalCastleMazeTower13Component::new);
	public static final Holder<StructurePieceType> TFFCDunSt = registerPieceType("TFFCDunSt", FinalCastleDungeonStepsComponent::new);
	public static final Holder<StructurePieceType> TFFCDunEn = registerPieceType("TFFCDunEn", FinalCastleDungeonEntranceComponent::new);
	public static final Holder<StructurePieceType> TFFCDunR31 = registerPieceType("TFFCDunR31", FinalCastleDungeonRoom31Component::new);
	public static final Holder<StructurePieceType> TFFCDunEx = registerPieceType("TFFCDunEx", FinalCastleDungeonExitComponent::new);
	public static final Holder<StructurePieceType> TFFCDunBoR = registerPieceType("TFFCDunBoR", FinalCastleDungeonForgeRoomComponent::new);
	public static final Holder<StructurePieceType> TFFCRo9Cr = registerPieceType("TFFCRo9Cr", FinalCastleRoof9CrenellatedComponent::new);
	public static final Holder<StructurePieceType> TFFCRo13Cr = registerPieceType("TFFCRo13Cr", FinalCastleRoof13CrenellatedComponent::new);
	public static final Holder<StructurePieceType> TFFCRo13Con = registerPieceType("TFFCRo13Con", FinalCastleRoof13ConicalComponent::new);
	public static final Holder<StructurePieceType> TFFCRo13Pk = registerPieceType("TFFCRo13Pk", FinalCastleRoof13PeakedComponent::new);
	public static final Holder<StructurePieceType> TFFCEnTo = registerPieceType("TFFCEnTo", FinalCastleEntranceTowerComponent::new);
	public static final Holder<StructurePieceType> TFFCEnSiTo = registerPieceType("TFFCEnSiTo", FinalCastleEntranceSideTowerComponent::new);
	public static final Holder<StructurePieceType> TFFCEnBoTo = registerPieceType("TFFCEnBoTo", FinalCastleEntranceBottomTowerComponent::new);
	public static final Holder<StructurePieceType> TFFCEnSt = registerPieceType("TFFCEnSt", FinalCastleEntranceStairsComponent::new);
	public static final Holder<StructurePieceType> TFFCBelTo = registerPieceType("TFFCBelTo", FinalCastleBellTower21Component::new);
	public static final Holder<StructurePieceType> TFFCBri = registerPieceType("TFFCBri", FinalCastleBridgeComponent::new);
	public static final Holder<StructurePieceType> TFFCToF13 = registerPieceType("TFFCToF13", FinalCastleFoundation13Component::new);
	public static final Holder<StructurePieceType> TFFCBeF21 = registerPieceType("TFFCBeF21", FinalCastleBellFoundation21Component::new);
	public static final Holder<StructurePieceType> TFFCFTh21 = registerPieceType("TFFCFTh21", FinalCastleFoundation13ComponentThorns::new);
	public static final Holder<StructurePieceType> TFFCDamT = registerPieceType("TFFCDamT", FinalCastleDamagedTowerComponent::new);
	public static final Holder<StructurePieceType> TFFCWrT = registerPieceType("TFFCWrT", FinalCastleWreckedTowerComponent::new);

	private static Holder<StructurePieceType> registerPieceType(String name, StructurePieceType structurePieceType) {
		return RegistryUtil.registerStructurePiece(name.toLowerCase(Locale.ROOT), structurePieceType);
	}

	public static void register() {
		TFCommon.LOGGER.info("Registering structure piece types...");
	}
}
