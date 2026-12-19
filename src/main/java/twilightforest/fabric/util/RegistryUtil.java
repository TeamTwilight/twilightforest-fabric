package twilightforest.fabric.util;

import com.mojang.serialization.MapCodec;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.predicates.DataComponentPredicate;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import twilightforest.TFRegistries;
import twilightforest.TFCommon;
import twilightforest.item.travellers_gear.modifiers.TravellersModifier;
import twilightforest.item.travellers_gear.modifiers.display.ItemDisplayType;
import twilightforest.util.Enforcement;
import twilightforest.world.components.chunkblanketing.ChunkBlanketProcessor;
import twilightforest.world.components.chunkblanketing.ChunkBlanketType;
import twilightforest.world.components.layer.vanillalegacy.BiomeLayerType;
import twilightforest.world.components.structures.markerhandler.TemplateMarkerHandlerType;

public final class RegistryUtil {

	public static Holder<BiomeLayerType> registerBiomeLayerType(String name, BiomeLayerType value) {
		return Registry.registerForHolder(
			TFRegistries.BIOME_LAYER_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<ChunkBlanketType> registerChunkBlanketType(String name, MapCodec<? extends ChunkBlanketProcessor> codec) {
		return Registry.registerForHolder(
			TFRegistries.CHUNK_BLANKET_TYPES,
			TFCommon.prefix(name),
			() -> codec
		);
	}

	public static Holder<Enforcement> registerEnforcement(String name, Enforcement value) {
		return Registry.registerForHolder(
			TFRegistries.ENFORCEMENT,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<ItemDisplayType> registerItemDisplayType(String name, ItemDisplayType value) {
		return Registry.registerForHolder(
			TFRegistries.ITEM_DISPLAY_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<TemplateMarkerHandlerType> registerTemplateMarkerHandlerType(String name, TemplateMarkerHandlerType value) {
		return Registry.registerForHolder(
			TFRegistries.TEMPLATE_MARKER_HANDLER_TYPES,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<MapCodec<? extends TravellersModifier>> registerTravellersModifierType(String name, MapCodec<? extends TravellersModifier> codec) {
		return Registry.registerForHolder(
			TFRegistries.TRAVELLERS_MODIFIER_TYPE,
			TFCommon.prefix(name),
			codec
		);
	}

	public static <T extends CriterionTriggerInstance, C extends CriterionTrigger<T>> Holder<C> registerCriterionTrigger(String name, C value) {
		return Registry.registerForHolder(
			BuiltInRegistries.TRIGGER_TYPES,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<Attribute> registerAttribute(String name, Attribute value) {
		return Registry.registerForHolder(
			BuiltInRegistries.ATTRIBUTE,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T extends BlockEntity> Holder<BlockEntityType<T>> registerBlockEntityType(String name, BlockEntityType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.BLOCK_ENTITY_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T extends Block> Holder<T> registerBlock(String name, T value) {
		return Registry.registerForHolder(
			BuiltInRegistries.BLOCK,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<MapCodec<? extends WorldCarver>> registerCarverType(String name, MapCodec<? extends WorldCarver> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.CARVER_TYPE,
			TFCommon.prefix(name),
			codec
		);
	}

	public static Holder<ConsumeEffect.Type<?>> registerConsumeEffectType(String name, ConsumeEffect.Type<?> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.CONSUME_EFFECT_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<CreativeModeTab> registerCreativeModeTab(String name, CreativeModeTab value) {
		return Registry.registerForHolder(
			BuiltInRegistries.CREATIVE_MODE_TAB,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T> Holder<DataComponentType<T>> registerDataComponentType(String name, DataComponentType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.DATA_COMPONENT_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<MapCodec<? extends DensityFunction>> registerDensityFunctionType(String name, MapCodec<? extends DensityFunction> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.DENSITY_FUNCTION_TYPE,
			TFCommon.prefix(name),
			codec
		);
	}

	public static Holder<MapCodec<? extends EnchantmentEntityEffect>> registerEnchantmentEntityEffectType(String name, MapCodec<? extends EnchantmentEntityEffect> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.ENCHANTMENT_ENTITY_EFFECT_TYPE,
			TFCommon.prefix(name),
			codec
		);
	}

	public static <T extends Entity> Holder<EntityType<T>> registerEntityType(String name, EntityType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.ENTITY_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T extends FoliagePlacer> Holder<FoliagePlacerType<T>> registerFoliagePlacerType(String name, FoliagePlacerType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.FOLIAGE_PLACER_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T extends TreeDecorator> Holder<TreeDecoratorType<T>> registerTreeDecoratorType(String name, TreeDecoratorType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.TREE_DECORATOR_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<MapCodec<? extends PlacementModifier>> registerPlacementModifierType(String name, MapCodec<? extends PlacementModifier> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.PLACEMENT_MODIFIER_TYPE,
			TFCommon.prefix(name),
			codec
		);
	}

	public static <T extends TrunkPlacer> Holder<TrunkPlacerType<T>> registerTrunkPlacerType(String name, TrunkPlacerType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.TRUNK_PLACER_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<MapCodec<? extends Feature>> registerFeatureType(String name, MapCodec<? extends Feature> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.FEATURE_TYPE,
			TFCommon.prefix(name),
			codec
		);
	}

	public static <T> Holder<GameRule<T>> registerGameRule(String name, GameRule<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.GAME_RULE,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T extends Item> Holder<T> registerItem(String name, T value) {
		return Registry.registerForHolder(
			BuiltInRegistries.ITEM,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T extends DataComponentPredicate> Holder<DataComponentPredicate.Type<T>> registerDataComponentPredicateType(String name, DataComponentPredicate.Type<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.DATA_COMPONENT_PREDICATE_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<MapCodec<? extends LootItemCondition>> registerLootConditionType(String name, MapCodec<? extends LootItemCondition> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.LOOT_CONDITION_TYPE,
			TFCommon.prefix(name),
			codec
		);
	}

	public static Holder<MapCodec<? extends LootItemFunction>> registerLootFunctionType(String name, MapCodec<? extends LootItemFunction> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.LOOT_FUNCTION_TYPE,
			TFCommon.prefix(name),
			codec
		);
	}

	public static Holder<MapCodec<? extends ContextIntProvider>> registerContextIntProviderType(String name, MapCodec<? extends ContextIntProvider> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.CONTEXT_INT_PROVIDER_TYPE,
			TFCommon.prefix(name),
			codec
		);
	}

	public static Holder<MapDecorationType> registerMapDecorationType(String name, MapDecorationType value) {
		return Registry.registerForHolder(
			BuiltInRegistries.MAP_DECORATION_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T extends AbstractContainerMenu> Holder<MenuType<T>> registerMenuType(String name, MenuType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.MENU,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<MobEffect> registerMobEffect(String name, MobEffect value) {
		return Registry.registerForHolder(
			BuiltInRegistries.MOB_EFFECT,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T extends ParticleType<?>> Holder<T> registerParticleType(String name, T value) {
		return Registry.registerForHolder(
			BuiltInRegistries.PARTICLE_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T extends Recipe<?>> Holder<RecipeSerializer<T>> registerRecipeSerializer(String name, RecipeSerializer<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.RECIPE_SERIALIZER,
			TFCommon.prefix(name),
			value
		);
	}

	public static <T extends Recipe<?>> Holder<RecipeType<T>> registerRecipeType(String name, RecipeType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.RECIPE_TYPE,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<SoundEvent> registerSoundEvent(String name, SoundEvent value) {
		return Registry.registerForHolder(
			BuiltInRegistries.SOUND_EVENT,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<Identifier> registerCustomStat(String name, Identifier value) {
		return Registry.registerForHolder(
			BuiltInRegistries.CUSTOM_STAT,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<StructurePieceType> registerStructurePiece(String name, StructurePieceType value) {
		return Registry.registerForHolder(
			BuiltInRegistries.STRUCTURE_PIECE,
			TFCommon.prefix(name),
			value
		);
	}

	public static Holder<MapCodec<? extends StructurePlacement>> registerStructurePlacement(String name, MapCodec<? extends StructurePlacement> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.STRUCTURE_PLACEMENT,
			TFCommon.prefix(name),
			codec
		);
	}

	public static Holder<MapCodec<? extends StructureProcessor>> registerStructureProcessor(String name, MapCodec<? extends StructureProcessor> codec) {
		return Registry.registerForHolder(
			BuiltInRegistries.STRUCTURE_PROCESSOR,
			TFCommon.prefix(name),
			codec
		);
	}

	public static <T extends Structure> Holder<StructureType<?>> registerStructureType(String name, StructureType<T> value) {
		return Registry.registerForHolder(
			BuiltInRegistries.STRUCTURE_TYPE,
			TFCommon.prefix(name),
			value
		);
	}
}
