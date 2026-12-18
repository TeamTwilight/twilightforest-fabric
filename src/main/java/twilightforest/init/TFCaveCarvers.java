package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.carver.HighlandCavesCarver;
import twilightforest.world.components.carver.TFCavesCarver;

public class TFCaveCarvers {

	public static final Holder<MapCodec<? extends WorldCarver>> TF_CAVES = RegistryUtil.registerCarverType("tf_caves", TFCavesCarver.MAP_CODEC);
	public static final Holder<MapCodec<? extends WorldCarver>> HIGHLAND_CAVES = RegistryUtil.registerCarverType("highland_caves", HighlandCavesCarver.MAP_CODEC);

	public static final ResourceKey<WorldCarver> TFCAVES_CONFIGURED = registerKey("tf_caves");
	public static final ResourceKey<WorldCarver> HIGHLANDCAVES_CONFIGURED = registerKey("highland_caves");

	private static ResourceKey<WorldCarver> registerKey(String name) {
		return ResourceKey.create(Registries.CARVER, TFCommon.prefix(name));
	}

	public static void register() {
		TFCommon.LOGGER.info("Registering carver types...");
	}
}
