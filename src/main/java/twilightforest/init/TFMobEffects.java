package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.potions.FrostedEffect;

public class TFMobEffects {

	public static final Holder<MobEffect> FROSTY = RegistryUtil.registerMobEffect("frosted", new FrostedEffect());

	public static void register() {
		TFCommon.LOGGER.info("Registering mob effects...");
	}
}
