package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.structures.placements.AvoidLandmarkGridPlacement;
import twilightforest.world.components.structures.placements.LandmarkGridPlacement;

public class TFStructurePlacementTypes {

	public static final Holder<MapCodec<? extends StructurePlacement>> GRID_LANDMARK_PLACEMENT_TYPE = RegistryUtil.registerStructurePlacement("landmark_grid", LandmarkGridPlacement.CODEC);
	public static final Holder<MapCodec<? extends StructurePlacement>> AVOID_GRID_LANDMARK_PLACEMENT_TYPE = RegistryUtil.registerStructurePlacement("avoid_landmark_grid", AvoidLandmarkGridPlacement.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering structure placement types...");
	}
}
