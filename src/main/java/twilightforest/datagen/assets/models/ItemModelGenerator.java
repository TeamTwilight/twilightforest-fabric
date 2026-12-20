package twilightforest.datagen.assets.models;

import net.minecraft.client.color.item.Dye;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.RangeSelectItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.conditional.Broken;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.client.renderer.item.properties.conditional.HasComponent;
import net.minecraft.client.renderer.item.properties.numeric.Count;
import net.minecraft.client.renderer.item.properties.numeric.UseDuration;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.renderer.item.properties.select.TrimMaterialProperty;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import twilightforest.TFCommon;
import twilightforest.client.model.item.EmissiveItemModel;
import twilightforest.client.model.item.TravellersGearItemModel;
import twilightforest.client.properties.*;
import twilightforest.client.renderer.special.*;
import twilightforest.datagen.helpers.ItemModelBuilders;
import twilightforest.init.*;
import twilightforest.item.ArcticArmorItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

public class ItemModelGenerator extends ItemModelBuilders {

	public ItemModelGenerator(ItemModelOutput output, BiConsumer<Identifier, ModelInstance> modelOutput) {
		super(output, modelOutput);
	}

	@Override
	public void run() {
		this.generateFlatItem(TFItems.MAGIC_MAP.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MAZE_MAP.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.ORE_MAP.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.FILLED_MAGIC_MAP.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.FILLED_MAZE_MAP.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.FILLED_ORE_MAP.value(), ModelTemplates.FLAT_ITEM);
		this.generateEmissiveFlatItem(TFItems.TORCHBERRIES.value(), 15);
		this.generateFlatItem(TFItems.RAVEN_FEATHER.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MAGIC_MAP_FOCUS.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MAZE_MAP_FOCUS.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.CHARM_OF_LIFE_1.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.CHARM_OF_LIFE_2.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.CHARM_OF_KEEPING_1.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.CHARM_OF_KEEPING_2.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.CHARM_OF_KEEPING_3.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.TRANSFORMATION_POWDER.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.RAW_VENISON.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.COOKED_VENISON.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.RAW_MEEF.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.COOKED_MEEF.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MAZE_WAFER.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MEEF_STROGANOFF.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.HYDRA_CHOP.value(), ModelTemplates.FLAT_ITEM);
		this.itemModelOutput.accept(TFBlocks.EXPERIMENT_115.value().asItem(), ItemModelUtils.select(new Experiment115Type(), ItemModelUtils.plainModel(this.createFlatItemModel(TFBlocks.EXPERIMENT_115.value().asItem(), ModelTemplates.FLAT_ITEM)),
			ItemModelUtils.when("think", ItemModelUtils.plainModel(ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(TFBlocks.EXPERIMENT_115.value().asItem(), "_think"), TextureMapping.layer0(new Material(TFCommon.prefix("item/think115"))), this.modelOutput))),
			ItemModelUtils.when("full", ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(TFBlocks.EXPERIMENT_115.value(), "_8_8_regenerating")))));
		this.generateFlatItem(TFItems.LIVEROOT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.RAW_IRONWOOD.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.IRONWOOD_INGOT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.STEELEAF_INGOT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.NAGA_SCALE.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.WROUGHT_IRON_BAR.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.ARMOR_SHARD.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.ARMOR_SHARD_CLUSTER.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.KNIGHTMETAL_INGOT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.KNIGHTMETAL_RING.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.FIERY_BLOOD.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.FIERY_TEARS.value(), ModelTemplates.FLAT_ITEM);
		this.generateEmissiveFlatItem(TFItems.FIERY_INGOT.value(), 15);
		this.generateFlatItem(TFItems.ARCTIC_FUR.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.ALPHA_YETI_FUR.value(), ModelTemplates.FLAT_ITEM);
		Identifier empty = ModelTemplates.FLAT_ITEM.create(TFCommon.prefix("item/potion_flask_empty"), TextureMapping.layer0(new Material(TFCommon.prefix("block/blank"))), this.modelOutput);
		this.generatePotionFlask(TFItems.BRITTLE_FLASK.value(), true, empty);
		this.generatePotionFlask(TFItems.GREATER_FLASK.value(), false, empty);
		this.itemModelOutput.accept(TFItems.EXANIMATE_ESSENCE.value(), new EmissiveItemModel.Unbaked(ItemModelUtils.plainModel(this.twoLayerItem(TFItems.EXANIMATE_ESSENCE.value(), "_flames", ModelTemplates.TWO_LAYERED_ITEM)), 15));
		this.generateFlatItem(TFItems.CROWN_SPLINTER.value(), ModelTemplates.FLAT_ITEM);
		this.itemModelOutput.accept(TFBlocks.RED_THREAD.value().asItem(), ItemModelUtils.rangeSelect(new Count(true), ItemModelUtils.plainModel(this.createFlatItemModel(TFBlocks.RED_THREAD.value().asItem(), ModelTemplates.FLAT_ITEM)), List.of(
			ItemModelUtils.override(ItemModelUtils.plainModel(this.createFlatItemModel(TFBlocks.RED_THREAD.value().asItem(), "_bundle_0", ModelTemplates.FLAT_ITEM)), 4.0F / 64.0F),
			ItemModelUtils.override(ItemModelUtils.plainModel(this.createFlatItemModel(TFBlocks.RED_THREAD.value().asItem(), "_bundle_1", ModelTemplates.FLAT_ITEM)), 16.0F / 64.0F),
			ItemModelUtils.override(ItemModelUtils.plainModel(this.createFlatItemModel(TFBlocks.RED_THREAD.value().asItem(), "_bundle_2", ModelTemplates.FLAT_ITEM)), 32.0F / 64.0F))));
		this.generateTwoLayerItem(TFItems.BORER_ESSENCE.value(), "_particles", ModelTemplates.TWO_LAYERED_ITEM);
		this.generateEmissiveFlatItem(TFItems.CARMINITE.value(), 7);
		this.generateEmissiveFlatItem(TFItems.TOWER_KEY.value(), 15);
		this.generateFlatItem(TFItems.MAGIC_BEANS.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MUSIC_DISC_THREAD.value(), ModelTemplates.MUSIC_DISC);
		this.generateFlatItem(TFItems.MUSIC_DISC_FINDINGS.value(), ModelTemplates.MUSIC_DISC);
		this.generateFlatItem(TFItems.MUSIC_DISC_RADIANCE.value(), ModelTemplates.MUSIC_DISC);
		this.generateFlatItem(TFItems.MUSIC_DISC_STEPS.value(), ModelTemplates.MUSIC_DISC);
		this.generateFlatItem(TFItems.MUSIC_DISC_MOTION.value(), ModelTemplates.MUSIC_DISC);
		this.generateFlatItem(TFItems.MUSIC_DISC_WAYFARER.value(), ModelTemplates.MUSIC_DISC);
		this.generateFlatItem(TFItems.MUSIC_DISC_HOME.value(), ModelTemplates.MUSIC_DISC);
		this.generateFlatItem(TFItems.MUSIC_DISC_MAKER.value(), ModelTemplates.MUSIC_DISC);
		this.generateFlatItem(TFItems.MUSIC_DISC_SUPERSTITIOUS.value(), ModelTemplates.MUSIC_DISC);

		this.generatePattern(TFItems.NAGA_BANNER_PATTERN.value());
		this.generatePattern(TFItems.LICH_BANNER_PATTERN.value());
		this.generatePattern(TFItems.MINOSHROOM_BANNER_PATTERN.value());
		this.generatePattern(TFItems.HYDRA_BANNER_PATTERN.value());
		this.generatePattern(TFItems.KNIGHT_PHANTOM_BANNER_PATTERN.value());
		this.generatePattern(TFItems.UR_GHAST_BANNER_PATTERN.value());
		this.generatePattern(TFItems.ALPHA_YETI_BANNER_PATTERN.value());
		this.generatePattern(TFItems.SNOW_QUEEN_BANNER_PATTERN.value());
		this.generatePattern(TFItems.QUEST_RAM_BANNER_PATTERN.value());

		this.generateFlatItem(TFItems.TWILIGHT_OAK_BOAT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.CANOPY_BOAT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MANGROVE_BOAT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.DARK_BOAT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.TIME_BOAT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.TRANSFORMATION_BOAT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MINING_BOAT.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.SORTING_BOAT.value(), ModelTemplates.FLAT_ITEM);

		this.generateChestBoat(TFItems.TWILIGHT_OAK_CHEST_BOAT.value());
		this.generateChestBoat(TFItems.CANOPY_CHEST_BOAT.value());
		this.generateChestBoat(TFItems.MANGROVE_CHEST_BOAT.value());
		this.generateChestBoat(TFItems.DARK_CHEST_BOAT.value());
		this.generateChestBoat(TFItems.TIME_CHEST_BOAT.value());
		this.generateChestBoat(TFItems.TRANSFORMATION_CHEST_BOAT.value());
		this.generateChestBoat(TFItems.MINING_CHEST_BOAT.value());
		this.generateChestBoat(TFItems.SORTING_CHEST_BOAT.value());

		this.generateTrimmableArmorSet(TFItems.IRONWOOD_HELMET.value(), TFItems.IRONWOOD_CHESTPLATE.value(), TFItems.IRONWOOD_LEGGINGS.value(), TFItems.IRONWOOD_BOOTS.value(), false, Map.of());
		this.generateFlatItem(TFItems.IRONWOOD_SWORD.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.IRONWOOD_PICKAXE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.IRONWOOD_AXE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.IRONWOOD_SHOVEL.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.IRONWOOD_HOE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);

		this.generateTrimmableArmorSet(TFItems.STEELEAF_HELMET.value(), TFItems.STEELEAF_CHESTPLATE.value(), TFItems.STEELEAF_LEGGINGS.value(), TFItems.STEELEAF_BOOTS.value(), false, Map.of());
		this.generateFlatItem(TFItems.STEELEAF_SWORD.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.STEELEAF_PICKAXE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.STEELEAF_AXE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.STEELEAF_SHOVEL.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.STEELEAF_HOE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);

		this.generateTrimmableArmorSet(TFItems.KNIGHTMETAL_HELMET.value(), TFItems.KNIGHTMETAL_CHESTPLATE.value(), TFItems.KNIGHTMETAL_LEGGINGS.value(), TFItems.KNIGHTMETAL_BOOTS.value(), false, Map.of());
		this.generateFlatItem(TFItems.KNIGHTMETAL_SWORD.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.KNIGHTMETAL_PICKAXE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.KNIGHTMETAL_AXE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.itemModelOutput.accept(TFItems.BLOCK_AND_CHAIN.value(), ItemModelUtils.conditional(new HasComponent(TFDataComponents.THROWN_PROJECTILE.value(), false),
			ItemModelUtils.plainModel(this.createFlatItemModel(TFItems.BLOCK_AND_CHAIN.value(), "_thrown", ModelTemplates.FLAT_HANDHELD_ITEM)),
			ItemModelUtils.plainModel(this.createFlatItemModel(TFItems.BLOCK_AND_CHAIN.value(), ModelTemplates.FLAT_HANDHELD_ITEM))));
		this.generateKnightmetalShield(TFItems.KNIGHTMETAL_SHIELD.value());

		this.generateFullbrightTrimmableItem(TFItems.FIERY_HELMET.value(), TRIM_PREFIX_HELMET, Map.of());
		this.generateFullbrightTrimmableItem(TFItems.FIERY_CHESTPLATE.value(), TRIM_PREFIX_CHESTPLATE, Map.of());
		this.generateFullbrightTrimmableItem(TFItems.FIERY_LEGGINGS.value(), TRIM_PREFIX_LEGGINGS, Map.of());
		this.generateFullbrightTrimmableItem(TFItems.FIERY_BOOTS.value(), TRIM_PREFIX_BOOTS, Map.of());
		this.generateEmissiveFlatHandheldItem(TFItems.FIERY_SWORD.value(), 15);
		this.generateEmissiveFlatHandheldItem(TFItems.FIERY_PICKAXE.value(), 15);

		this.generateDyedTrimmableItem(TFItems.ARCTIC_HELMET.value(), TRIM_PREFIX_HELMET, Map.of(), new Dye(ArcticArmorItem.DEFAULT_COLOR));
		this.generateDyedTrimmableItem(TFItems.ARCTIC_CHESTPLATE.value(), TRIM_PREFIX_CHESTPLATE, Map.of(), new Dye(ArcticArmorItem.DEFAULT_COLOR));
		this.generateDyedTrimmableItem(TFItems.ARCTIC_LEGGINGS.value(), TRIM_PREFIX_LEGGINGS, Map.of(), new Dye(ArcticArmorItem.DEFAULT_COLOR));
		this.generateDyedTrimmableItem(TFItems.ARCTIC_BOOTS.value(), TRIM_PREFIX_BOOTS, Map.of(), new Dye(ArcticArmorItem.DEFAULT_COLOR));

		this.generateTrimmableArmorSet(TFItems.YETI_HELMET.value(), TFItems.YETI_CHESTPLATE.value(), TFItems.YETI_LEGGINGS.value(), TFItems.YETI_BOOTS.value(), false, Map.of());

		this.generateTrimmableItem(TFItems.PHANTOM_HELMET.value(), TRIM_PREFIX_HELMET, false, Map.of());
		this.generateTrimmableItem(TFItems.PHANTOM_CHESTPLATE.value(), TRIM_PREFIX_CHESTPLATE, false, Map.of());

		this.generateTrimmableItem(TFItems.NAGA_CHESTPLATE.value(), TRIM_PREFIX_CHESTPLATE, false, Map.of());
		this.generateTrimmableItem(TFItems.NAGA_LEGGINGS.value(), TRIM_PREFIX_LEGGINGS, false, Map.of());

		Identifier mysticCrown = ModelLocationUtils.getModelLocation(TFItems.MYSTIC_CROWN.value());
		this.itemModelOutput.accept(TFItems.MYSTIC_CROWN.value(), ItemModelUtils.select(new DisplayContext(),
			ItemModelUtils.specialModel(mysticCrown, new MysticCrownSpecialRenderer.Unbaked(ItemDisplayContext.NONE)),
			ItemModelUtils.when(ItemDisplayContext.GUI, ItemModelUtils.specialModel(mysticCrown, new MysticCrownSpecialRenderer.Unbaked(ItemDisplayContext.GUI)))));

		this.generateFlatItem(TFItems.MAZEBREAKER_PICKAXE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.DIAMOND_MINOTAUR_AXE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.GOLDEN_MINOTAUR_AXE.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateTwoLayerItem(TFItems.ICE_SWORD.value(), "", "_solid", "_clear", TFModelTemplates.TWO_LAYERED_HANDHELD);
		this.generateTwoLayerItem(TFItems.GLASS_SWORD.value(), "", "_solid", "_clear", TFModelTemplates.TWO_LAYERED_HANDHELD);

		this.generateBow(TFItems.TRIPLE_BOW.value(), false);
		this.generateBow(TFItems.SEEKER_BOW.value(), false);
		this.generateBow(TFItems.ICE_BOW.value(), true);
		this.generateBow(TFItems.ENDER_BOW.value(), false);

		this.generateFlatItem(TFItems.ICE_BOMB.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.TWILIGHT_SCEPTER.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.LIFEDRAIN_SCEPTER.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.ZOMBIE_SCEPTER.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.generateFlatItem(TFItems.FORTIFICATION_SCEPTER.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.itemModelOutput.accept(TFItems.LAMP_OF_CINDERS.value(), ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(TFItems.LAMP_OF_CINDERS.value())));
		this.generateFlatItem(TFItems.EMPERORS_CLOTH.value(), ModelTemplates.FLAT_ITEM);
		this.generateOreMagnet(TFItems.ORE_MAGNET.value());
		this.itemModelOutput.accept(TFItems.ORE_METER.value(), ItemModelUtils.conditional(new OreMeterFlash(),
			ItemModelUtils.plainModel(this.createFlatItemModel(TFItems.ORE_METER.value(), "_active", ModelTemplates.FLAT_ITEM)),
			ItemModelUtils.plainModel(this.createFlatItemModel(TFItems.ORE_METER.value(), ModelTemplates.FLAT_ITEM))));
		this.generateFlatItem(TFItems.POCKET_WATCH.value(), ModelTemplates.FLAT_ITEM);
		this.generateMoonDial(TFItems.MOON_DIAL.value());
		this.generateBooleanDispatch(TFItems.CRUMBLE_HORN.value(), ItemModelUtils.isUsingItem(),
			ItemModelUtils.plainModel(TFModelTemplates.createItem(Identifier.withDefaultNamespace("tooting_goat_horn").toString(), TextureSlot.LAYER0).create(TFCommon.prefix("tooting_crumble_horn"), TextureMapping.layer0(TFItems.CRUMBLE_HORN.value()), this.modelOutput)),
			ItemModelUtils.plainModel(TFModelTemplates.createItem(Identifier.withDefaultNamespace("goat_horn").toString(), TextureSlot.LAYER0).create(TFItems.CRUMBLE_HORN.value(), TextureMapping.layer0(TFItems.CRUMBLE_HORN.value()), this.modelOutput)));
		this.generateFlatItem(TFItems.PEACOCK_FEATHER_FAN.value(), ModelTemplates.FLAT_HANDHELD_ITEM);
		this.itemModelOutput.accept(TFItems.MOONWORM_QUEEN.value(), ItemModelUtils.conditional(new MoonwormQueenPulse(),
			new EmissiveItemModel.Unbaked(ItemModelUtils.plainModel(this.createFlatItemModel(TFItems.MOONWORM_QUEEN.value(), "_alt", ModelTemplates.FLAT_HANDHELD_ITEM)), 15),
			new EmissiveItemModel.Unbaked(ItemModelUtils.plainModel(this.createFlatItemModel(TFItems.MOONWORM_QUEEN.value(), ModelTemplates.FLAT_HANDHELD_ITEM)), 15)));
		this.generateFlatItem(TFItems.MAGIC_PAINTING.value(), ModelTemplates.FLAT_ITEM);

		this.generateFlatItem(TFItems.CUBE_TALISMAN.value(), ModelTemplates.FLAT_ITEM);
		this.itemModelOutput.accept(TFItems.CUBE_OF_ANNIHILATION.value(), ItemModelUtils.conditional(new HasComponent(TFDataComponents.THROWN_PROJECTILE.value(), false),
			ItemModelUtils.plainModel(this.createFlatItemModel(TFItems.CUBE_OF_ANNIHILATION.value(), "_thrown", ModelTemplates.FLAT_HANDHELD_ITEM)),
			ItemModelUtils.plainModel(this.createFlatItemModel(TFItems.CUBE_OF_ANNIHILATION.value(), ModelTemplates.FLAT_HANDHELD_ITEM))));
		this.generateFlatItem(TFItems.FOUR_LEAF_CLOVER.value(), ModelTemplates.FLAT_ITEM);

		this.generateFlatItem(TFItems.RASPBERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.BLUEBERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.BLACKBERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MALOBERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.BLIGHTBERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.DUSKBERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.SKYBERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.STINGBERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.COPPER_BERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.IRON_BERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.GOLD_BERRY.value(), ModelTemplates.FLAT_ITEM);
		this.generateEmissiveFlatItem(TFItems.ESSENCE_BERRY.value(), 15);

		this.generateFlatItem(TFItems.BEEF_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.CHICKEN_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.PORK_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MUTTON_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.RABBIT_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MEEF_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.VENISON_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.MONSTER_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.COD_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.SALMON_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.TROPICAL_FISH_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.FUGU_JERKY.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.SHIKA_SENBEI.value(), ModelTemplates.FLAT_ITEM);

		this.generateFlatItem(TFItems.GELATINOUS_MAZE_SLIME_DROP.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.GELATINOUS_SLIME_DROP.value(), ModelTemplates.FLAT_ITEM);
		this.itemModelOutput.accept(TFItems.BERRY_MEDLEY.value(), ItemModelUtils.plainModel(this.generateLayeredItem(TFItems.BERRY_MEDLEY.value(), TextureMapping.getItemTexture(Items.BOWL), TextureMapping.getItemTexture(TFItems.BERRY_MEDLEY.value()))));
		this.itemModelOutput.accept(TFItems.MOSS_SOUP.value(), ItemModelUtils.plainModel(this.generateLayeredItem(TFItems.MOSS_SOUP.value(), TextureMapping.getItemTexture(Items.BOWL), TextureMapping.getItemTexture(TFItems.MOSS_SOUP.value()))));

		this.generateFlatItem(TFItems.MAZE_SLIME_BALL.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.TANNIN.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.TREATED_LEATHER.value(), ModelTemplates.FLAT_ITEM);
		this.generateFlatItem(TFItems.TANNED_LEATHER.value(), ModelTemplates.FLAT_ITEM);

		this.generateTravellersGear(TFItems.TRAVELLERS_GOGGLES.value(), TFCommon.prefix("travellers_modifiers/goggles"));
		this.generateLayeredTravellersGear(TFItems.TRAVELLERS_VEST.value(), TFItems.TRAVELLERS_GLOVES.value(), "gloves", new HasComponent(TFDataComponents.TRAVELLERS_HAS_GLOVES.value(), true), TFCommon.prefix("travellers_modifiers/vest"));
		this.generateTravellersGear(TFItems.TRAVELLERS_WINGS.value(), TFCommon.prefix("travellers_modifiers/wings"));
		this.generateTravellersGear(TFItems.TRAVELLERS_BOOTS.value(), TFCommon.prefix("travellers_modifiers/boots"));
		this.generateFlatItem(TFItems.TRAVELLERS_BELT.value(), ModelTemplates.FLAT_ITEM);

		this.generateSpawnEgg("alpha_yeti", 0xCDCDCD, 0x29486E);
		this.generateSpawnEgg("armored_giant", 0x239391, 0x9A9A9A);
		this.generateSpawnEgg("bighorn_sheep", 0xDBCEAF, 0xD7C771);
		this.generateSpawnEgg("block_and_chain_goblin", 0xD3E7BC, 0x1F3FFF);
		this.generateSpawnEgg("boar", 0x83653B, 0xFFEFCA);
		this.generateSpawnEgg("carminite_broodling", 0x343C14, 0xBAEE02);
		this.generateSpawnEgg("carminite_ghastguard", 0xBCBCBC, 0xB77878);
		this.generateSpawnEgg("carminite_ghastling", 0xBCBCBC, 0xA74343);
		this.generateSpawnEgg("carminite_golem", 0x6B3D20, 0xE2DDDA);
		this.generateSpawnEgg("death_tome", 0x774E22, 0xDBCDBE);
		this.generateSpawnEgg("deer", 0x7B4D2E, 0x4B241D);
		this.generateSpawnEgg("dwarf_rabbit", 0xFEFEEE, 0xCCAA99);
		this.generateSpawnEgg("fire_beetle", 0x1D0B00, 0xCB6F25);
		this.generateSpawnEgg("giant_miner", 0x211B52, 0x9A9A9A);
		this.generateSpawnEgg("hedge_spider", 0x235F13, 0x562653);
		this.generateSpawnEgg("helmet_crab", 0xFB904B, 0xD3E7BC);
		this.generateSpawnEgg("hostile_wolf", 0xD7D3D3, 0xAB1E14);
		this.generateSpawnEgg("hydra", 0x142940, 0x29806B);
		this.generateSpawnEgg("ice_crystal", 0xDCE9FE, 0xADCAFB);
		this.generateSpawnEgg("king_spider", 0x2C1A0E, 0xFFC017);
		this.generateSpawnEgg("knight_phantom", 0xA6673B, 0xD3E7BC);
		this.generateSpawnEgg("kobold", 0x372096, 0x895D1B);
		this.generateSpawnEgg("lich", 0xACA489, 0x360472);
		this.generateSpawnEgg("lower_goblin_knight", 0x566055, 0xD3E7BC);
		this.generateSpawnEgg("maze_slime", 0xA3A3A3, 0x2A3B17);
		this.generateSpawnEgg("minoshroom", 0xA81012, 0xAA7D66);
		this.generateSpawnEgg("minotaur", 0x3F3024, 0xAA7D66);
		this.generateSpawnEgg("mist_wolf", 0x3A1411, 0xE2C88A);
		this.generateSpawnEgg("mosquito_swarm", 0x080904, 0x2D2F21);
		this.generateSpawnEgg("naga", 0xA4D316, 0x1B380B);
		this.generateSpawnEgg("penguin", 0x12151B, 0xF9EDD2);
		this.generateSpawnEgg("pinch_beetle", 0xBC9327, 0x241609);
		this.generateSpawnEgg("quest_ram", 0xFEFEEE, 0x33AADD);
		this.generateSpawnEgg("raven", 0x000011, 0x222233);
		this.generateSpawnEgg("redcap", 0x3B3A6C, 0xAB1E14);
		this.generateSpawnEgg("redcap_sapper", 0x575D21, 0xAB1E14);
		this.generateSpawnEgg("skeleton_druid", 0xA3A3A3, 0x2A3B17);
		this.generateSpawnEgg("slime_beetle", 0x0C1606, 0x60A74C);
		this.generateSpawnEgg("snow_guardian", 0xD3E7BC, 0xFEFEFE);
		this.generateSpawnEgg("snow_queen", 0xB1B2D4, 0x87006E);
		this.generateSpawnEgg("squirrel", 0x904F12, 0xEEEEEE);
		this.generateSpawnEgg("stable_ice_core", 0xA1BFF3, 0x7000F8);
		this.generateSpawnEgg("swarm_spider", 0x32022E, 0x17251E);
		this.generateSpawnEgg("tiny_bird", 0x33AADD, 0x1188EE);
		this.generateSpawnEgg("towerwood_borer", 0x5D2B21, 0xACA03A);
		this.generateSpawnEgg("troll", 0x9EA98F, 0xB0948E);
		this.generateSpawnEgg("unstable_ice_core", 0x9AACF5, 0x9B0FA5);
		this.generateSpawnEgg("ur_ghast", 0xBCBCBC, 0xB77878);
		this.generateSpawnEgg("winter_wolf", 0xDFE3E5, 0xB2BCCA);
		this.generateSpawnEgg("wraith", 0x505050, 0x838383);
		this.generateSpawnEgg("yeti", 0xDEDEDE, 0x4675BB);

		this.generateLayeredItem(TFCommon.prefix("item/shield"), new Material(TFCommon.prefix("item/lich_shield_frame")), new Material(TFCommon.prefix("item/lich_shield_fill")));
	}

	private void generateSpawnEgg(String entityName, int primary, int secondary) {
		Item item = BuiltInRegistries.ITEM.getValue(TFCommon.prefix(entityName + "_spawn_egg"));
		Identifier model = this.generateLayeredItem(item, new Material(TFCommon.prefix("item/spawn_egg_base")), new Material(TFCommon.prefix("item/spawn_egg_overlay")));
		this.itemModelOutput.accept(item, ItemModelUtils.tintedModel(model, ItemModelUtils.constantTint(primary), ItemModelUtils.constantTint(secondary)));
	}

	public void generatePattern(Item item) {
		this.itemModelOutput.accept(item, ItemModelUtils.plainModel(ModelTemplates.FLAT_ITEM.create(item, TextureMapping.layer0(new Material(TFCommon.prefix("item/tf_banner_pattern"))), this.modelOutput)));
	}

	public void generateChestBoat(Item boat) {
		this.itemModelOutput.accept(boat, ItemModelUtils.plainModel(ModelTemplates.TWO_LAYERED_ITEM.create(boat, TextureMapping.layered(new Material(ModelLocationUtils.getModelLocation(Items.OAK_CHEST_BOAT)), new Material(ModelLocationUtils.getModelLocation(boat))), this.modelOutput)));
	}

	public void generateKnightmetalShield(Item shieldItem) {
		ItemModel.Unbaked normal = ItemModelUtils.specialModel(ModelLocationUtils.getModelLocation(shieldItem), new KnightmetalShieldSpecialRenderer.Unbaked());
		ItemModel.Unbaked blocking = ItemModelUtils.specialModel(ModelLocationUtils.getModelLocation(shieldItem, "_blocking"), new KnightmetalShieldSpecialRenderer.Unbaked());
		this.itemModelOutput.accept(shieldItem, ItemModelUtils.conditional(ShieldSpecialRenderer.DEFAULT_TRANSFORMATION, ItemModelUtils.isUsingItem(), blocking, normal));
	}

	public void generateBow(Item bowItem, boolean twoLayered) {
		ItemModel.Unbaked base = ItemModelUtils.plainModel(twoLayered ? this.twoLayerItem(bowItem, "", "_solid", "_clear", TFModelTemplates.TWO_LAYERED_BOW) : this.createFlatItemModel(bowItem, ModelTemplates.BOW));
		ItemModel.Unbaked pull0 = ItemModelUtils.plainModel(twoLayered ? this.twoLayerItem(bowItem, "_pulling_0", "_solid", "_clear", TFModelTemplates.TWO_LAYERED_BOW) : this.createFlatItemModel(bowItem, "_pulling_0", ModelTemplates.BOW));
		ItemModel.Unbaked pull1 = ItemModelUtils.plainModel(twoLayered ? this.twoLayerItem(bowItem, "_pulling_1", "_solid", "_clear", TFModelTemplates.TWO_LAYERED_BOW) : this.createFlatItemModel(bowItem, "_pulling_1", ModelTemplates.BOW));
		ItemModel.Unbaked pull2 = ItemModelUtils.plainModel(twoLayered ? this.twoLayerItem(bowItem, "_pulling_2", "_solid", "_clear", TFModelTemplates.TWO_LAYERED_BOW) : this.createFlatItemModel(bowItem, "_pulling_2", ModelTemplates.BOW));
		this.itemModelOutput.accept(bowItem, ItemModelUtils.conditional(ItemModelUtils.isUsingItem(),
			ItemModelUtils.rangeSelect(
				new UseDuration(false),
				0.05F,
				pull0,
				ItemModelUtils.override(pull1, 0.65F),
				ItemModelUtils.override(pull2, 0.9F)
			), base));
	}

	public void generateOreMagnet(Item magnetItem) {
		ItemModel.Unbaked base = ItemModelUtils.plainModel(this.createFlatItemModel(magnetItem, TFModelTemplates.SPECIAL_HANDHELD));
		ItemModel.Unbaked pulling1 = ItemModelUtils.plainModel(this.createFlatItemModel(magnetItem, "_pulling_1", TFModelTemplates.SPECIAL_HANDHELD));
		ItemModel.Unbaked pulling2 = ItemModelUtils.plainModel(this.createFlatItemModel(magnetItem, "_pulling_2", TFModelTemplates.SPECIAL_HANDHELD));
		this.itemModelOutput.accept(magnetItem, ItemModelUtils.conditional(ItemModelUtils.isUsingItem(),
			ItemModelUtils.rangeSelect(new UseDuration(false), 0.05F, base,
				ItemModelUtils.override(pulling1, 0.5F),
				ItemModelUtils.override(pulling2, 1.0F)),
			base));
	}

	public void generateMoonDial(Item dial) {
		List<RangeSelectItemModel.Entry> entries = new ArrayList<>(8);
		for (int phase = 0; phase < 8; phase++) {
			ItemModel.Unbaked model = ItemModelUtils.plainModel(this.createFlatItemModel(dial, phase == 0 ? "" : "_" + phase, TFModelTemplates.MOON_DIAL));
			entries.add(ItemModelUtils.override(model, phase));
		}
		this.itemModelOutput.accept(dial, ItemModelUtils.rangeSelect(new MoonDialPhaseProperty(8), 1.0F, entries));
	}

	public void generatePotionFlask(Item flask, boolean crackable, Identifier empty) {
		List<RangeSelectItemModel.Entry> potionEntries = new ArrayList<>();
		List<RangeSelectItemModel.Entry> flaskEntries = new ArrayList<>();
		String[] suffixes = {"_labelled", "_splintered", "_damaged"};


		for (int i = 0; i < 3; i++) {
			potionEntries.add(ItemModelUtils.override(ItemModelUtils.tintedModel(this.createFlatItemModel(flask, "_" + (i + 1), ModelTemplates.FLAT_ITEM), new PotionFlaskTintSource()), i + 1));
			if (i == 0) {
				ItemModel.Unbaked base = ItemModelUtils.plainModel(this.createFlatItemModel(flask, ModelTemplates.FLAT_ITEM));
				flaskEntries.add(ItemModelUtils.override(crackable ?
					ItemModelUtils.conditional(new HasComponent(TFDataComponents.POTION_FLASK_CONTENTS.value(), true),
						ItemModelUtils.plainModel(this.createFlatItemModel(flask, suffixes[i], ModelTemplates.FLAT_ITEM)), base) : base, 0));
			} else if (crackable) {
				flaskEntries.add(ItemModelUtils.override(ItemModelUtils.plainModel(this.createFlatItemModel(flask, suffixes[i], ModelTemplates.FLAT_ITEM)), i));
			}
		}

		ItemModel.Unbaked flaskModel = crackable ? ItemModelUtils.rangeSelect(new PotionFlaskDamage(false), flaskEntries) : flaskEntries.getFirst().model();
		ItemModel.Unbaked potionModel = ItemModelUtils.rangeSelect(new PotionFlaskDosage(false), ItemModelUtils.plainModel(empty), potionEntries);

		this.itemModelOutput.accept(flask, ItemModelUtils.composite(potionModel, flaskModel));
	}

	public void generateTwoLayerItem(Item item, String modelSuffix, String suffix1, String suffix2, ModelTemplate template) {
		this.itemModelOutput.accept(item, ItemModelUtils.plainModel(this.twoLayerItem(item, modelSuffix, suffix1, suffix2, template)));
	}

	public void generateTwoLayerItem(Item item, String suffix, ModelTemplate template) {
		this.itemModelOutput.accept(item, ItemModelUtils.plainModel(this.twoLayerItem(item, "", "", suffix, template)));
	}

	public Identifier twoLayerItem(Item item, String suffix, ModelTemplate template) {
		return this.twoLayerItem(item, "", "", suffix, template);
	}

	public Identifier twoLayerItem(Item item, String modelSuffix, String suffix1, String suffix2, ModelTemplate template) {
		return template.create(ModelLocationUtils.getModelLocation(item, modelSuffix), TextureMapping.layered(TextureMapping.getItemTexture(item, suffix1 + modelSuffix), TextureMapping.getItemTexture(item, suffix2 + modelSuffix)), this.modelOutput);
	}

	public void generateTravellersGear(Item item, Identifier modifierDirectory) {
		this.itemModelOutput.accept(item, ItemModelUtils.conditional(new Broken(),
			new TravellersGearItemModel.Unbaked(ItemModelUtils.plainModel(this.createFlatItemModel(item, "_broken", ModelTemplates.FLAT_ITEM)), modifierDirectory.withSuffix("/broken")),
			new TravellersGearItemModel.Unbaked(ItemModelUtils.plainModel(this.createFlatItemModel(item, ModelTemplates.FLAT_ITEM)), modifierDirectory)));
	}

	public void generateLayeredTravellersGear(Item item, Item overlay, String overlayName, ConditionalItemModelProperty property, Identifier modifierDirectory) {
		ItemModel.Unbaked gearModel = ItemModelUtils.conditional(new Broken(),
			new TravellersGearItemModel.Unbaked(ItemModelUtils.plainModel(this.createFlatItemModel(item, "_broken", ModelTemplates.FLAT_ITEM)), modifierDirectory.withSuffix("/broken")),
			new TravellersGearItemModel.Unbaked(ItemModelUtils.plainModel(this.createFlatItemModel(item, ModelTemplates.FLAT_ITEM)), modifierDirectory));
		ItemModel.Unbaked baseOverlay = ItemModelUtils.plainModel(this.createFlatItemModel(overlay, ModelTemplates.FLAT_ITEM));
		ItemModel.Unbaked overlayModel = ItemModelUtils.conditional(new Broken(),
			ItemModelUtils.plainModel(this.attachedOverlayModel(modifierDirectory.withSuffix("/broken/" + overlayName))),
			ItemModelUtils.plainModel(this.attachedOverlayModel(modifierDirectory.withSuffix("/" + overlayName))));
		this.itemModelOutput.accept(overlay, baseOverlay);
		this.itemModelOutput.accept(item, ItemModelUtils.conditional(property, ItemModelUtils.composite(gearModel, overlayModel), gearModel));
	}

	public Identifier attachedOverlayModel(Identifier sprite) {
		Identifier texture = sprite.withPrefix("item/");
		return ModelTemplates.FLAT_ITEM.create(texture, TextureMapping.layer0(new Material(texture)), this.modelOutput);
	}

	public void generateEmissiveFlatItem(Item item, int lightEmission) {
		this.itemModelOutput.accept(item,
			new EmissiveItemModel.Unbaked(
				ItemModelUtils.plainModel(this.createFlatItemModel(item, ModelTemplates.FLAT_ITEM)),
				lightEmission
			)
		);
	}

	public void generateEmissiveFlatHandheldItem(Item item, int lightEmission) {
		this.itemModelOutput.accept(item,
			new EmissiveItemModel.Unbaked(
				ItemModelUtils.plainModel(this.createFlatItemModel(item, ModelTemplates.FLAT_HANDHELD_ITEM)),
				lightEmission
			)
		);
	}

	public void generateDyedTrimmableItem(Item armor, Identifier slotTrimPrefix, Map<TrimMaterials.Palette, TrimMaterials.Palette> trimPaletteReplacements, Dye defaultColor) {
		Identifier modelLocation = ModelLocationUtils.getModelLocation(armor);
		Material itemTexture = TextureMapping.getItemTexture(armor);
		Material overlayTexture = TextureMapping.getItemTexture(armor, "_overlay");
		List<SelectItemModel.SwitchCase<ResourceKey<TrimMaterial>>> cases = new ArrayList<>(TRIM_MATERIAL_MODELS.size());
		for(TrimMaterialData material : TRIM_MATERIAL_MODELS) {
			Identifier trimModelLocation = modelLocation.withSuffix("_" + material.palette().suffix() + "_trim");
			TrimMaterials.Palette palette = trimPaletteReplacements.getOrDefault(material.palette(), material.palette());
			Material trimOverlayTexture = new Material(slotTrimPrefix.withSuffix("_" + palette.suffix()));
			this.generateLayeredItem(trimModelLocation, itemTexture, overlayTexture, trimOverlayTexture);
			ItemModel.Unbaked trimModel = ItemModelUtils.tintedModel(trimModelLocation, defaultColor);
			cases.add(ItemModelUtils.when(material.materialKey(), trimModel));
		}
		ModelTemplates.TWO_LAYERED_ITEM.create(modelLocation, TextureMapping.layered(itemTexture, overlayTexture), this.modelOutput);
		ItemModel.Unbaked untrimmedModel = ItemModelUtils.tintedModel(modelLocation, defaultColor);
		this.itemModelOutput.accept(armor, ItemModelUtils.select(new TrimMaterialProperty(), untrimmedModel, cases));
	}

	public void generateFullbrightTrimmableItem(Item armor, Identifier slotTrimPrefix, final Map<TrimMaterials.Palette, TrimMaterials.Palette> trimPaletteReplacements) {
		Identifier modelLocation = ModelLocationUtils.getModelLocation(armor);
		Material itemTexture = TextureMapping.getItemTexture(armor);
		List<SelectItemModel.SwitchCase<ResourceKey<TrimMaterial>>> cases = new ArrayList<>(TRIM_MATERIAL_MODELS.size());
		for(TrimMaterialData material : TRIM_MATERIAL_MODELS) {
			Identifier trimModelLocation = modelLocation.withSuffix("_" + material.palette().suffix() + "_trim");
			TrimMaterials.Palette palette = trimPaletteReplacements.getOrDefault(material.palette(), material.palette());
			Material trimOverlayTexture = new Material(slotTrimPrefix.withSuffix("_" + palette.suffix()));
			this.generateLayeredItem(trimModelLocation, itemTexture, trimOverlayTexture);
			ItemModel.Unbaked trimModel = new EmissiveItemModel.Unbaked(ItemModelUtils.plainModel(trimModelLocation), 15);
			cases.add(ItemModelUtils.when(material.materialKey(), trimModel));
		}
		ModelTemplates.FLAT_ITEM.create(modelLocation, TextureMapping.layer0(itemTexture), this.modelOutput);
		ItemModel.Unbaked untrimmedModel = new EmissiveItemModel.Unbaked(ItemModelUtils.plainModel(modelLocation), 15);
		this.itemModelOutput.accept(armor, ItemModelUtils.select(new TrimMaterialProperty(), untrimmedModel, cases));
	}
}
