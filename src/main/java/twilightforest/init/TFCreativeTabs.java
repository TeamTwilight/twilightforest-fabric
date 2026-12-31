package twilightforest.init;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.Unit;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import twilightforest.TFCommon;
import twilightforest.TFRegistries;
import twilightforest.block.AbstractSkullCandleBlock;
import twilightforest.components.item.SkullCandles;
import twilightforest.config.ConfigProxy;
import twilightforest.entity.MagicPaintingVariant;
import twilightforest.fabric.util.RegistryUtil;

import java.util.Comparator;
import java.util.List;

public class TFCreativeTabs {

	public static final Holder<CreativeModeTab> BLOCKS = RegistryUtil.registerCreativeModeTab("blocks", FabricCreativeModeTab.builder()
		.title(Component.translatable("itemGroup.twilightforest.blocks"))
		.icon(() -> new ItemStack(TFBlocks.NAGA_COURTYARD_MINIATURE_STRUCTURE.value()))
		.displayItems((_, output) -> {
			output.accept(TFBlocks.TWILIGHT_OAK_LOG.value());
			output.accept(TFBlocks.TWILIGHT_OAK_WOOD.value());
			output.accept(TFItems.HOLLOW_TWILIGHT_OAK_LOG.value());
			output.accept(TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.value());
			output.accept(TFBlocks.STRIPPED_TWILIGHT_OAK_WOOD.value());
			output.accept(TFBlocks.TWILIGHT_OAK_PLANKS.value());
			output.accept(TFBlocks.TWILIGHT_OAK_STAIRS.value());
			output.accept(TFBlocks.TWILIGHT_OAK_SLAB.value());
			output.accept(TFBlocks.TWILIGHT_OAK_CHEST.value());
			output.accept(TFBlocks.TWILIGHT_OAK_TRAPPED_CHEST.value());
			output.accept(TFBlocks.TWILIGHT_OAK_FENCE.value());
			output.accept(TFBlocks.TWILIGHT_OAK_GATE.value());
			output.accept(TFBlocks.TWILIGHT_OAK_BANISTER.value());
			output.accept(TFBlocks.TWILIGHT_OAK_DRYING_RACK.value());
			output.accept(TFBlocks.TWILIGHT_OAK_DOOR.value());
			output.accept(TFBlocks.TWILIGHT_OAK_TRAPDOOR.value());
			output.accept(TFBlocks.TWILIGHT_OAK_PLATE.value());
			output.accept(TFBlocks.TWILIGHT_OAK_BUTTON.value());
			output.accept(TFBlocks.TWILIGHT_OAK_SIGN.value());
			output.accept(TFBlocks.TWILIGHT_OAK_HANGING_SIGN.value());
			output.accept(TFBlocks.TWILIGHT_OAK_LEAVES.value());
			output.accept(TFBlocks.TWILIGHT_OAK_SAPLING.value());

			output.accept(TFBlocks.CANOPY_LOG.value());
			output.accept(TFBlocks.CANOPY_WOOD.value());
			output.accept(TFItems.HOLLOW_CANOPY_LOG.value());
			output.accept(TFBlocks.STRIPPED_CANOPY_LOG.value());
			output.accept(TFBlocks.STRIPPED_CANOPY_WOOD.value());
			output.accept(TFBlocks.CANOPY_PLANKS.value());
			output.accept(TFBlocks.CANOPY_STAIRS.value());
			output.accept(TFBlocks.CANOPY_SLAB.value());
			output.accept(TFBlocks.CANOPY_CHEST.value());
			output.accept(TFBlocks.CANOPY_TRAPPED_CHEST.value());
			output.accept(TFBlocks.CANOPY_BOOKSHELF.value());
			output.accept(TFBlocks.CHISELED_CANOPY_BOOKSHELF.value());
			output.accept(TFBlocks.CANOPY_WINDOW.value());
			output.accept(TFBlocks.CANOPY_WINDOW_PANE.value());
			output.accept(TFBlocks.CANOPY_FENCE.value());
			output.accept(TFBlocks.CANOPY_GATE.value());
			output.accept(TFBlocks.CANOPY_BANISTER.value());
			output.accept(TFBlocks.CANOPY_DRYING_RACK.value());
			output.accept(TFBlocks.CANOPY_DOOR.value());
			output.accept(TFBlocks.CANOPY_TRAPDOOR.value());
			output.accept(TFBlocks.CANOPY_PLATE.value());
			output.accept(TFBlocks.CANOPY_BUTTON.value());
			output.accept(TFBlocks.CANOPY_SIGN.value());
			output.accept(TFBlocks.CANOPY_HANGING_SIGN.value());
			output.accept(TFBlocks.CANOPY_LEAVES.value());
			output.accept(TFBlocks.CANOPY_SAPLING.value());

			output.accept(TFBlocks.MANGROVE_LOG.value());
			output.accept(TFBlocks.MANGROVE_WOOD.value());
			output.accept(TFItems.HOLLOW_MANGROVE_LOG.value());
			output.accept(TFBlocks.STRIPPED_MANGROVE_LOG.value());
			output.accept(TFBlocks.STRIPPED_MANGROVE_WOOD.value());
			output.accept(TFBlocks.MANGROVE_ROOT.value());
			output.accept(TFBlocks.MANGROVE_PLANKS.value());
			output.accept(TFBlocks.MANGROVE_STAIRS.value());
			output.accept(TFBlocks.MANGROVE_SLAB.value());
			output.accept(TFBlocks.MANGROVE_CHEST.value());
			output.accept(TFBlocks.MANGROVE_TRAPPED_CHEST.value());
			output.accept(TFBlocks.MANGROVE_FENCE.value());
			output.accept(TFBlocks.MANGROVE_GATE.value());
			output.accept(TFBlocks.MANGROVE_BANISTER.value());
			output.accept(TFBlocks.MANGROVE_DRYING_RACK.value());
			output.accept(TFBlocks.MANGROVE_DOOR.value());
			output.accept(TFBlocks.MANGROVE_TRAPDOOR.value());
			output.accept(TFBlocks.MANGROVE_PLATE.value());
			output.accept(TFBlocks.MANGROVE_BUTTON.value());
			output.accept(TFBlocks.MANGROVE_SIGN.value());
			output.accept(TFBlocks.MANGROVE_HANGING_SIGN.value());
			output.accept(TFBlocks.MANGROVE_LEAVES.value());
			output.accept(TFBlocks.MANGROVE_SAPLING.value());

			output.accept(TFBlocks.DARK_LOG.value());
			output.accept(TFBlocks.DARK_WOOD.value());
			output.accept(TFItems.HOLLOW_DARK_LOG.value());
			output.accept(TFBlocks.STRIPPED_DARK_LOG.value());
			output.accept(TFBlocks.STRIPPED_DARK_WOOD.value());
			output.accept(TFBlocks.DARK_PLANKS.value());
			output.accept(TFBlocks.DARK_STAIRS.value());
			output.accept(TFBlocks.DARK_SLAB.value());
			output.accept(TFBlocks.DARK_CHEST.value());
			output.accept(TFBlocks.DARK_TRAPPED_CHEST.value());
			output.accept(TFBlocks.DARK_FENCE.value());
			output.accept(TFBlocks.DARK_GATE.value());
			output.accept(TFBlocks.DARK_BANISTER.value());
			output.accept(TFBlocks.DARK_DRYING_RACK.value());
			output.accept(TFBlocks.DARK_DOOR.value());
			output.accept(TFBlocks.DARK_TRAPDOOR.value());
			output.accept(TFBlocks.DARK_PLATE.value());
			output.accept(TFBlocks.DARK_BUTTON.value());
			output.accept(TFBlocks.DARK_SIGN.value());
			output.accept(TFBlocks.DARK_HANGING_SIGN.value());
			output.accept(TFBlocks.DARK_LEAVES.value());
			output.accept(TFBlocks.DARKWOOD_SAPLING.value());

			output.accept(TFBlocks.TIME_LOG.value());
			output.accept(TFBlocks.TIME_WOOD.value());
			output.accept(TFBlocks.TIME_LOG_CORE.value());
			output.accept(TFItems.HOLLOW_TIME_LOG.value());
			output.accept(TFBlocks.STRIPPED_TIME_LOG.value());
			output.accept(TFBlocks.STRIPPED_TIME_WOOD.value());
			output.accept(TFBlocks.TIME_PLANKS.value());
			output.accept(TFBlocks.TIME_STAIRS.value());
			output.accept(TFBlocks.TIME_SLAB.value());
			output.accept(TFBlocks.TIME_CHEST.value());
			output.accept(TFBlocks.TIME_TRAPPED_CHEST.value());
			output.accept(TFBlocks.TIME_FENCE.value());
			output.accept(TFBlocks.TIME_GATE.value());
			output.accept(TFBlocks.TIME_BANISTER.value());
			output.accept(TFBlocks.TIME_DRYING_RACK.value());
			output.accept(TFBlocks.TIME_DOOR.value());
			output.accept(TFBlocks.TIME_TRAPDOOR.value());
			output.accept(TFBlocks.TIME_PLATE.value());
			output.accept(TFBlocks.TIME_BUTTON.value());
			output.accept(TFBlocks.TIME_SIGN.value());
			output.accept(TFBlocks.TIME_HANGING_SIGN.value());
			output.accept(TFBlocks.TIME_LEAVES.value());
			output.accept(TFBlocks.TIME_SAPLING.value());

			output.accept(TFBlocks.TRANSFORMATION_LOG.value());
			output.accept(TFBlocks.TRANSFORMATION_WOOD.value());
			output.accept(TFBlocks.TRANSFORMATION_LOG_CORE.value());
			output.accept(TFItems.HOLLOW_TRANSFORMATION_LOG.value());
			output.accept(TFBlocks.STRIPPED_TRANSFORMATION_LOG.value());
			output.accept(TFBlocks.STRIPPED_TRANSFORMATION_WOOD.value());
			output.accept(TFBlocks.TRANSFORMATION_PLANKS.value());
			output.accept(TFBlocks.TRANSFORMATION_STAIRS.value());
			output.accept(TFBlocks.TRANSFORMATION_SLAB.value());
			output.accept(TFBlocks.TRANSFORMATION_CHEST.value());
			output.accept(TFBlocks.TRANSFORMATION_TRAPPED_CHEST.value());
			output.accept(TFBlocks.TRANSFORMATION_FENCE.value());
			output.accept(TFBlocks.TRANSFORMATION_GATE.value());
			output.accept(TFBlocks.TRANSFORMATION_BANISTER.value());
			output.accept(TFBlocks.TRANSFORMATION_DRYING_RACK.value());
			output.accept(TFBlocks.TRANSFORMATION_DOOR.value());
			output.accept(TFBlocks.TRANSFORMATION_TRAPDOOR.value());
			output.accept(TFBlocks.TRANSFORMATION_PLATE.value());
			output.accept(TFBlocks.TRANSFORMATION_BUTTON.value());
			output.accept(TFBlocks.TRANSFORMATION_SIGN.value());
			output.accept(TFBlocks.TRANSFORMATION_HANGING_SIGN.value());
			output.accept(TFBlocks.TRANSFORMATION_LEAVES.value());
			output.accept(TFBlocks.TRANSFORMATION_SAPLING.value());

			output.accept(TFBlocks.MINING_LOG.value());
			output.accept(TFBlocks.MINING_WOOD.value());
			output.accept(TFBlocks.MINING_LOG_CORE.value());
			output.accept(TFItems.HOLLOW_MINING_LOG.value());
			output.accept(TFBlocks.STRIPPED_MINING_LOG.value());
			output.accept(TFBlocks.STRIPPED_MINING_WOOD.value());
			output.accept(TFBlocks.MINING_PLANKS.value());
			output.accept(TFBlocks.MINING_STAIRS.value());
			output.accept(TFBlocks.MINING_SLAB.value());
			output.accept(TFBlocks.MINING_CHEST.value());
			output.accept(TFBlocks.MINING_TRAPPED_CHEST.value());
			output.accept(TFBlocks.MINING_FENCE.value());
			output.accept(TFBlocks.MINING_GATE.value());
			output.accept(TFBlocks.MINING_BANISTER.value());
			output.accept(TFBlocks.MINING_DRYING_RACK.value());
			output.accept(TFBlocks.MINING_DOOR.value());
			output.accept(TFBlocks.MINING_TRAPDOOR.value());
			output.accept(TFBlocks.MINING_PLATE.value());
			output.accept(TFBlocks.MINING_BUTTON.value());
			output.accept(TFBlocks.MINING_SIGN.value());
			output.accept(TFBlocks.MINING_HANGING_SIGN.value());
			output.accept(TFBlocks.MINING_LEAVES.value());
			output.accept(TFBlocks.MINING_SAPLING.value());

			output.accept(TFBlocks.SORTING_LOG.value());
			output.accept(TFBlocks.SORTING_WOOD.value());
			output.accept(TFBlocks.SORTING_LOG_CORE.value());
			output.accept(TFItems.HOLLOW_SORTING_LOG.value());
			output.accept(TFBlocks.STRIPPED_SORTING_LOG.value());
			output.accept(TFBlocks.STRIPPED_SORTING_WOOD.value());
			output.accept(TFBlocks.SORTING_PLANKS.value());
			output.accept(TFBlocks.SORTING_STAIRS.value());
			output.accept(TFBlocks.SORTING_SLAB.value());
			output.accept(TFBlocks.SORTING_CHEST.value());
			output.accept(TFBlocks.SORTING_TRAPPED_CHEST.value());
			output.accept(TFBlocks.SORTING_FENCE.value());
			output.accept(TFBlocks.SORTING_GATE.value());
			output.accept(TFBlocks.SORTING_BANISTER.value());
			output.accept(TFBlocks.SORTING_DRYING_RACK.value());
			output.accept(TFBlocks.SORTING_DOOR.value());
			output.accept(TFBlocks.SORTING_TRAPDOOR.value());
			output.accept(TFBlocks.SORTING_PLATE.value());
			output.accept(TFBlocks.SORTING_BUTTON.value());
			output.accept(TFBlocks.SORTING_SIGN.value());
			output.accept(TFBlocks.SORTING_HANGING_SIGN.value());
			output.accept(TFBlocks.SORTING_LEAVES.value());
			output.accept(TFBlocks.SORTING_SAPLING.value());

			output.accept(TFBlocks.ROOT_BLOCK.value());
			output.accept(TFBlocks.LIVEROOT_BLOCK.value());
			output.accept(TFBlocks.HOLLOW_OAK_SAPLING.value());
			output.accept(TFBlocks.RAINBOW_OAK_LEAVES.value());
			output.accept(TFBlocks.RAINBOW_OAK_SAPLING.value());

			output.accept(TFBlocks.MOSS_PATCH.value());
			output.accept(TFBlocks.MAYAPPLE.value());
			output.accept(TFBlocks.CLOVER_PATCH.value());
			output.accept(TFBlocks.FIDDLEHEAD.value());
			output.accept(TFBlocks.MUSHGLOOM.value());
			output.accept(TFBlocks.TORCHBERRY_PLANT.value());
			output.accept(TFItems.FALLEN_LEAVES.value());
			output.accept(TFBlocks.ROOT_STRAND.value());
			output.accept(TFBlocks.HEDGE.value());
			output.accept(TFBlocks.IRON_OREBERRY_BUSH.value());
			output.accept(TFBlocks.GOLD_OREBERRY_BUSH.value());
			output.accept(TFBlocks.COPPER_OREBERRY_BUSH.value());
			output.accept(TFBlocks.ESSENCE_OREBERRY_BUSH.value());
			output.accept(TFBlocks.RASPBERRY_BUSH.value());
			output.accept(TFBlocks.BLUEBERRY_BUSH.value());
			output.accept(TFBlocks.BLACKBERRY_BUSH.value());
			output.accept(TFBlocks.MALOBERRY_BUSH.value());
			output.accept(TFBlocks.BLIGHTBERRY_BUSH.value());
			output.accept(TFBlocks.DUSKBERRY_BUSH.value());
			output.accept(TFBlocks.SKYBERRY_BUSH.value());
			output.accept(TFBlocks.STINGBERRY_BUSH.value());
			output.accept(TFItems.MASON_JAR.value().getDefaultInstance());
			output.accept(TFItems.FIREFLY_JAR.value().getDefaultInstance());
			output.accept(TFItems.CICADA_JAR.value().getDefaultInstance());
			output.accept(TFBlocks.FIREFLY_SPAWNER.value());
			output.accept(TFBlocks.FIREFLY.value());
			output.accept(TFBlocks.CICADA.value());
			output.accept(TFBlocks.MOONWORM.value());

			output.accept(TFItems.NAGA_TROPHY.value());
			output.accept(TFItems.LICH_TROPHY.value());
			output.accept(TFItems.MINOSHROOM_TROPHY.value());
			output.accept(TFItems.HYDRA_TROPHY.value());
			output.accept(TFItems.KNIGHT_PHANTOM_TROPHY.value());
			output.accept(TFItems.UR_GHAST_TROPHY.value());
			output.accept(TFItems.ALPHA_YETI_TROPHY.value());
			output.accept(TFItems.SNOW_QUEEN_TROPHY.value());
			output.accept(TFItems.QUEST_RAM_TROPHY.value());

			output.accept(TFBlocks.NAGA_BOSS_SPAWNER.value());
			output.accept(TFBlocks.LICH_BOSS_SPAWNER.value());
			output.accept(TFBlocks.MINOSHROOM_BOSS_SPAWNER.value());
			output.accept(TFBlocks.HYDRA_BOSS_SPAWNER.value());
			output.accept(TFBlocks.KNIGHT_PHANTOM_BOSS_SPAWNER.value());
			output.accept(TFBlocks.UR_GHAST_BOSS_SPAWNER.value());
			output.accept(TFBlocks.ALPHA_YETI_BOSS_SPAWNER.value());
			output.accept(TFBlocks.SNOW_QUEEN_BOSS_SPAWNER.value());
			output.accept(TFBlocks.SINISTER_SPAWNER.value());

			output.accept(TFBlocks.ETCHED_NAGASTONE.value());
			output.accept(TFBlocks.CRACKED_ETCHED_NAGASTONE.value());
			output.accept(TFBlocks.MOSSY_ETCHED_NAGASTONE.value());
			output.accept(TFBlocks.NAGASTONE_PILLAR.value());
			output.accept(TFBlocks.CRACKED_NAGASTONE_PILLAR.value());
			output.accept(TFBlocks.MOSSY_NAGASTONE_PILLAR.value());
			output.accept(TFBlocks.NAGASTONE_STAIRS_LEFT.value());
			output.accept(TFBlocks.CRACKED_NAGASTONE_STAIRS_LEFT.value());
			output.accept(TFBlocks.MOSSY_NAGASTONE_STAIRS_LEFT.value());
			output.accept(TFBlocks.NAGASTONE_STAIRS_RIGHT.value());
			output.accept(TFBlocks.CRACKED_NAGASTONE_STAIRS_RIGHT.value());
			output.accept(TFBlocks.MOSSY_NAGASTONE_STAIRS_RIGHT.value());
			output.accept(TFBlocks.NAGASTONE_HEAD.value());
			output.accept(TFBlocks.NAGASTONE.value());

			output.accept(TFBlocks.SPIRAL_BRICKS.value());
			output.accept(TFBlocks.BOLD_STONE_PILLAR.value());
			output.accept(TFBlocks.TWISTED_STONE.value());
			output.accept(TFBlocks.TWISTED_STONE_PILLAR.value());
			output.accept(TFBlocks.TERRORCOTTA_LINES.value());
			output.accept(TFBlocks.TERRORCOTTA_CURVES.value());
			output.accept(TFBlocks.TERRORCOTTA_ARCS.value());
			createDefaultSkullCandle(output, TFItems.SKELETON_SKULL_CANDLE.value());
			createDefaultSkullCandle(output, TFItems.WITHER_SKELETON_SKULL_CANDLE.value());
			createDefaultSkullCandle(output, TFItems.PLAYER_SKULL_CANDLE.value());
			createDefaultSkullCandle(output, TFItems.ZOMBIE_SKULL_CANDLE.value());
			createDefaultSkullCandle(output, TFItems.CREEPER_SKULL_CANDLE.value());
			createDefaultSkullCandle(output, TFItems.PIGLIN_SKULL_CANDLE.value());
			createCaskets(output);
			output.accept(TFBlocks.SKULL_CHEST.value());
			output.accept(TFBlocks.WROUGHT_IRON_FENCE.value());
			output.accept(TFBlocks.CANDELABRA.value());
			output.accept(TFBlocks.CORONATION_CARPET.value());

			output.accept(TFItems.HUGE_WATER_LILY.value());
			output.accept(TFItems.HUGE_LILY_PAD.value());

			output.accept(TFBlocks.MAZE_SLIME_BLOCK.value());
			output.accept(TFBlocks.MAZESTONE.value());
			output.accept(TFBlocks.MAZESTONE_BRICK.value());
			output.accept(TFBlocks.CRACKED_MAZESTONE.value());
			output.accept(TFBlocks.MOSSY_MAZESTONE.value());
			output.accept(TFBlocks.DECORATIVE_MAZESTONE.value());
			output.accept(TFBlocks.CUT_MAZESTONE.value());
			output.accept(TFBlocks.MAZESTONE_MOSAIC.value());
			output.accept(TFBlocks.MAZESTONE_BORDER.value());

			output.accept(TFBlocks.SMOKER.value());
			output.accept(TFBlocks.FIRE_JET.value());

			output.accept(TFBlocks.UNDERBRICK.value());
			output.accept(TFBlocks.CRACKED_UNDERBRICK.value());
			output.accept(TFBlocks.MOSSY_UNDERBRICK.value());
			output.accept(TFBlocks.UNDERBRICK_FLOOR.value());
			output.accept(TFBlocks.STRONGHOLD_SHIELD.value());
			output.accept(TFBlocks.TROPHY_PEDESTAL.value());

			output.accept(TFBlocks.TOWERWOOD.value());
			output.accept(TFBlocks.CRACKED_TOWERWOOD.value());
			output.accept(TFBlocks.MOSSY_TOWERWOOD.value());
			output.accept(TFBlocks.INFESTED_TOWERWOOD.value());
			output.accept(TFBlocks.ENCASED_TOWERWOOD.value());
			output.accept(TFBlocks.ENCASED_SMOKER.value());
			output.accept(TFBlocks.ENCASED_FIRE_JET.value());
			output.accept(TFBlocks.GHAST_TRAP.value());
			output.accept(TFBlocks.VANISHING_BLOCK.value());
			output.accept(TFBlocks.REAPPEARING_BLOCK.value());
			output.accept(TFBlocks.LOCKED_VANISHING_BLOCK.value());
			output.accept(TFBlocks.CARMINITE_BUILDER.value());
			output.accept(TFBlocks.ANTIBUILDER.value());
			output.accept(TFBlocks.CARMINITE_REACTOR.value());

			output.accept(TFBlocks.AURORA_BLOCK.value());
			output.accept(TFBlocks.AURORA_PILLAR.value());
			output.accept(TFBlocks.AURORA_SLAB.value());

			output.accept(TFBlocks.UBEROUS_SOIL.value());
			output.accept(TFBlocks.HUGE_STALK.value());
			output.accept(TFBlocks.BEANSTALK_LEAVES.value());
			output.accept(TFBlocks.TROLLSTEINN.value());
			output.accept(TFBlocks.TROLLVIDR.value());
			output.accept(TFBlocks.UNRIPE_TROLLBER.value());
			output.accept(TFBlocks.TROLLBER.value());
			output.accept(TFBlocks.HUGE_MUSHGLOOM.value());
			output.accept(TFBlocks.HUGE_MUSHGLOOM_STEM.value());
			output.accept(TFBlocks.WISPY_CLOUD.value());
			output.accept(TFBlocks.FLUFFY_CLOUD.value());
			output.accept(TFBlocks.RAINY_CLOUD.value());
			output.accept(TFBlocks.SNOWY_CLOUD.value());
			output.accept(TFBlocks.GIANT_COBBLESTONE.value());
			output.accept(TFBlocks.GIANT_LOG.value());
			output.accept(TFBlocks.GIANT_LEAVES.value());
			output.accept(TFBlocks.GIANT_OBSIDIAN.value());

			output.accept(TFBlocks.BROWN_THORNS.value());
			output.accept(TFBlocks.GREEN_THORNS.value());
			output.accept(TFBlocks.BURNT_THORNS.value());
			output.accept(TFBlocks.THORN_ROSE.value());
			output.accept(TFBlocks.THORN_LEAVES.value());
			output.accept(TFBlocks.DEADROCK.value());
			output.accept(TFBlocks.CRACKED_DEADROCK.value());
			output.accept(TFBlocks.WEATHERED_DEADROCK.value());

			output.accept(TFBlocks.CASTLE_BRICK.value());
			output.accept(TFBlocks.WORN_CASTLE_BRICK.value());
			output.accept(TFBlocks.CRACKED_CASTLE_BRICK.value());
			output.accept(TFBlocks.MOSSY_CASTLE_BRICK.value());
			output.accept(TFBlocks.THICK_CASTLE_BRICK.value());
			output.accept(TFBlocks.CASTLE_ROOF_TILE.value());
			output.accept(TFBlocks.ENCASED_CASTLE_BRICK_PILLAR.value());
			output.accept(TFBlocks.ENCASED_CASTLE_BRICK_TILE.value());
			output.accept(TFBlocks.BOLD_CASTLE_BRICK_PILLAR.value());
			output.accept(TFBlocks.BOLD_CASTLE_BRICK_TILE.value());
			output.accept(TFBlocks.CASTLE_BRICK_STAIRS.value());
			output.accept(TFBlocks.WORN_CASTLE_BRICK_STAIRS.value());
			output.accept(TFBlocks.CRACKED_CASTLE_BRICK_STAIRS.value());
			output.accept(TFBlocks.MOSSY_CASTLE_BRICK_STAIRS.value());
			output.accept(TFBlocks.ENCASED_CASTLE_BRICK_STAIRS.value());
			output.accept(TFBlocks.BOLD_CASTLE_BRICK_STAIRS.value());
			output.accept(TFBlocks.PINK_CASTLE_RUNE_BRICK.value());
			output.accept(TFBlocks.YELLOW_CASTLE_RUNE_BRICK.value());
			output.accept(TFBlocks.BLUE_CASTLE_RUNE_BRICK.value());
			output.accept(TFBlocks.VIOLET_CASTLE_RUNE_BRICK.value());
			output.accept(TFBlocks.PINK_CASTLE_DOOR.value());
			output.accept(TFBlocks.YELLOW_CASTLE_DOOR.value());
			output.accept(TFBlocks.BLUE_CASTLE_DOOR.value());
			output.accept(TFBlocks.VIOLET_CASTLE_DOOR.value());
			output.accept(TFBlocks.PINK_FORCE_FIELD.value());
			output.accept(TFBlocks.ORANGE_FORCE_FIELD.value());
			output.accept(TFBlocks.GREEN_FORCE_FIELD.value());
			output.accept(TFBlocks.BLUE_FORCE_FIELD.value());
			output.accept(TFBlocks.VIOLET_FORCE_FIELD.value());

			output.accept(TFBlocks.UNCRAFTING_TABLE.value());
			output.accept(TFBlocks.IRON_LADDER.value());
			output.accept(TFBlocks.ROPE.value());
			output.accept(TFBlocks.IRONWOOD_BLOCK.value());
			output.accept(TFBlocks.STEELEAF_BLOCK.value());
			output.accept(TFBlocks.FIERY_BLOCK.value());
			output.accept(TFBlocks.KNIGHTMETAL_BLOCK.value());
			output.accept(TFBlocks.CARMINITE_BLOCK.value());
			output.accept(TFBlocks.ARCTIC_FUR_BLOCK.value());
		}).build());

