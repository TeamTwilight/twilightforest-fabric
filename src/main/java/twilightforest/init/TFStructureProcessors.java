package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.feature.templates.GraveyardFeature;
import twilightforest.world.components.processors.*;
import twilightforest.world.components.structures.courtyard.CourtyardTerraceTemplateProcessor;

/**
 * Class for registering IStructureProcessorTypes. These are just used for StructureProcessor.getType()
 */
public class TFStructureProcessors {

	public static final Holder<MapCodec<? extends StructureProcessor>> COBBLE_VARIANTS = RegistryUtil.registerStructureProcessor("cobble_variants", CobbleVariants.CODEC);
	public static final Holder<MapCodec<? extends StructureProcessor>> SMOOTH_STONE_VARIANTS = RegistryUtil.registerStructureProcessor("smooth_stone_variants", SmoothStoneVariants.CODEC);
	public static final Holder<MapCodec<? extends StructureProcessor>> STONE_BRICK_VARIANTS = RegistryUtil.registerStructureProcessor("stone_brick_variants", StoneBricksVariants.CODEC);
	public static final Holder<MapCodec<? extends StructureProcessor>> INFEST_BLOCKS = RegistryUtil.registerStructureProcessor("infest_blocks", InfestBlocksProcessor.CODEC);
	public static final Holder<MapCodec<? extends StructureProcessor>> NAGASTONE_VARIANTS = RegistryUtil.registerStructureProcessor("nagastone_variants", NagastoneVariants.CODEC);

	public static final Holder<MapCodec<? extends StructureProcessor>> STATE_TRANSFIGURING = RegistryUtil.registerStructureProcessor("state_transfiguring", StateTransfiguringProcessor.CODEC);

	public static final Holder<MapCodec<? extends StructureProcessor>> PLANK_SWIZZLE = RegistryUtil.registerStructureProcessor("wood_swizzle", WoodPaletteSwizzle.CODEC);
	public static final Holder<MapCodec<? extends StructureProcessor>> SMART_GRASS = RegistryUtil.registerStructureProcessor("smart_grass", SmartGrassProcessor.CODEC);
	public static final Holder<MapCodec<? extends StructureProcessor>> BOX_CUTTING_PROCESSOR = RegistryUtil.registerStructureProcessor("box_cutting", BoxCuttingProcessor.CODEC);
	public static final Holder<MapCodec<? extends StructureProcessor>> TARGETED_ROT = RegistryUtil.registerStructureProcessor("targeted_rot", TargetedRotProcessor.CODEC);

	public static final Holder<MapCodec<? extends StructureProcessor>> WEB = RegistryUtil.registerStructureProcessor("web", GraveyardFeature.WebTemplateProcessor.CODEC);
	public static final Holder<MapCodec<? extends StructureProcessor>> COURTYARD_TERRACE = RegistryUtil.registerStructureProcessor("courtyard_terrace", CourtyardTerraceTemplateProcessor.CODEC);

	public static final Holder<MapCodec<? extends StructureProcessor>> SOFT_REPLACE = RegistryUtil.registerStructureProcessor("soft_replace", SoftReplaceProcessor.CODEC);

	public static final Holder<MapCodec<? extends StructureProcessor>> SPAWNER_PROCESSOR = RegistryUtil.registerStructureProcessor("spawner_processor", SpawnerProcessor.CODEC);
	public static final Holder<MapCodec<? extends StructureProcessor>> UPDATE_MARKING_PROCESSOR = RegistryUtil.registerStructureProcessor("update_marking", UpdateMarkingProcessor.CODEC);

	public static final Holder<MapCodec<? extends StructureProcessor>> VERTICAL_DECAY = RegistryUtil.registerStructureProcessor("vertical_decay", VerticalDecayProcessor.CODEC);
	public static final Holder<MapCodec<? extends StructureProcessor>> PLANK_MULTISWIZZLE = RegistryUtil.registerStructureProcessor("wood_multiswizzle", WoodMultiPaletteSwizzle.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering structure processors...");
	}
}
