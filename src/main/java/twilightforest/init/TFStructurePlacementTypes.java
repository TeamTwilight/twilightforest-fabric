package twilightforest.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import twilightforest.TwilightForestMod;
import twilightforest.fabric.registry.LazyHolder;
import twilightforest.fabric.registry.LazyRegistrar;
import twilightforest.world.components.structures.placements.AvoidLandmarkGridPlacement;
import twilightforest.world.components.structures.placements.LandmarkGridPlacement;

import java.util.function.Supplier;

public class TFStructurePlacementTypes {
	public static final LazyRegistrar<StructurePlacementType<?>> STRUCTURE_PLACEMENT_TYPES = LazyRegistrar.create(Registries.STRUCTURE_PLACEMENT, TwilightForestMod.ID);

	public static final LazyHolder<StructurePlacementType<?>, StructurePlacementType<LandmarkGridPlacement>> GRID_LANDMARK_PLACEMENT_TYPE = registerPlacer("landmark_grid", () -> () -> LandmarkGridPlacement.CODEC);
	public static final LazyHolder<StructurePlacementType<?>, StructurePlacementType<AvoidLandmarkGridPlacement>> AVOID_GRID_LANDMARK_PLACEMENT_TYPE = registerPlacer("avoid_landmark_grid", () -> () -> AvoidLandmarkGridPlacement.CODEC);

	private static <P extends StructurePlacement> LazyHolder<StructurePlacementType<?>, StructurePlacementType<P>> registerPlacer(String name, Supplier<StructurePlacementType<P>> factory) {
		return STRUCTURE_PLACEMENT_TYPES.register(name, factory);
	}
}
