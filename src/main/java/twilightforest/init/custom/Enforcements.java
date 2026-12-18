package twilightforest.init.custom;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.init.TFDamageTypes;
import twilightforest.init.TFMobEffects;
import twilightforest.init.TFSounds;
import twilightforest.util.Enforcement;

public class Enforcements {

	public static final Holder<Enforcement> DARKNESS = RegistryUtil.registerEnforcement("darkness", new Enforcement((player, level, restriction) -> {
		if (player.tickCount % 60 == 0 && level.tickRateManager().runsNormally()) {
			player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 200, (int) restriction.multiplier(), false, true));
		}
	}));

	public static final Holder<Enforcement> HUNGER = RegistryUtil.registerEnforcement("hunger", new Enforcement((player, level, restriction) -> {
		if (player.tickCount % 60 == 0 && level.tickRateManager().runsNormally()) {
			MobEffectInstance currentHunger = player.getEffect(MobEffects.HUNGER);
			int hungerLevel = currentHunger != null ? currentHunger.getAmplifier() + (int) restriction.multiplier() : (int) restriction.multiplier();
			player.addEffect(new MobEffectInstance(MobEffects.HUNGER, 100, hungerLevel, false, true));
		}
	}));

	public static final Holder<Enforcement> FIRE = RegistryUtil.registerEnforcement("fire", new Enforcement((player, level, restriction) -> {
		if (player.tickCount % 60 == 0 && level.tickRateManager().runsNormally()) {
			player.igniteForSeconds((int) restriction.multiplier());
		}
	}));

	public static final Holder<Enforcement> FROST = RegistryUtil.registerEnforcement("frost", new Enforcement((player, level, restriction) -> {
		if (player.tickCount % 60 == 0 && level.tickRateManager().runsNormally()) {
			player.addEffect(new MobEffectInstance(TFMobEffects.FROSTY, 100, (int) restriction.multiplier(), false, true));
		}
	}));

	public static final Holder<Enforcement> ACID_RAIN = RegistryUtil.registerEnforcement("acid_rain", new Enforcement((player, level, restriction) -> {
		if (player.tickCount % 5 == 0 && level.tickRateManager().runsNormally()) {
			if (player.hurtServer(level, TFDamageTypes.getDamageSource(level, TFDamageTypes.ACID_RAIN), restriction.multiplier())) {
				level.playSound(null, player.getX(), player.getY(), player.getZ(), TFSounds.ACID_RAIN_BURNS.value(), SoundSource.PLAYERS, 1.0F, 1.0F);
			}
		}
	}));

	public static void register() {
		TFCommon.LOGGER.info("Registering enforcements...");
	}
}
