package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;

import java.util.function.Function;

public class TFParticleType {

	public static final Holder<SimpleParticleType> LARGE_FLAME = RegistryUtil.registerParticleType("large_flame", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> LEAF_RUNE = RegistryUtil.registerParticleType("leaf_rune", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> BOSS_TEAR = RegistryUtil.registerParticleType("boss_tear", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> GHAST_TRAP = RegistryUtil.registerParticleType("ghast_trap", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> PROTECTION = RegistryUtil.registerParticleType("protection", FabricParticleTypes.simple(true));
	public static final Holder<SimpleParticleType> SNOW = RegistryUtil.registerParticleType("snow", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> SNOW_WARNING = RegistryUtil.registerParticleType("snow_warning", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> EXTENDED_SNOW_WARNING = RegistryUtil.registerParticleType("extended_snow_warning", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> SNOW_GUARDIAN = RegistryUtil.registerParticleType("snow_guardian", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> ICE_BEAM = RegistryUtil.registerParticleType("ice_beam", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> ANNIHILATE = RegistryUtil.registerParticleType("annihilate", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> PERFECT_DODGE = RegistryUtil.registerParticleType("perfect_dodge", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> DOUBLE_JUMP = RegistryUtil.registerParticleType("double_jump", FabricParticleTypes.simple(true));
	public static final Holder<SimpleParticleType> HUGE_SMOKE = RegistryUtil.registerParticleType("huge_smoke", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> FIREFLY = RegistryUtil.registerParticleType("firefly", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> WANDERING_FIREFLY = RegistryUtil.registerParticleType("wandering_firefly", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> PARTICLE_SPAWNER_FIREFLY = RegistryUtil.registerParticleType("particle_spawner_firefly", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<ColorParticleOption>> FALLEN_LEAF = register("fallen_leaf", false, ColorParticleOption::codec, ColorParticleOption::streamCodec);
	public static final Holder<SimpleParticleType> DIM_FLAME = RegistryUtil.registerParticleType("dim_flame", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> OMINOUS_FLAME = RegistryUtil.registerParticleType("ominous_flame", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> SORTING_PARTICLE = RegistryUtil.registerParticleType("sorting_particle", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> TRANSFORMATION_PARTICLE = RegistryUtil.registerParticleType("transformation_particle", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> LOG_CORE_PARTICLE = RegistryUtil.registerParticleType("log_core_particle", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> CLOUD_PUFF = RegistryUtil.registerParticleType("cloud_puff", FabricParticleTypes.simple(false));
	public static final Holder<ParticleType<ColorParticleOption>> MAGIC_EFFECT = register("magic_effect", false, ColorParticleOption::codec, ColorParticleOption::streamCodec);
	public static final Holder<SimpleParticleType> ANGRY_LICH = RegistryUtil.registerParticleType("angry_lich", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> TWILIGHT_ORB = RegistryUtil.registerParticleType("twilight_orb", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> SHIELD_BREAK = RegistryUtil.registerParticleType("shield_break", FabricParticleTypes.simple(false));
	public static final Holder<SimpleParticleType> DRYING_RACK = RegistryUtil.registerParticleType("drying_rack", FabricParticleTypes.simple(false));

	private static <T extends ParticleOptions> Holder<ParticleType<T>> register(String name, boolean overrideLimiter, Function<ParticleType<T>, MapCodec<T>> codec, Function<ParticleType<T>, StreamCodec<? super RegistryFriendlyByteBuf, T>> streamCodec) {
		return RegistryUtil.registerParticleType(name, new ParticleType<T>(overrideLimiter) {
			@Override
			public MapCodec<T> codec() {
				return codec.apply(this);
			}

			@Override
			public StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec() {
				return streamCodec.apply(this);
			}
		});
	}

	public static void register() {
		TFCommon.LOGGER.info("Registering particle types...");
	}
}
