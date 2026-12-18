package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.chunkgenerators.*;

@SuppressWarnings("unused")
public class TFDensityFunctions {

	public static final Holder<MapCodec<? extends DensityFunction>> BIOME_DRIVEN_TERRAIN = RegistryUtil.registerDensityFunctionType("biome_driven_terrain", TerrainDensityRouter.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> BIOME_DRIVEN_NOISE = RegistryUtil.registerDensityFunctionType("biome_driven_noise", NoiseDensityRouter.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> FOCUSED = RegistryUtil.registerDensityFunctionType("focused", FocusedDensityFunction.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> HOLLOW_HILL = RegistryUtil.registerDensityFunctionType("hollow_hill", HollowHillFunction.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> COORD_MIN = RegistryUtil.registerDensityFunctionType("coord_min", AbsoluteDifferenceFunction.Min.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> COORD_MAX = RegistryUtil.registerDensityFunctionType("coord_max", AbsoluteDifferenceFunction.Max.CODEC);
	public static final Holder<MapCodec<? extends DensityFunction>> OPEN_WATER_PROXIMITY = RegistryUtil.registerDensityFunctionType("open_water_proximity", OpenWaterProximityFunction.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering density function types...");
	}
}