	public static final Holder<CreativeModeTab> ITEMS = RegistryUtil.registerCreativeModeTab("items", FabricCreativeModeTab.builder()
		.title(Component.translatable("itemGroup.twilightforest.items"))
		.icon(() -> new ItemStack(TFBlocks.TWILIGHT_PORTAL_MINIATURE_STRUCTURE.value()))
		.displayItems((_, output) -> {
			output.accept(TFItems.MAGIC_MAP.value());
			output.accept(TFItems.MAZE_MAP.value());
			output.accept(TFItems.ORE_MAP.value());
			output.accept(TFItems.RAVEN_FEATHER.value());
			output.accept(TFItems.MAGIC_MAP_FOCUS.value());
			output.accept(TFItems.MAZE_MAP_FOCUS.value());
			output.accept(TFItems.CHARM_OF_LIFE_1.value());
			output.accept(TFItems.CHARM_OF_LIFE_2.value());
			output.accept(TFItems.CHARM_OF_KEEPING_1.value());
			output.accept(TFItems.CHARM_OF_KEEPING_2.value());
			output.accept(TFItems.CHARM_OF_KEEPING_3.value());
			output.accept(TFItems.TRANSFORMATION_POWDER.value());
			output.accept(TFItems.LIVEROOT.value());
			output.accept(TFItems.RAW_IRONWOOD.value());
			output.accept(TFItems.IRONWOOD_INGOT.value());
			output.accept(TFItems.STEELEAF_INGOT.value());
			output.accept(TFItems.MAZE_SLIME_BALL.value());
			output.accept(TFItems.NAGA_SCALE.value());
			output.accept(TFItems.WROUGHT_IRON_BAR.value());
			output.accept(TFItems.ARMOR_SHARD.value());
			output.accept(TFItems.ARMOR_SHARD_CLUSTER.value());
			output.accept(TFItems.KNIGHTMETAL_INGOT.value());
			output.accept(TFItems.KNIGHTMETAL_RING.value());
			output.accept(TFItems.TANNIN.value());
			output.accept(TFItems.TREATED_LEATHER.value());
			output.accept(TFItems.TANNED_LEATHER.value());
			output.accept(TFItems.FIERY_BLOOD.value());
			output.accept(TFItems.FIERY_TEARS.value());
			output.accept(TFItems.FIERY_INGOT.value());
			output.accept(TFItems.ARCTIC_FUR.value());
			output.accept(TFItems.ALPHA_YETI_FUR.value());
			output.accept(TFItems.BRITTLE_FLASK.value());
			output.accept(TFItems.GREATER_FLASK.value());
			output.accept(TFItems.EXANIMATE_ESSENCE.value());
			output.accept(TFItems.CROWN_SPLINTER.value());
			output.accept(TFBlocks.RED_THREAD.value());
			output.accept(TFItems.BORER_ESSENCE.value());
			output.accept(TFItems.CARMINITE.value());
			output.accept(TFItems.TOWER_KEY.value());
			output.accept(TFItems.MAGIC_BEANS.value());
			output.accept(TFItems.IRON_BERRY.value());
			output.accept(TFItems.GOLD_BERRY.value());
			output.accept(TFItems.COPPER_BERRY.value());
			output.accept(TFItems.ESSENCE_BERRY.value());
			output.accept(TFItems.MUSIC_DISC_THREAD.value());
			output.accept(TFItems.MUSIC_DISC_FINDINGS.value());
			output.accept(TFItems.MUSIC_DISC_RADIANCE.value());
			output.accept(TFItems.MUSIC_DISC_STEPS.value());
			output.accept(TFItems.MUSIC_DISC_MOTION.value());
			output.accept(TFItems.MUSIC_DISC_WAYFARER.value());
			output.accept(TFItems.MUSIC_DISC_HOME.value());
			output.accept(TFItems.MUSIC_DISC_MAKER.value());
			output.accept(TFItems.MUSIC_DISC_SUPERSTITIOUS.value());
			output.accept(TFItems.NAGA_BANNER_PATTERN.value());
			output.accept(TFItems.LICH_BANNER_PATTERN.value());
			output.accept(TFItems.MINOSHROOM_BANNER_PATTERN.value());
			output.accept(TFItems.HYDRA_BANNER_PATTERN.value());
			output.accept(TFItems.KNIGHT_PHANTOM_BANNER_PATTERN.value());
			output.accept(TFItems.UR_GHAST_BANNER_PATTERN.value());
			output.accept(TFItems.ALPHA_YETI_BANNER_PATTERN.value());
			output.accept(TFItems.SNOW_QUEEN_BANNER_PATTERN.value());
			output.accept(TFItems.QUEST_RAM_BANNER_PATTERN.value());
			output.accept(TFItems.TWILIGHT_OAK_BOAT.value());
			output.accept(TFItems.CANOPY_BOAT.value());
			output.accept(TFItems.MANGROVE_BOAT.value());
			output.accept(TFItems.DARK_BOAT.value());
			output.accept(TFItems.TIME_BOAT.value());
			output.accept(TFItems.TRANSFORMATION_BOAT.value());
			output.accept(TFItems.MINING_BOAT.value());
			output.accept(TFItems.SORTING_BOAT.value());
			output.accept(TFItems.TWILIGHT_OAK_CHEST_BOAT.value());
			output.accept(TFItems.CANOPY_CHEST_BOAT.value());
			output.accept(TFItems.MANGROVE_CHEST_BOAT.value());
			output.accept(TFItems.DARK_CHEST_BOAT.value());
			output.accept(TFItems.TIME_CHEST_BOAT.value());
			output.accept(TFItems.TRANSFORMATION_CHEST_BOAT.value());
			output.accept(TFItems.MINING_CHEST_BOAT.value());
			output.accept(TFItems.SORTING_CHEST_BOAT.value());
			output.accept(TFItems.ALPHA_YETI_SPAWN_EGG.value());
			output.accept(TFItems.ARMORED_GIANT_SPAWN_EGG.value());
			output.accept(TFItems.BIGHORN_SHEEP_SPAWN_EGG.value());
			output.accept(TFItems.BLOCKCHAIN_GOBLIN_SPAWN_EGG.value());
			output.accept(TFItems.BOAR_SPAWN_EGG.value());
			output.accept(TFItems.CARMINITE_BROODLING_SPAWN_EGG.value());
			output.accept(TFItems.CARMINITE_GHASTGUARD_SPAWN_EGG.value());
			output.accept(TFItems.CARMINITE_GHASTLING_SPAWN_EGG.value());
			output.accept(TFItems.CARMINITE_GOLEM_SPAWN_EGG.value());
			output.accept(TFItems.DEATH_TOME_SPAWN_EGG.value());
			output.accept(TFItems.DEER_SPAWN_EGG.value());
			output.accept(TFItems.DWARF_RABBIT_SPAWN_EGG.value());
			output.accept(TFItems.FIRE_BEETLE_SPAWN_EGG.value());
			output.accept(TFItems.GIANT_MINER_SPAWN_EGG.value());
			output.accept(TFItems.HEDGE_SPIDER_SPAWN_EGG.value());
			output.accept(TFItems.HELMET_CRAB_SPAWN_EGG.value());
			output.accept(TFItems.HOSTILE_WOLF_SPAWN_EGG.value());
			output.accept(TFItems.HYDRA_SPAWN_EGG.value());
			output.accept(TFItems.ICE_CRYSTAL_SPAWN_EGG.value());
			output.accept(TFItems.KING_SPIDER_SPAWN_EGG.value());
			output.accept(TFItems.KNIGHT_PHANTOM_SPAWN_EGG.value());
			output.accept(TFItems.KOBOLD_SPAWN_EGG.value());
			output.accept(TFItems.LICH_SPAWN_EGG.value());
			output.accept(TFItems.LOWER_GOBLIN_KNIGHT_SPAWN_EGG.value());
			output.accept(TFItems.MAZE_SLIME_SPAWN_EGG.value());
			output.accept(TFItems.MINOSHROOM_SPAWN_EGG.value());
			output.accept(TFItems.MINOTAUR_SPAWN_EGG.value());
			output.accept(TFItems.MIST_WOLF_SPAWN_EGG.value());
			output.accept(TFItems.MOSQUITO_SWARM_SPAWN_EGG.value());
			output.accept(TFItems.NAGA_SPAWN_EGG.value());
			output.accept(TFItems.PENGUIN_SPAWN_EGG.value());
			output.accept(TFItems.PINCH_BEETLE_SPAWN_EGG.value());
			output.accept(TFItems.QUEST_RAM_SPAWN_EGG.value());
			output.accept(TFItems.RAVEN_SPAWN_EGG.value());
			output.accept(TFItems.REDCAP_SPAWN_EGG.value());
			output.accept(TFItems.REDCAP_SAPPER_SPAWN_EGG.value());
			output.accept(TFItems.SKELETON_DRUID_SPAWN_EGG.value());
			output.accept(TFItems.SLIME_BEETLE_SPAWN_EGG.value());
			output.accept(TFItems.SNOW_GUARDIAN_SPAWN_EGG.value());
			output.accept(TFItems.SNOW_QUEEN_SPAWN_EGG.value());
			output.accept(TFItems.SQUIRREL_SPAWN_EGG.value());
			output.accept(TFItems.STABLE_ICE_CORE_SPAWN_EGG.value());
			output.accept(TFItems.SWARM_SPIDER_SPAWN_EGG.value());
			output.accept(TFItems.TINY_BIRD_SPAWN_EGG.value());
			output.accept(TFItems.TOWERWOOD_BORER_SPAWN_EGG.value());
			output.accept(TFItems.TROLL_SPAWN_EGG.value());
			output.accept(TFItems.UNSTABLE_ICE_CORE_SPAWN_EGG.value());
			output.accept(TFItems.UR_GHAST_SPAWN_EGG.value());
			output.accept(TFItems.WINTER_WOLF_SPAWN_EGG.value());
			output.accept(TFItems.WRAITH_SPAWN_EGG.value());
			output.accept(TFItems.YETI_SPAWN_EGG.value());
		}).build());

