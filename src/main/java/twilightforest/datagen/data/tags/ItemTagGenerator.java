package twilightforest.datagen.data.tags;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import twilightforest.datagen.data.tags.compat.ModdedItemTagGenerator;
import twilightforest.datagen.helpers.BlockToItemConverter;
import twilightforest.init.TFBlocks;
import twilightforest.init.TFItems;
import twilightforest.tags.TFItemTags;

import java.util.concurrent.CompletableFuture;

public class ItemTagGenerator extends ModdedItemTagGenerator {

	public ItemTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void addTags(HolderLookup.Provider provider) {
		super.addTags(provider);

		new BlockItemTagGenerator() {
			@Override
			protected TagAppender<Block> tag(TagKey<Block> blockTag, TagKey<Item> itemTag) {
				return new BlockToItemConverter(ItemTagGenerator.this.tag(itemTag));
			}
		}.run();

		this.tag(ItemTags.BOATS).add(
			TFItems.TWILIGHT_OAK_BOAT.unwrapKey().orElseThrow(), TFItems.CANOPY_BOAT.unwrapKey().orElseThrow(),
			TFItems.MANGROVE_BOAT.unwrapKey().orElseThrow(), TFItems.DARK_BOAT.unwrapKey().orElseThrow(),
			TFItems.TIME_BOAT.unwrapKey().orElseThrow(), TFItems.TRANSFORMATION_BOAT.unwrapKey().orElseThrow(),
			TFItems.MINING_BOAT.unwrapKey().orElseThrow(), TFItems.SORTING_BOAT.unwrapKey().orElseThrow()
		);

		this.tag(ItemTags.CHEST_BOATS).add(
			TFItems.TWILIGHT_OAK_CHEST_BOAT.unwrapKey().orElseThrow(), TFItems.CANOPY_CHEST_BOAT.unwrapKey().orElseThrow(),
			TFItems.MANGROVE_CHEST_BOAT.unwrapKey().orElseThrow(), TFItems.DARK_CHEST_BOAT.unwrapKey().orElseThrow(),
			TFItems.TIME_CHEST_BOAT.unwrapKey().orElseThrow(), TFItems.TRANSFORMATION_CHEST_BOAT.unwrapKey().orElseThrow(),
			TFItems.MINING_CHEST_BOAT.unwrapKey().orElseThrow(), TFItems.SORTING_CHEST_BOAT.unwrapKey().orElseThrow()
		);
		this.tag(ItemTags.BEACON_PAYMENT_ITEMS).twilightforest$addTags(TFItemTags.IRONWOOD_INGOTS, TFItemTags.STEELEAF_INGOTS, TFItemTags.KNIGHTMETAL_INGOTS, TFItemTags.FIERY_INGOTS);
		this.tag(ItemTags.PIGLIN_LOVED).add(TFItems.GOLDEN_MINOTAUR_AXE.unwrapKey().orElseThrow(), TFItems.CHARM_OF_KEEPING_3.unwrapKey().orElseThrow(), TFItems.CHARM_OF_LIFE_2.unwrapKey().orElseThrow(), TFItems.LAMP_OF_CINDERS.unwrapKey().orElseThrow());
		this.tag(ItemTags.FOX_FOOD).add(TFItems.TORCHBERRIES.unwrapKey().orElseThrow());

		this.tag(ItemTags.FREEZE_IMMUNE_WEARABLES).add(
			TFItems.FIERY_HELMET.unwrapKey().orElseThrow(),
			TFItems.FIERY_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.FIERY_LEGGINGS.unwrapKey().orElseThrow(),
			TFItems.FIERY_BOOTS.unwrapKey().orElseThrow(),
			TFItems.ARCTIC_HELMET.unwrapKey().orElseThrow(),
			TFItems.ARCTIC_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.ARCTIC_LEGGINGS.unwrapKey().orElseThrow(),
			TFItems.ARCTIC_BOOTS.unwrapKey().orElseThrow(),
			TFItems.YETI_HELMET.unwrapKey().orElseThrow(),
			TFItems.YETI_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.YETI_LEGGINGS.unwrapKey().orElseThrow(),
			TFItems.YETI_BOOTS.unwrapKey().orElseThrow(),
			TFItems.TRAVELLERS_VEST.unwrapKey().orElseThrow(),
			TFItems.TRAVELLERS_BOOTS.unwrapKey().orElseThrow());

		this.tag(ItemTags.CLUSTER_MAX_HARVESTABLES).add(
			TFItems.IRONWOOD_PICKAXE.unwrapKey().orElseThrow(),
			TFItems.STEELEAF_PICKAXE.unwrapKey().orElseThrow(),
			TFItems.KNIGHTMETAL_PICKAXE.unwrapKey().orElseThrow(),
			TFItems.MAZEBREAKER_PICKAXE.unwrapKey().orElseThrow(),
			TFItems.FIERY_PICKAXE.unwrapKey().orElseThrow(),
			TFItems.GIANT_PICKAXE.unwrapKey().orElseThrow());

		this.tag(ItemTags.SWORDS).add(
			TFItems.IRONWOOD_SWORD.unwrapKey().orElseThrow(),
			TFItems.STEELEAF_SWORD.unwrapKey().orElseThrow(),
			TFItems.KNIGHTMETAL_SWORD.unwrapKey().orElseThrow(),
			TFItems.FIERY_SWORD.unwrapKey().orElseThrow(),
			TFItems.GIANT_SWORD.unwrapKey().orElseThrow(),
			TFItems.ICE_SWORD.unwrapKey().orElseThrow(),
			TFItems.GLASS_SWORD.unwrapKey().orElseThrow());

		this.tag(ItemTags.AXES).add(
			TFItems.IRONWOOD_AXE.unwrapKey().orElseThrow(),
			TFItems.STEELEAF_AXE.unwrapKey().orElseThrow(),
			TFItems.KNIGHTMETAL_AXE.unwrapKey().orElseThrow(),
			TFItems.GOLDEN_MINOTAUR_AXE.unwrapKey().orElseThrow(),
			TFItems.DIAMOND_MINOTAUR_AXE.unwrapKey().orElseThrow());

		this.tag(ItemTags.PICKAXES).add(
			TFItems.IRONWOOD_PICKAXE.unwrapKey().orElseThrow(),
			TFItems.STEELEAF_PICKAXE.unwrapKey().orElseThrow(),
			TFItems.KNIGHTMETAL_PICKAXE.unwrapKey().orElseThrow(),
			TFItems.MAZEBREAKER_PICKAXE.unwrapKey().orElseThrow(),
			TFItems.FIERY_PICKAXE.unwrapKey().orElseThrow(),
			TFItems.GIANT_PICKAXE.unwrapKey().orElseThrow());

		this.tag(ItemTags.SHOVELS).add(TFItems.IRONWOOD_SHOVEL.unwrapKey().orElseThrow(), TFItems.STEELEAF_SHOVEL.unwrapKey().orElseThrow());
		this.tag(ItemTags.HOES).add(TFItems.IRONWOOD_HOE.unwrapKey().orElseThrow(), TFItems.STEELEAF_HOE.unwrapKey().orElseThrow());
		this.tag(ItemTags.BREAKS_DECORATED_POTS).add(TFItems.BLOCK_AND_CHAIN.unwrapKey().orElseThrow());
		this.tag(ItemTags.FOOT_ARMOR).add(
			TFItems.IRONWOOD_BOOTS.unwrapKey().orElseThrow(),
			TFItems.STEELEAF_BOOTS.unwrapKey().orElseThrow(),
			TFItems.KNIGHTMETAL_BOOTS.unwrapKey().orElseThrow(),
			TFItems.ARCTIC_BOOTS.unwrapKey().orElseThrow(),
			TFItems.YETI_BOOTS.unwrapKey().orElseThrow(),
			TFItems.FIERY_BOOTS.unwrapKey().orElseThrow(),
			TFItems.TRAVELLERS_BOOTS.unwrapKey().orElseThrow());

		this.tag(ItemTags.LEG_ARMOR).add(
			TFItems.IRONWOOD_LEGGINGS.unwrapKey().orElseThrow(),
			TFItems.STEELEAF_LEGGINGS.unwrapKey().orElseThrow(),
			TFItems.KNIGHTMETAL_LEGGINGS.unwrapKey().orElseThrow(),
			TFItems.ARCTIC_LEGGINGS.unwrapKey().orElseThrow(),
			TFItems.YETI_LEGGINGS.unwrapKey().orElseThrow(),
			TFItems.FIERY_LEGGINGS.unwrapKey().orElseThrow(),
			TFItems.NAGA_LEGGINGS.unwrapKey().orElseThrow(),
			TFItems.TRAVELLERS_WINGS.unwrapKey().orElseThrow(),
			TFItems.TRAVELLERS_BELT.unwrapKey().orElseThrow());

		this.tag(ItemTags.CHEST_ARMOR).add(
			TFItems.IRONWOOD_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.STEELEAF_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.KNIGHTMETAL_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.ARCTIC_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.YETI_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.FIERY_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.PHANTOM_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.NAGA_CHESTPLATE.unwrapKey().orElseThrow(),
			TFItems.TRAVELLERS_VEST.unwrapKey().orElseThrow(),
			TFItems.TRAVELLERS_GLOVES.unwrapKey().orElseThrow());

		this.tag(ItemTags.HEAD_ARMOR).add(
			TFItems.IRONWOOD_HELMET.unwrapKey().orElseThrow(),
			TFItems.STEELEAF_HELMET.unwrapKey().orElseThrow(),
			TFItems.KNIGHTMETAL_HELMET.unwrapKey().orElseThrow(),
			TFItems.ARCTIC_HELMET.unwrapKey().orElseThrow(),
			TFItems.YETI_HELMET.unwrapKey().orElseThrow(),
			TFItems.FIERY_HELMET.unwrapKey().orElseThrow(),
			TFItems.PHANTOM_HELMET.unwrapKey().orElseThrow(),
			TFItems.TRAVELLERS_GOGGLES.unwrapKey().orElseThrow());

		this.tag(ItemTags.SKULLS).add(
			TFItems.ZOMBIE_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.SKELETON_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.WITHER_SKELETON_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.CREEPER_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.PLAYER_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.PIGLIN_SKULL_CANDLE.unwrapKey().orElseThrow());

		this.tag(ItemTags.TRIMMABLE_ARMOR)
			.remove(TFItems.YETI_HELMET.unwrapKey().orElseThrow())
			.remove(TFItems.TRAVELLERS_GOGGLES.unwrapKey().orElseThrow())
			.remove(TFItems.TRAVELLERS_VEST.unwrapKey().orElseThrow())
			.remove(TFItems.TRAVELLERS_GLOVES.unwrapKey().orElseThrow())
			.remove(TFItems.TRAVELLERS_BELT.unwrapKey().orElseThrow())
			.remove(TFItems.TRAVELLERS_WINGS.unwrapKey().orElseThrow())
			.remove(TFItems.TRAVELLERS_BOOTS.unwrapKey().orElseThrow());

		this.tag(ItemTags.TRIM_MATERIALS).add(TFItems.IRONWOOD_INGOT.unwrapKey().orElseThrow(), TFItems.STEELEAF_INGOT.unwrapKey().orElseThrow(), TFItems.KNIGHTMETAL_INGOT.unwrapKey().orElseThrow(), TFItems.NAGA_SCALE.unwrapKey().orElseThrow(), TFItems.CARMINITE.unwrapKey().orElseThrow(), TFItems.FIERY_INGOT.unwrapKey().orElseThrow());

		this.tag(ItemTags.NOTE_BLOCK_TOP_INSTRUMENTS).add(
			TFItems.ZOMBIE_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.SKELETON_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.WITHER_SKELETON_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.CREEPER_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.PLAYER_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.PIGLIN_SKULL_CANDLE.unwrapKey().orElseThrow());

		this.tag(ItemTags.FIRE_ASPECT_ENCHANTABLE).remove(TFItems.FIERY_SWORD.unwrapKey().orElseThrow(), TFItems.ICE_SWORD.unwrapKey().orElseThrow());
		this.tag(ItemTags.MINING_ENCHANTABLE).add(TFItems.BLOCK_AND_CHAIN.unwrapKey().orElseThrow());
		this.tag(ItemTags.MINING_LOOT_ENCHANTABLE).add(TFItems.BLOCK_AND_CHAIN.unwrapKey().orElseThrow());
		this.tag(ItemTags.DURABILITY_ENCHANTABLE).add(
			TFItems.TRIPLE_BOW.unwrapKey().orElseThrow(),
			TFItems.SEEKER_BOW.unwrapKey().orElseThrow(),
			TFItems.ICE_BOW.unwrapKey().orElseThrow(),
			TFItems.ENDER_BOW.unwrapKey().orElseThrow(),
			TFItems.BLOCK_AND_CHAIN.unwrapKey().orElseThrow(),
			TFItems.KNIGHTMETAL_SHIELD.unwrapKey().orElseThrow(),
			TFItems.ORE_MAGNET.unwrapKey().orElseThrow(),
			TFItems.PEACOCK_FEATHER_FAN.unwrapKey().orElseThrow(),
			TFItems.CRUMBLE_HORN.unwrapKey().orElseThrow());

		this.tag(ItemTags.BOW_ENCHANTABLE).add(TFItems.TRIPLE_BOW.unwrapKey().orElseThrow(), TFItems.SEEKER_BOW.unwrapKey().orElseThrow(), TFItems.ICE_BOW.unwrapKey().orElseThrow(), TFItems.ENDER_BOW.unwrapKey().orElseThrow());
		this.tag(ItemTags.EQUIPPABLE_ENCHANTABLE).remove(TFItems.PHANTOM_HELMET.unwrapKey().orElseThrow(), TFItems.PHANTOM_CHESTPLATE.unwrapKey().orElseThrow());
		this.tag(ItemTags.VANISHING_ENCHANTABLE).remove(TFItems.PHANTOM_HELMET.unwrapKey().orElseThrow(), TFItems.PHANTOM_CHESTPLATE.unwrapKey().orElseThrow());
		this.tag(ItemTags.CAULDRON_CAN_REMOVE_DYE).add(TFItems.ARCTIC_HELMET.unwrapKey().orElseThrow(), TFItems.ARCTIC_CHESTPLATE.unwrapKey().orElseThrow(), TFItems.ARCTIC_LEGGINGS.unwrapKey().orElseThrow(), TFItems.ARCTIC_BOOTS.unwrapKey().orElseThrow());
		this.tag(ItemTags.MEAT).add(
			TFItems.RAW_VENISON.unwrapKey().orElseThrow(),
			TFItems.COOKED_VENISON.unwrapKey().orElseThrow(),
			TFItems.RAW_MEEF.unwrapKey().orElseThrow(),
			TFItems.COOKED_MEEF.unwrapKey().orElseThrow(),
			TFItems.MEEF_STROGANOFF.unwrapKey().orElseThrow(),
			TFItems.EXPERIMENT_115.unwrapKey().orElseThrow(),
			TFItems.HYDRA_CHOP.unwrapKey().orElseThrow(),
			TFItems.MONSTER_JERKY.unwrapKey().orElseThrow(),
			TFItems.BEEF_JERKY.unwrapKey().orElseThrow(),
			TFItems.PORK_JERKY.unwrapKey().orElseThrow(),
			TFItems.CHICKEN_JERKY.unwrapKey().orElseThrow(),
			TFItems.RABBIT_JERKY.unwrapKey().orElseThrow(),
			TFItems.MUTTON_JERKY.unwrapKey().orElseThrow(),
			TFItems.VENISON_JERKY.unwrapKey().orElseThrow(),
			TFItems.MEEF_JERKY.unwrapKey().orElseThrow(),
			TFItems.COD_JERKY.unwrapKey().orElseThrow(),
			TFItems.SALMON_JERKY.unwrapKey().orElseThrow(),
			TFItems.TROPICAL_FISH_JERKY.unwrapKey().orElseThrow(),
			TFItems.FUGU_JERKY.unwrapKey().orElseThrow()
		);
		this.tag(ItemTags.LOOM_PATTERNS).add(
			TFItems.NAGA_BANNER_PATTERN.unwrapKey().orElseThrow(),
			TFItems.LICH_BANNER_PATTERN.unwrapKey().orElseThrow(),
			TFItems.MINOSHROOM_BANNER_PATTERN.unwrapKey().orElseThrow(),
			TFItems.HYDRA_BANNER_PATTERN.unwrapKey().orElseThrow(),
			TFItems.KNIGHT_PHANTOM_BANNER_PATTERN.unwrapKey().orElseThrow(),
			TFItems.UR_GHAST_BANNER_PATTERN.unwrapKey().orElseThrow(),
			TFItems.ALPHA_YETI_BANNER_PATTERN.unwrapKey().orElseThrow(),
			TFItems.SNOW_QUEEN_BANNER_PATTERN.unwrapKey().orElseThrow(),
			TFItems.QUEST_RAM_BANNER_PATTERN.unwrapKey().orElseThrow());

		this.tag(ConventionalItemTags.FEATHERS).add(TFItems.RAVEN_FEATHER.unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.FOODS).addTag(TFItemTags.FOODS_JERKY).add(TFItems.GELATINOUS_SLIME_DROP.unwrapKey().orElseThrow(), TFItems.GELATINOUS_MAZE_SLIME_DROP.unwrapKey().orElseThrow(), TFItems.BERRY_MEDLEY.unwrapKey().orElseThrow(), TFItems.MAZE_WAFER.unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.BERRY_FOODS).add(
			TFItems.TORCHBERRIES.unwrapKey().orElseThrow(),
			TFItems.RASPBERRY.unwrapKey().orElseThrow(),
			TFItems.BLACKBERRY.unwrapKey().orElseThrow(),
			TFItems.BLUEBERRY.unwrapKey().orElseThrow(),
			TFItems.MALOBERRY.unwrapKey().orElseThrow(),
			TFItems.DUSKBERRY.unwrapKey().orElseThrow(),
			TFItems.SKYBERRY.unwrapKey().orElseThrow(),
			TFItems.BLIGHTBERRY.unwrapKey().orElseThrow(),
			TFItems.STINGBERRY.unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.RAW_MEAT_FOODS).add(TFItems.RAW_VENISON.unwrapKey().orElseThrow(), TFItems.RAW_MEEF.unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.COOKED_MEAT_FOODS).add(TFItems.COOKED_VENISON.unwrapKey().orElseThrow(), TFItems.COOKED_MEEF.unwrapKey().orElseThrow(), TFItems.HYDRA_CHOP.unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.SOUP_FOODS).add(TFItems.MEEF_STROGANOFF.unwrapKey().orElseThrow(), TFItems.MOSS_SOUP.unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.EDIBLE_WHEN_PLACED_FOODS).add(TFItems.EXPERIMENT_115.unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.GEMS).addTag(TFItemTags.CARMINITE_GEMS);
		this.tag(ConventionalItemTags.INGOTS)
			.addTag(TFItemTags.IRONWOOD_INGOTS)
			.addTag(TFItemTags.FIERY_INGOTS)
			.addTag(TFItemTags.KNIGHTMETAL_INGOTS)
			.addTag(TFItemTags.STEELEAF_INGOTS);

		this.tag(ConventionalItemTags.MUSHROOMS).add(TFBlocks.MUSHGLOOM.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.MUSIC_DISCS).add(
			TFItems.MUSIC_DISC_RADIANCE.unwrapKey().orElseThrow(),
			TFItems.MUSIC_DISC_STEPS.unwrapKey().orElseThrow(),
			TFItems.MUSIC_DISC_SUPERSTITIOUS.unwrapKey().orElseThrow(),
			TFItems.MUSIC_DISC_HOME.unwrapKey().orElseThrow(),
			TFItems.MUSIC_DISC_WAYFARER.unwrapKey().orElseThrow(),
			TFItems.MUSIC_DISC_FINDINGS.unwrapKey().orElseThrow(),
			TFItems.MUSIC_DISC_MAKER.unwrapKey().orElseThrow(),
			TFItems.MUSIC_DISC_THREAD.unwrapKey().orElseThrow(),
			TFItems.MUSIC_DISC_MOTION.unwrapKey().orElseThrow()
		);
		this.tag(ConventionalItemTags.RAW_MATERIALS).addTag(TFItemTags.RAW_MATERIALS_IRONWOOD).addTag(TFItemTags.RAW_MATERIALS_KNIGHTMETAL);
		this.tag(ConventionalItemTags.RANGED_WEAPON_TOOLS).add(TFItems.BLOCK_AND_CHAIN.unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.SLIME_BALLS).add(TFItems.MAZE_SLIME_BALL.unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.SHIELD_TOOLS).add(TFItems.KNIGHTMETAL_SHIELD.unwrapKey().orElseThrow());
		this.tag(ConventionalItemTags.BOW_TOOLS).add(TFItems.TRIPLE_BOW.unwrapKey().orElseThrow(), TFItems.SEEKER_BOW.unwrapKey().orElseThrow(), TFItems.ICE_BOW.unwrapKey().orElseThrow(), TFItems.ENDER_BOW.unwrapKey().orElseThrow());

		this.tag(TFItemTags.PAPER).add(ItemIds.PAPER);
		this.tag(TFItemTags.FIERY_VIAL).add(TFItems.FIERY_BLOOD.unwrapKey().orElseThrow(), TFItems.FIERY_TEARS.unwrapKey().orElseThrow());
		this.tag(TFItemTags.ARCTIC_FUR).add(TFItems.ARCTIC_FUR.unwrapKey().orElseThrow());
		this.tag(TFItemTags.CARMINITE_GEMS).add(TFItems.CARMINITE.unwrapKey().orElseThrow());
		this.tag(TFItemTags.FIERY_INGOTS).add(TFItems.FIERY_INGOT.unwrapKey().orElseThrow());
		this.tag(TFItemTags.IRONWOOD_INGOTS).add(TFItems.IRONWOOD_INGOT.unwrapKey().orElseThrow());
		this.tag(TFItemTags.KNIGHTMETAL_INGOTS).add(TFItems.KNIGHTMETAL_INGOT.unwrapKey().orElseThrow());
		this.tag(TFItemTags.STEELEAF_INGOTS).add(TFItems.STEELEAF_INGOT.unwrapKey().orElseThrow());
		this.tag(TFItemTags.WROUGHT_IRON_INGOTS).add(TFItems.WROUGHT_IRON_BAR.unwrapKey().orElseThrow());
		this.tag(TFItemTags.RAW_MATERIALS_IRONWOOD).add(TFItems.RAW_IRONWOOD.unwrapKey().orElseThrow());
		this.tag(TFItemTags.RAW_MATERIALS_KNIGHTMETAL).add(TFItems.ARMOR_SHARD_CLUSTER.unwrapKey().orElseThrow());
		this.tag(TFItemTags.PORTAL_ACTIVATOR).forceAddTag(ConventionalItemTags.DIAMOND_GEMS);
		this.tag(TFItemTags.WIP).add(
			TFBlocks.AURORALIZED_GLASS.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFItems.QUEST_RAM_BANNER_PATTERN.unwrapKey().orElseThrow(),
			TFBlocks.FINAL_BOSS_BOSS_SPAWNER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFItems.CUBE_TALISMAN.unwrapKey().orElseThrow(),
			TFItems.CUBE_OF_ANNIHILATION.unwrapKey().orElseThrow(),
			TFBlocks.CINDER_FURNACE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.CINDER_LOG.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.CINDER_WOOD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.SLIDER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.BRAZIER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow()
		);

		this.tag(TFItemTags.KOBOLD_PACIFICATION_BREADS).add(ItemIds.BREAD);
		this.tag(TFItemTags.BOAR_TEMPT_ITEMS).forceAddTag(ConventionalItemTags.CARROT_CROPS).forceAddTag(ConventionalItemTags.POTATO_CROPS).forceAddTag(ConventionalItemTags.BEETROOT_CROPS);
		this.tag(TFItemTags.DEER_TEMPT_ITEMS).forceAddTag(ConventionalItemTags.WHEAT_CROPS).add(ItemIds.APPLE).add(TFItems.SHIKA_SENBEI.unwrapKey().orElseThrow());
		this.tag(TFItemTags.DWARF_RABBIT_TEMPT_ITEMS).forceAddTag(ConventionalItemTags.CARROT_CROPS).add(ItemIds.GOLDEN_CARROT).add(BlockItemIds.DANDELION.item());
		this.tag(TFItemTags.PENGUIN_TEMPT_ITEMS).forceAddTag(ItemTags.FISHES);
		this.tag(TFItemTags.RAVEN_TEMPT_ITEMS).forceAddTag(ConventionalItemTags.SEEDS);
		this.tag(TFItemTags.SQUIRREL_TEMPT_ITEMS).forceAddTag(ConventionalItemTags.SEEDS);
		this.tag(TFItemTags.TINY_BIRD_TEMPT_ITEMS).forceAddTag(ConventionalItemTags.SEEDS);
		this.tag(TFItemTags.BANNED_UNCRAFTING_INGREDIENTS).add(
			TFBlocks.INFESTED_TOWERWOOD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_OAK_SAPLING.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.TIME_SAPLING.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_SAPLING.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.MINING_SAPLING.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.SORTING_SAPLING.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFItems.TRANSFORMATION_POWDER.unwrapKey().orElseThrow());

		this.tag(TFItemTags.BANNED_UNCRAFTABLES).add(TFBlocks.GIANT_LOG.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow());
		this.tag(TFItemTags.UNCRAFTING_IGNORES_COST).forceAddTag(ConventionalItemTags.WOODEN_RODS);
		this.tag(TFItemTags.KEPT_ON_DEATH).add(TFItems.TOWER_KEY.unwrapKey().orElseThrow(), TFItems.PHANTOM_HELMET.unwrapKey().orElseThrow(), TFItems.PHANTOM_CHESTPLATE.unwrapKey().orElseThrow());
		this.tag(TFItemTags.SCEPTERS).add(TFItems.TWILIGHT_SCEPTER.unwrapKey().orElseThrow(), TFItems.LIFEDRAIN_SCEPTER.unwrapKey().orElseThrow(), TFItems.ZOMBIE_SCEPTER.unwrapKey().orElseThrow(), TFItems.FORTIFICATION_SCEPTER.unwrapKey().orElseThrow());
		this.tag(TFItemTags.SCEPTER_MAX_REPAIR_ITEMS).add(TFItems.EXANIMATE_ESSENCE.unwrapKey().orElseThrow());
		this.tag(TFItemTags.MOONWORM_QUEEN_REPAIR_ITEMS).add(TFItems.TORCHBERRIES.unwrapKey().orElseThrow());
		this.tag(TFItemTags.KEEPSAKE_CASKET_REPAIR_ITEMS).add(TFItems.CHARM_OF_KEEPING_3.unwrapKey().orElseThrow());
		this.tag(TFItemTags.IMMUNE_TO_THORNS).add(TFBlocks.THORN_LEAVES.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.THORN_ROSE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow());
		this.tag(TFItemTags.TRAVELLERS_AGILE_RANGER_WHITELISTED).add(TFItems.MOONWORM_QUEEN.unwrapKey().orElseThrow());

		this.tag(TFItemTags.REPAIRS_IRONWOOD_ARMOR).add(TFItems.IRONWOOD_INGOT.unwrapKey().orElseThrow());
		this.tag(TFItemTags.REPAIRS_STEELEAF_ARMOR).add(TFItems.STEELEAF_INGOT.unwrapKey().orElseThrow());
		this.tag(TFItemTags.REPAIRS_NAGA_ARMOR).add(TFItems.NAGA_SCALE.unwrapKey().orElseThrow());
		this.tag(TFItemTags.REPAIRS_FIERY_ARMOR).add(TFItems.FIERY_INGOT.unwrapKey().orElseThrow());
		this.tag(TFItemTags.REPAIRS_KNIGHTMETAL_ARMOR).add(TFItems.KNIGHTMETAL_INGOT.unwrapKey().orElseThrow());
		this.tag(TFItemTags.REPAIRS_PHANTOM_ARMOR).add(TFItems.KNIGHTMETAL_INGOT.unwrapKey().orElseThrow());
		this.tag(TFItemTags.REPAIRS_ARCTIC_ARMOR).add(TFItems.ARCTIC_FUR.unwrapKey().orElseThrow());
		this.tag(TFItemTags.REPAIRS_YETI_ARMOR).add(TFItems.ALPHA_YETI_FUR.unwrapKey().orElseThrow());
		this.tag(TFItemTags.REPAIRS_TRAVELLERS_GEAR).add(TFItems.TANNED_LEATHER.unwrapKey().orElseThrow());
		this.tag(TFItemTags.REPAIRS_GLASS_TOOLS);

		this.tag(TFItemTags.REPAIRS_IRONWOOD_TOOLS).addTag(TFItemTags.IRONWOOD_INGOTS);
		this.tag(TFItemTags.REPAIRS_STEELEAF_TOOLS).addTag(TFItemTags.STEELEAF_INGOTS);
		this.tag(TFItemTags.REPAIRS_KNIGHTMETAL_TOOLS).addTag(TFItemTags.KNIGHTMETAL_INGOTS);
		this.tag(TFItemTags.REPAIRS_FIERY_TOOLS).addTag(TFItemTags.FIERY_INGOTS);
		this.tag(TFItemTags.REPAIRS_GIANT_TOOLS).add(TFBlocks.GIANT_COBBLESTONE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow());
		this.tag(TFItemTags.REPAIRS_ICE_TOOLS).add(BlockItemIds.ICE.item(), BlockItemIds.PACKED_ICE.item(), BlockItemIds.BLUE_ICE.item());
		this.tag(TFItemTags.BLOCK_AND_CHAIN_ENCHANTABLE).add(TFItems.BLOCK_AND_CHAIN.unwrapKey().orElseThrow());

		this.tag(TFItemTags.FOODS_JERKY).add(
			TFItems.MONSTER_JERKY.unwrapKey().orElseThrow(),
			TFItems.BEEF_JERKY.unwrapKey().orElseThrow(),
			TFItems.PORK_JERKY.unwrapKey().orElseThrow(),
			TFItems.CHICKEN_JERKY.unwrapKey().orElseThrow(),
			TFItems.RABBIT_JERKY.unwrapKey().orElseThrow(),
			TFItems.MUTTON_JERKY.unwrapKey().orElseThrow(),
			TFItems.VENISON_JERKY.unwrapKey().orElseThrow(),
			TFItems.MEEF_JERKY.unwrapKey().orElseThrow(),
			TFItems.COD_JERKY.unwrapKey().orElseThrow(),
			TFItems.SALMON_JERKY.unwrapKey().orElseThrow(),
			TFItems.TROPICAL_FISH_JERKY.unwrapKey().orElseThrow(),
			TFItems.FUGU_JERKY.unwrapKey().orElseThrow());

		this.tag(TFItemTags.MAZE_SLIME_BALLS).add(TFItems.MAZE_SLIME_BALL.unwrapKey().orElseThrow());
		this.tag(TFItemTags.RENDER_LOWER_ON_DRYING_RACK)
			.add(TFItems.GELATINOUS_SLIME_DROP.unwrapKey().orElseThrow(), TFItems.GELATINOUS_MAZE_SLIME_DROP.unwrapKey().orElseThrow())
			.add(TFItems.ZOMBIE_SKULL_CANDLE.unwrapKey().orElseThrow(), TFItems.SKELETON_SKULL_CANDLE.unwrapKey().orElseThrow(), TFItems.WITHER_SKELETON_SKULL_CANDLE.unwrapKey().orElseThrow(), TFItems.CREEPER_SKULL_CANDLE.unwrapKey().orElseThrow(), TFItems.PLAYER_SKULL_CANDLE.unwrapKey().orElseThrow(), TFItems.PIGLIN_SKULL_CANDLE.unwrapKey().orElseThrow())
			.add(BlockItemIds.POINTED_DRIPSTONE.item(), ItemIds.RECOVERY_COMPASS, ItemIds.CLOCK, ItemIds.SPYGLASS, ItemIds.TRIDENT)
			.forceAddTag(ItemTags.BANNERS)
			.forceAddTag(ConventionalItemTags.TOOLS)
			.removeTag(ConventionalItemTags.SHIELD_TOOLS);

		this.tag(TFItemTags.TROPHIES).add(
			TFItems.NAGA_TROPHY.unwrapKey().orElseThrow(), TFItems.LICH_TROPHY.unwrapKey().orElseThrow(),
			TFItems.MINOSHROOM_TROPHY.unwrapKey().orElseThrow(), TFItems.HYDRA_TROPHY.unwrapKey().orElseThrow(),
			TFItems.KNIGHT_PHANTOM_TROPHY.unwrapKey().orElseThrow(), TFItems.UR_GHAST_TROPHY.unwrapKey().orElseThrow(),
			TFItems.ALPHA_YETI_TROPHY.unwrapKey().orElseThrow(), TFItems.SNOW_QUEEN_TROPHY.unwrapKey().orElseThrow());

		this.tag(TFItemTags.EMPERORS_CLOTH_APPLICABLE).forceAddTag(ConventionalItemTags.ARMORS).add(ItemIds.ELYTRA);
	}

	@Override
	public String getName() {
		return "Twilight Forest Item Tags";
	}
}
