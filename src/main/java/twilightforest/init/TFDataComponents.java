package twilightforest.init;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Unit;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.MoonPhase;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.dimension.DimensionType;
import org.jspecify.annotations.Nullable;
import twilightforest.TFCommon;
import twilightforest.components.item.*;
import twilightforest.entity.MagicPaintingVariant;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.init.custom.MagicPaintingVariants;

import java.util.Optional;
import java.util.UUID;

public class TFDataComponents {

	public static final Holder<DataComponentType<Unit>> EMPERORS_CLOTH = RegistryUtil.registerDataComponentType("emperors_cloth", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).build());
	public static final Holder<DataComponentType<PotionFlaskComponent>> POTION_FLASK_CONTENTS = RegistryUtil.registerDataComponentType("flask_contents", DataComponentType.<PotionFlaskComponent>builder().persistent(PotionFlaskComponent.CODEC).networkSynchronized(PotionFlaskComponent.STREAM_CODEC).build());
	public static final Holder<DataComponentType<Unit>> INFINITE_GLASS_SWORD = RegistryUtil.registerDataComponentType("infinite_glass_sword", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).build());
	public static final Holder<DataComponentType<UUID>> THROWN_PROJECTILE = RegistryUtil.registerDataComponentType("thrown_projectile", DataComponentType.<UUID>builder().persistent(UUIDUtil.CODEC).networkSynchronized(UUIDUtil.STREAM_CODEC).build());
	public static final Holder<DataComponentType<String>> EXPERIMENT_115_VARIANTS = RegistryUtil.registerDataComponentType("e115_variant", DataComponentType.<String>builder().persistent(Codec.STRING).networkSynchronized(ByteBufCodecs.STRING_UTF8).build());
	public static final Holder<DataComponentType<SkullCandles>> SKULL_CANDLES = RegistryUtil.registerDataComponentType("skull_candles", DataComponentType.<SkullCandles>builder().persistent(SkullCandles.CODEC).networkSynchronized(SkullCandles.STREAM_CODEC).build());
	public static final Holder<DataComponentType<CandelabraData>> CANDELABRA_DATA = RegistryUtil.registerDataComponentType("candelabra_data", DataComponentType.<CandelabraData>builder().persistent(CandelabraData.CODEC).build());
	public static final Holder<DataComponentType<Holder<MagicPaintingVariant>>> MAGIC_PAINTING_VARIANT = RegistryUtil.registerDataComponentType("magic_painting_variant", DataComponentType.<Holder<MagicPaintingVariant>>builder().persistent(MagicPaintingVariants.CODEC).networkSynchronized(MagicPaintingVariants.STREAM_CODEC).build());
	public static final Holder<DataComponentType<Unit>> TRANSLATABLE_BOOK = RegistryUtil.registerDataComponentType("translatable_book", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).build());
	public static final Holder<DataComponentType<JarLid>> JAR_LID = register("jar_lid", JarLid.CODEC);
	public static final Holder<DataComponentType<Integer>> CASKET_DAMAGE = RegistryUtil.registerDataComponentType("casket_damage", DataComponentType.<Integer>builder().persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT).build());

	public static final Holder<DataComponentType<OreScannerComponent>> ORE_SCANNING = register("ore_scanner", OreScannerComponent.CODEC);
	public static final Holder<DataComponentType<OreScannerData>> ORE_DATA = register("ore_data", OreScannerData.CODEC, OreScannerData.STREAM_CODEC);
	public static final Holder<DataComponentType<Integer>> ORE_LOADING = RegistryUtil.registerDataComponentType("ore_loading", DataComponentType.<Integer>builder().persistent(ExtraCodecs.NON_NEGATIVE_INT.orElse(0)).networkSynchronized(ByteBufCodecs.VAR_INT).cacheEncoding().build());
	public static final Holder<DataComponentType<Integer>> ORE_RANGE = RegistryUtil.registerDataComponentType("ore_range", DataComponentType.<Integer>builder().persistent(ExtraCodecs.NON_NEGATIVE_INT.orElse(1)).networkSynchronized(ByteBufCodecs.VAR_INT).cacheEncoding().build());
	public static final Holder<DataComponentType<Block>> ORE_FILTER = RegistryUtil.registerDataComponentType("ore_filter", DataComponentType.<Block>builder().persistent(BuiltInRegistries.BLOCK.byNameCodec().orElse(Blocks.AIR)).networkSynchronized(ByteBufCodecs.registry(Registries.BLOCK)).cacheEncoding().build());

	public static final Holder<DataComponentType<Unit>> IS_TRAVELLERS_GEAR = RegistryUtil.registerDataComponentType("travellers_armor", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<ItemAttributeModifiers>> STORED_BROKEN_ATTRIBUTES = RegistryUtil.registerDataComponentType("stored_broken_attributes", DataComponentType.<ItemAttributeModifiers>builder().persistent(ItemAttributeModifiers.CODEC).networkSynchronized(ItemAttributeModifiers.STREAM_CODEC).cacheEncoding().build());

	public static final Holder<DataComponentType<Unit>> TRAVELLERS_HAS_CHESTPLATE = RegistryUtil.registerDataComponentType("has_travellers_chestplate", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> TRAVELLERS_HAS_GLOVES = RegistryUtil.registerDataComponentType("has_travellers_gloves", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> TRAVELLERS_HAS_BELT = RegistryUtil.registerDataComponentType("has_travellers_belt", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> TRAVELLERS_HAS_WINGS = RegistryUtil.registerDataComponentType("has_travellers_wings", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> TRAVELLERS_HAS_BOOTS = RegistryUtil.registerDataComponentType("has_travellers_boots", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());

	public static final Holder<DataComponentType<Float>> AUTO_REPAIR_PROBABILITY = RegistryUtil.registerDataComponentType("auto_repair_probability", DataComponentType.<Float>builder().persistent(ExtraCodecs.POSITIVE_FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Float>> ZOOM_ABILITY_MODIFIER = RegistryUtil.registerDataComponentType("zoom_ability_modifier", DataComponentType.<Float>builder().persistent(ExtraCodecs.POSITIVE_FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> IS_USING_GOGGLES_ZOOM = RegistryUtil.registerDataComponentType("is_using_goggles_zoom", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> RED_THREAD_VISION =RegistryUtil.registerDataComponentType("red_thread_vision", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> STEALTH_CROUCHING = RegistryUtil.registerDataComponentType("stealth_crouching", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> ARROW_MAGNETISM = RegistryUtil.registerDataComponentType("arrow_magnetism", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Float>> EFFICIENT_EATER = RegistryUtil.registerDataComponentType("efficient_eater", DataComponentType.<Float>builder().persistent(Codec.FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Float>> PERFECT_DODGE_PROBABILITY = RegistryUtil.registerDataComponentType("perfect_dodge_probability", DataComponentType.<Float>builder().persistent(ExtraCodecs.POSITIVE_FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Integer>> HASTE_AMPLIFIER = RegistryUtil.registerDataComponentType("haste_amplifier", DataComponentType.<Integer>builder().persistent(ExtraCodecs.UNSIGNED_BYTE).networkSynchronized(ByteBufCodecs.INT).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> SWAP_HOTBAR_ABILITY = RegistryUtil.registerDataComponentType("swap_hotbar_ability", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> SWAP_HOTBAR_MODIFIER = RegistryUtil.registerDataComponentType("swap_hotbar_modifier", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Integer>> HIGH_JUMP_AMPLIFIER = RegistryUtil.registerDataComponentType("high_jump_amplifier", DataComponentType.<Integer>builder().persistent(ExtraCodecs.UNSIGNED_BYTE).networkSynchronized(ByteBufCodecs.INT).cacheEncoding().build());
	public static final Holder<DataComponentType<Float>> GRADUALLY_GLIDING_MULTIPLIER = RegistryUtil.registerDataComponentType("gradually_gliding_multiplier", DataComponentType.<Float>builder().persistent(ExtraCodecs.POSITIVE_FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> AGILE_RANGER_MODIFIER = RegistryUtil.registerDataComponentType("agile_ranger_modifier", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> DOUBLE_JUMP = RegistryUtil.registerDataComponentType("double_jump", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Long>> SIDESTEP_COOLDOWN = RegistryUtil.registerDataComponentType("sidestep_cooldown", DataComponentType.<Long>builder().persistent(Codec.LONG).networkSynchronized(ByteBufCodecs.VAR_LONG).cacheEncoding().build());
	public static final Holder<DataComponentType<Double>> STRAIGHT_AHEAD_MULTIPLIER = RegistryUtil.registerDataComponentType("straight_ahead_multiplier", DataComponentType.<Double>builder().persistent(Codec.DOUBLE).networkSynchronized(ByteBufCodecs.DOUBLE).cacheEncoding().build());
	public static final Holder<DataComponentType<Float>> SLIMY_SOLES_COEFFICIENT = RegistryUtil.registerDataComponentType("slimy_soles_coefficient", DataComponentType.<Float>builder().persistent(ExtraCodecs.POSITIVE_FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> WATER_WALK = RegistryUtil.registerDataComponentType("water_walk", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> ALL_NIGHT_GOGGLES = RegistryUtil.registerDataComponentType("all_night_goggles", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<ItemDisplayContents>> ITEM_DISPLAY = RegistryUtil.registerDataComponentType("item_display", DataComponentType.<ItemDisplayContents>builder().persistent(ItemDisplayContents.CODEC).networkSynchronized(ItemDisplayContents.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> UNRESTRAINED = RegistryUtil.registerDataComponentType("unrestrained", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());

	public static final Holder<DataComponentType<Unit>> SWIFT_SWIM = RegistryUtil.registerDataComponentType("swift_swim", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> HIGH_STEP = RegistryUtil.registerDataComponentType("high_step", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());
	public static final Holder<DataComponentType<Unit>> AQUATIC_AGILITY = RegistryUtil.registerDataComponentType("aquatic_agility", DataComponentType.<Unit>builder().persistent(Unit.CODEC).networkSynchronized(Unit.STREAM_CODEC).cacheEncoding().build());

	// Phase and DimensionType must sync for the Moon Dial's model property and Level for tooltip. DimensionType is the only one allowed to trigger the swap animation in first-person hand
	public static final Holder<DataComponentType<Optional<MoonPhase>>> MOON_DIAL_PHASE = RegistryUtil.registerDataComponentType("moon_dial_phase", DataComponentType.<Optional<MoonPhase>>builder().persistent(ExtraCodecs.optionalEmptyMap(MoonPhase.CODEC)).networkSynchronized(ByteBufCodecs.VAR_INT.map(index -> MoonPhase.values()[index], MoonPhase::index).apply(ByteBufCodecs::optional)).cacheEncoding().ignoreSwapAnimation().build());
	public static final Holder<DataComponentType<ResourceKey<DimensionType>>> MOON_DIAL_DIMENSION = RegistryUtil.registerDataComponentType("moon_dial_dimension", DataComponentType.<ResourceKey<DimensionType>>builder().persistent(ResourceKey.codec(Registries.DIMENSION_TYPE)).networkSynchronized(ResourceKey.streamCodec(Registries.DIMENSION_TYPE)).cacheEncoding().build());
	public static final Holder<DataComponentType<ResourceKey<Level>>> MOON_DIAL_LEVEL = RegistryUtil.registerDataComponentType("moon_dial_level", DataComponentType.<ResourceKey<Level>>builder().persistent(ResourceKey.codec(Registries.DIMENSION)).networkSynchronized(ResourceKey.streamCodec(Registries.DIMENSION)).ignoreSwapAnimation().build());

	private static <T> Holder<DataComponentType<T>> register(String name, final Codec<T> codec) {
		return register(name, codec, null);
	}

	private static <T> Holder<DataComponentType<T>> register(String name, final Codec<T> codec, @Nullable final StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec) {
		if (streamCodec == null) {
			return RegistryUtil.registerDataComponentType(name, DataComponentType.<T>builder().persistent(codec).build());
		} else {
			return RegistryUtil.registerDataComponentType(name, DataComponentType.<T>builder().persistent(codec).networkSynchronized(streamCodec).build());
		}
	}

	public static void register() {
		TFCommon.LOGGER.info("Registering data component types...");
	}
}