	public static final Holder<CreativeModeTab> EQUIPMENT = RegistryUtil.registerCreativeModeTab("equipment", FabricCreativeModeTab.builder()
		.title(Component.translatable("itemGroup.twilightforest.equipment"))
		.icon(() -> new ItemStack(TFItems.KNIGHTMETAL_PICKAXE.value()))
		.displayItems((parameters, output) -> {
			HolderLookup.RegistryLookup<Enchantment> lookup = parameters.holders().lookupOrThrow(Registries.ENCHANTMENT);
			generateGearWithEnchants(output, TFItems.IRONWOOD_HELMET.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.AQUA_AFFINITY), 1));
			generateGearWithEnchants(output, TFItems.IRONWOOD_CHESTPLATE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.PROTECTION), 1));
			generateGearWithEnchants(output, TFItems.IRONWOOD_LEGGINGS.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.PROTECTION), 1));
			generateGearWithEnchants(output, TFItems.IRONWOOD_BOOTS.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.FEATHER_FALLING), 1));
			generateGearWithEnchants(output, TFItems.IRONWOOD_SWORD.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.KNOCKBACK), 1));
			generateGearWithEnchants(output, TFItems.IRONWOOD_SHOVEL.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.UNBREAKING), 1));
			generateGearWithEnchants(output, TFItems.IRONWOOD_PICKAXE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.EFFICIENCY), 1));
			generateGearWithEnchants(output, TFItems.IRONWOOD_AXE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.FORTUNE), 1));
			generateGearWithEnchants(output, TFItems.IRONWOOD_HOE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.EFFICIENCY), 1));
			generateGearWithEnchants(output, TFItems.STEELEAF_HELMET.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.PROJECTILE_PROTECTION), 2));
			generateGearWithEnchants(output, TFItems.STEELEAF_CHESTPLATE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.BLAST_PROTECTION), 2));
			generateGearWithEnchants(output, TFItems.STEELEAF_LEGGINGS.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.FIRE_PROTECTION), 2));
			generateGearWithEnchants(output, TFItems.STEELEAF_BOOTS.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.FEATHER_FALLING), 2));
			generateGearWithEnchants(output, TFItems.STEELEAF_SWORD.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.LOOTING), 2));
			generateGearWithEnchants(output, TFItems.STEELEAF_SHOVEL.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.EFFICIENCY), 2));
			generateGearWithEnchants(output, TFItems.STEELEAF_PICKAXE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.FORTUNE), 2));
			generateGearWithEnchants(output, TFItems.STEELEAF_AXE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.EFFICIENCY), 2));
			generateGearWithEnchants(output, TFItems.STEELEAF_HOE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.FORTUNE), 2));
			output.accept(TFItems.KNIGHTMETAL_HELMET.value());
			output.accept(TFItems.KNIGHTMETAL_CHESTPLATE.value());
			output.accept(TFItems.KNIGHTMETAL_LEGGINGS.value());
			output.accept(TFItems.KNIGHTMETAL_BOOTS.value());
			output.accept(TFItems.KNIGHTMETAL_SWORD.value());
			output.accept(TFItems.KNIGHTMETAL_PICKAXE.value());
			output.accept(TFItems.KNIGHTMETAL_AXE.value());
			output.accept(TFItems.BLOCK_AND_CHAIN.value());
			output.accept(TFItems.KNIGHTMETAL_SHIELD.value());
			output.accept(TFItems.FIERY_HELMET.value());
			output.accept(TFItems.FIERY_CHESTPLATE.value());
			output.accept(TFItems.FIERY_LEGGINGS.value());
			output.accept(TFItems.FIERY_BOOTS.value());
			output.accept(TFItems.FIERY_SWORD.value());
			output.accept(TFItems.FIERY_PICKAXE.value());
			generateGearWithEnchants(output, TFItems.MAZEBREAKER_PICKAXE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.EFFICIENCY), 4), new EnchantmentInstance(lookup.getOrThrow(Enchantments.UNBREAKING), 3), new EnchantmentInstance(lookup.getOrThrow(Enchantments.FORTUNE), 2));
			output.accept(TFItems.GOLDEN_MINOTAUR_AXE.value());
			output.accept(TFItems.DIAMOND_MINOTAUR_AXE.value());
			output.accept(TFItems.ARCTIC_HELMET.value());
			output.accept(TFItems.ARCTIC_CHESTPLATE.value());
			output.accept(TFItems.ARCTIC_LEGGINGS.value());
			output.accept(TFItems.ARCTIC_BOOTS.value());
			output.accept(TFItems.ICE_SWORD.value());
			output.accept(TFItems.TRIPLE_BOW.value());
			output.accept(TFItems.SEEKER_BOW.value());
			output.accept(TFItems.ICE_BOW.value());
			output.accept(TFItems.ENDER_BOW.value());
			generateGearWithEnchants(output, TFItems.YETI_HELMET.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.PROTECTION), 2));
			generateGearWithEnchants(output, TFItems.YETI_CHESTPLATE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.PROTECTION), 2));
			generateGearWithEnchants(output, TFItems.YETI_LEGGINGS.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.PROTECTION), 2));
			generateGearWithEnchants(output, TFItems.YETI_BOOTS.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.PROTECTION), 2), new EnchantmentInstance(lookup.getOrThrow(Enchantments.FEATHER_FALLING), 4));
			output.accept(TFItems.GIANT_SWORD.value());
			output.accept(TFItems.GIANT_PICKAXE.value());
			createGlassSwordAndLoreVer(output);
			output.accept(TFItems.ICE_BOMB.value());
			output.accept(TFItems.PHANTOM_HELMET.value());
			output.accept(TFItems.PHANTOM_CHESTPLATE.value());
			generateGearWithEnchants(output, TFItems.NAGA_CHESTPLATE.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.FIRE_PROTECTION), 3));
			generateGearWithEnchants(output, TFItems.NAGA_LEGGINGS.value(), new EnchantmentInstance(lookup.getOrThrow(Enchantments.PROTECTION), 3));
			output.accept(TFItems.MYSTIC_CROWN.value());
			output.accept(TFItems.TWILIGHT_SCEPTER.value());
			output.accept(TFItems.LIFEDRAIN_SCEPTER.value());
			output.accept(TFItems.ZOMBIE_SCEPTER.value());
			output.accept(TFItems.FORTIFICATION_SCEPTER.value());
			output.accept(TFItems.TRAVELLERS_GOGGLES.value());
			output.accept(TFItems.TRAVELLERS_VEST.value());
			output.accept(TFItems.TRAVELLERS_WINGS.value());
			output.accept(TFItems.TRAVELLERS_BOOTS.value());
			output.accept(TFItems.TRAVELLERS_BELT.value());
			output.accept(TFItems.TRAVELLERS_GLOVES.value());
			output.accept(TFItems.LAMP_OF_CINDERS.value());
			output.accept(TFItems.EMPERORS_CLOTH.value());
			output.accept(TFItems.ORE_MAGNET.value());
			output.accept(TFItems.ORE_METER.value());
			output.accept(TFItems.POCKET_WATCH.value());
			output.accept(TFItems.MOON_DIAL.value());
			output.accept(TFItems.CRUMBLE_HORN.value());
			output.accept(TFItems.PEACOCK_FEATHER_FAN.value());
			output.accept(TFItems.MOONWORM_QUEEN.value());
		}).build());

	public static final Holder<CreativeModeTab> FOOD = RegistryUtil.registerCreativeModeTab("food", FabricCreativeModeTab.builder()
		.title(Component.translatable("itemGroup.twilightforest.food"))
		.icon(() -> new ItemStack(TFItems.COOKED_MEEF.value()))
		.displayItems((_, output) -> {
			output.accept(TFItems.TORCHBERRIES.value());
			output.accept(TFItems.RASPBERRY.value());
			output.accept(TFItems.BLUEBERRY.value());
			output.accept(TFItems.BLACKBERRY.value());
			output.accept(TFItems.MALOBERRY.value());
			output.accept(TFItems.BLIGHTBERRY.value());
			output.accept(TFItems.DUSKBERRY.value());
			output.accept(TFItems.SKYBERRY.value());
			output.accept(TFItems.STINGBERRY.value());
			output.accept(TFItems.BERRY_MEDLEY.value());
			output.accept(TFItems.MOSS_SOUP.value());
			output.accept(TFItems.RAW_VENISON.value());
			output.accept(TFItems.COOKED_VENISON.value());
			output.accept(TFItems.RAW_MEEF.value());
			output.accept(TFItems.COOKED_MEEF.value());
			output.accept(TFItems.BEEF_JERKY.value());
			output.accept(TFItems.CHICKEN_JERKY.value());
			output.accept(TFItems.PORK_JERKY.value());
			output.accept(TFItems.MUTTON_JERKY.value());
			output.accept(TFItems.RABBIT_JERKY.value());
			output.accept(TFItems.MEEF_JERKY.value());
			output.accept(TFItems.VENISON_JERKY.value());
			output.accept(TFItems.MONSTER_JERKY.value());
			output.accept(TFItems.COD_JERKY.value());
			output.accept(TFItems.SALMON_JERKY.value());
			output.accept(TFItems.TROPICAL_FISH_JERKY.value());
			output.accept(TFItems.FUGU_JERKY.value());
			output.accept(TFItems.GELATINOUS_SLIME_DROP.value());
			output.accept(TFItems.GELATINOUS_MAZE_SLIME_DROP.value());
			output.accept(TFItems.MAZE_WAFER.value());
			output.accept(TFItems.SHIKA_SENBEI.value());
			output.accept(TFItems.MEEF_STROGANOFF.value());
			output.accept(TFItems.HYDRA_CHOP.value());
			output.accept(TFItems.EXPERIMENT_115.value());
		}).build());

	private static void generateGearWithEnchants(CreativeModeTab.Output output, ItemLike item, EnchantmentInstance... instances) {
		ItemStack stack = new ItemStack(item);
		if (ConfigProxy.CONFIG.getDefaultItemEnchants()) {
			for (EnchantmentInstance enchant : instances) {
				stack.enchant(enchant.enchantment(), enchant.level());
			}
		}
		output.accept(stack);
	}

	private static void createDefaultSkullCandle(CreativeModeTab.Output output, ItemLike item) {
		ItemStack stack = new ItemStack(item);
		stack.set(TFDataComponents.SKULL_CANDLES.value(), new SkullCandles(AbstractSkullCandleBlock.CandleColors.PLAIN.getValue(), 1));
		output.accept(stack);
	}

	private static void createCaskets(CreativeModeTab.Output output) {
		for (int i = 0; i< 3; i++) {
			ItemStack stack = new ItemStack(TFItems.KEEPSAKE_CASKET.value());
			stack.set(TFDataComponents.CASKET_DAMAGE.value(), i);
			output.accept(stack);
		}
	}

	private static void createGlassSwordAndLoreVer(CreativeModeTab.Output output) {
		output.accept(TFItems.GLASS_SWORD.value());

		ItemStack loreSword = new ItemStack(TFItems.GLASS_SWORD.value());

		List<Component> glassSwordComponents = List.of(Component.translatable("item.twilightforest.glass_sword.desc").setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(false)));
		loreSword.set(DataComponents.LORE, new ItemLore(glassSwordComponents));
		loreSword.set(DataComponents.UNBREAKABLE, Unit.INSTANCE);
		loreSword.set(TFDataComponents.INFINITE_GLASS_SWORD.value(), Unit.INSTANCE);

		output.accept(loreSword);
	}

	private static final Comparator<Holder<MagicPaintingVariant>> MAGIC_COMPARATOR = Comparator.comparing(Holder::value, Comparator.<MagicPaintingVariant>comparingInt((variant) ->
		variant.height() * variant.width()).thenComparing(MagicPaintingVariant::width));

	public static void register() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
			output.insertAfter(Items.OAK_WOOD, TFItems.HOLLOW_OAK_LOG.value());
			output.insertAfter(Items.SPRUCE_WOOD, TFItems.HOLLOW_SPRUCE_LOG.value());
			output.insertAfter(Items.BIRCH_WOOD, TFItems.HOLLOW_BIRCH_LOG.value());
			output.insertAfter(Items.JUNGLE_WOOD, TFItems.HOLLOW_JUNGLE_LOG.value());
			output.insertAfter(Items.ACACIA_WOOD, TFItems.HOLLOW_ACACIA_LOG.value());
			output.insertAfter(Items.DARK_OAK_WOOD, TFItems.HOLLOW_DARK_OAK_LOG.value());
			output.insertAfter(Items.CRIMSON_HYPHAE, TFItems.HOLLOW_CRIMSON_STEM.value());
			output.insertAfter(Items.WARPED_HYPHAE, TFItems.HOLLOW_WARPED_STEM.value());
			output.insertAfter(Items.MANGROVE_WOOD, TFItems.HOLLOW_VANGROVE_LOG.value());
			output.insertAfter(Items.CHERRY_WOOD, TFItems.HOLLOW_CHERRY_LOG.value());
			output.insertAfter(Items.PALE_OAK_WOOD, TFItems.HOLLOW_PALE_OAK_LOG.value());
			output.insertAfter(Items.POPLAR_WOOD, TFItems.HOLLOW_POPLAR_LOG.value());

			output.insertAfter(Items.OAK_FENCE_GATE, TFBlocks.OAK_DRYING_RACK.value());
			output.insertAfter(Items.SPRUCE_FENCE_GATE, TFBlocks.SPRUCE_DRYING_RACK.value());
			output.insertAfter(Items.BIRCH_FENCE_GATE, TFBlocks.BIRCH_DRYING_RACK.value());
			output.insertAfter(Items.JUNGLE_FENCE_GATE, TFBlocks.JUNGLE_DRYING_RACK.value());
			output.insertAfter(Items.ACACIA_FENCE_GATE, TFBlocks.ACACIA_DRYING_RACK.value());
			output.insertAfter(Items.DARK_OAK_FENCE_GATE, TFBlocks.DARK_OAK_DRYING_RACK.value());
			output.insertAfter(Items.CRIMSON_FENCE_GATE, TFBlocks.CRIMSON_DRYING_RACK.value());
			output.insertAfter(Items.WARPED_FENCE_GATE, TFBlocks.WARPED_DRYING_RACK.value());
			output.insertAfter(Items.MANGROVE_FENCE_GATE, TFBlocks.VANGROVE_DRYING_RACK.value());
			output.insertAfter(Items.BAMBOO_FENCE_GATE, TFBlocks.BAMBOO_DRYING_RACK.value());
			output.insertAfter(Items.CHERRY_FENCE_GATE, TFBlocks.CHERRY_DRYING_RACK.value());
			output.insertAfter(Items.PALE_OAK_FENCE_GATE, TFBlocks.PALE_OAK_DRYING_RACK.value());
			output.insertAfter(Items.POPLAR_FENCE_GATE, TFBlocks.POPLAR_DRYING_RACK.value());

			output.insertAfter(Items.OAK_FENCE_GATE, TFBlocks.OAK_BANISTER.value());
			output.insertAfter(Items.SPRUCE_FENCE_GATE, TFBlocks.SPRUCE_BANISTER.value());
			output.insertAfter(Items.BIRCH_FENCE_GATE, TFBlocks.BIRCH_BANISTER.value());
			output.insertAfter(Items.JUNGLE_FENCE_GATE, TFBlocks.JUNGLE_BANISTER.value());
			output.insertAfter(Items.ACACIA_FENCE_GATE, TFBlocks.ACACIA_BANISTER.value());
			output.insertAfter(Items.DARK_OAK_FENCE_GATE, TFBlocks.DARK_OAK_BANISTER.value());
			output.insertAfter(Items.CRIMSON_FENCE_GATE, TFBlocks.CRIMSON_BANISTER.value());
			output.insertAfter(Items.WARPED_FENCE_GATE, TFBlocks.WARPED_BANISTER.value());
			output.insertAfter(Items.MANGROVE_FENCE_GATE, TFBlocks.VANGROVE_BANISTER.value());
			output.insertAfter(Items.BAMBOO_FENCE_GATE, TFBlocks.BAMBOO_BANISTER.value());
			output.insertAfter(Items.CHERRY_FENCE_GATE, TFBlocks.CHERRY_BANISTER.value());
			output.insertAfter(Items.PALE_OAK_FENCE_GATE, TFBlocks.PALE_OAK_BANISTER.value());
			output.insertAfter(Items.POPLAR_FENCE_GATE, TFBlocks.POPLAR_BANISTER.value());
		});
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.OP_BLOCKS).register(output -> output.getContext().holders().lookupOrThrow(TFRegistries.Keys.MAGIC_PAINTINGS)
			.listElements().sorted(MAGIC_COMPARATOR)
			.forEach(holder -> {
				ItemStack itemstack = new ItemStack(TFItems.MAGIC_PAINTING);
				itemstack.set(TFDataComponents.MAGIC_PAINTING_VARIANT.value(), holder);
				output.accept(itemstack);
			})
		);
		TFCommon.LOGGER.info("Registering creative mode tabs...");
	}
}
