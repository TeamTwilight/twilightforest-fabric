package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.item.effects.StackableEffectConsumeEffect;

public class TFConsumeEffects {

	public static final Holder<ConsumeEffect.Type<?>> STACKABLE_EFFECTS = RegistryUtil.registerConsumeEffectType("stackable_effects", new ConsumeEffect.Type<>(StackableEffectConsumeEffect.CODEC, StackableEffectConsumeEffect.STREAM_CODEC));

	public static void register() {
		TFCommon.LOGGER.info("Registering consume effect types...");
	}
}
