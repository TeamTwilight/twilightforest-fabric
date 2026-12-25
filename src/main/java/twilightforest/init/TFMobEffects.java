package twilightforest.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import twilightforest.TwilightForestMod;
import twilightforest.fabric.registry.LazyHolder;
import twilightforest.fabric.registry.LazyRegistrar;
import twilightforest.potions.FrostedEffect;

public class TFMobEffects {

	public static final LazyRegistrar<MobEffect> MOB_EFFECTS = LazyRegistrar.create(Registries.MOB_EFFECT, TwilightForestMod.ID);

	public static final LazyHolder<MobEffect, MobEffect> FROSTY = MOB_EFFECTS.register("frosted", FrostedEffect::new);
}
