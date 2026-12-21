package twilightforest.datagen.data.tags;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockItemTags;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import twilightforest.init.TFBlocks;
import twilightforest.tags.TFBlockTags;
import twilightforest.tags.TFItemTags;

public abstract class BlockItemTagGenerator {

	@SuppressWarnings("unchecked")
	protected void run() {

		//------------
		//VANILLA TAGS
		//------------

		this.tag(BlockTags.PLANKS, ItemTags.PLANKS).add(
				TFBlocks.TWILIGHT_OAK_PLANKS.unwrapKey().orElseThrow(),
				TFBlocks.CANOPY_PLANKS.unwrapKey().orElseThrow(),
				TFBlocks.MANGROVE_PLANKS.unwrapKey().orElseThrow(),
				TFBlocks.DARK_PLANKS.unwrapKey().orElseThrow(),
				TFBlocks.TIME_PLANKS.unwrapKey().orElseThrow(),
				TFBlocks.TRANSFORMATION_PLANKS.unwrapKey().orElseThrow(),
				TFBlocks.MINING_PLANKS.unwrapKey().orElseThrow(),
				TFBlocks.SORTING_PLANKS.unwrapKey().orElseThrow())
			.addTag(TFBlockTags.TOWERWOOD);

		this.tag(BlockTags.WOODEN_BUTTONS, ItemTags.WOODEN_BUTTONS).add(
			TFBlocks.TWILIGHT_OAK_BUTTON.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_BUTTON.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_BUTTON.unwrapKey().orElseThrow(),
			TFBlocks.DARK_BUTTON.unwrapKey().orElseThrow(),
			TFBlocks.TIME_BUTTON.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_BUTTON.unwrapKey().orElseThrow(),
			TFBlocks.MINING_BUTTON.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_BUTTON.unwrapKey().orElseThrow());

		this.tag(BlockTags.WOOL_CARPETS, ItemTags.WOOL_CARPETS).twilightforest$add(TFBlocks.CORONATION_CARPET.unwrapKey().orElseThrow());
		this.tag(BlockTags.WOODEN_DOORS, ItemTags.WOODEN_DOORS).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_DOOR.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_DOOR.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_DOOR.unwrapKey().orElseThrow(),
			TFBlocks.DARK_DOOR.unwrapKey().orElseThrow(),
			TFBlocks.TIME_DOOR.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_DOOR.unwrapKey().orElseThrow(),
			TFBlocks.MINING_DOOR.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_DOOR.unwrapKey().orElseThrow());

		this.tag(BlockTags.WOODEN_STAIRS, ItemTags.WOODEN_STAIRS).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.DARK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.TIME_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.MINING_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_STAIRS.unwrapKey().orElseThrow());

		this.tag(BlockTags.WOODEN_SLABS, ItemTags.WOODEN_SLABS).add(
			TFBlocks.TWILIGHT_OAK_SLAB.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_SLAB.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_SLAB.unwrapKey().orElseThrow(),
			TFBlocks.DARK_SLAB.unwrapKey().orElseThrow(),
			TFBlocks.TIME_SLAB.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_SLAB.unwrapKey().orElseThrow(),
			TFBlocks.MINING_SLAB.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_SLAB.unwrapKey().orElseThrow());

		this.tag(BlockTags.WOODEN_FENCES, ItemTags.WOODEN_FENCES).add(
			TFBlocks.TWILIGHT_OAK_FENCE.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_FENCE.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_FENCE.unwrapKey().orElseThrow(),
			TFBlocks.DARK_FENCE.unwrapKey().orElseThrow(),
			TFBlocks.TIME_FENCE.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_FENCE.unwrapKey().orElseThrow(),
			TFBlocks.MINING_FENCE.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_FENCE.unwrapKey().orElseThrow());

		this.tag(BlockTags.FENCE_GATES, ItemTags.FENCE_GATES).add(
			TFBlocks.TWILIGHT_OAK_GATE.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_GATE.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_GATE.unwrapKey().orElseThrow(),
			TFBlocks.DARK_GATE.unwrapKey().orElseThrow(),
			TFBlocks.TIME_GATE.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_GATE.unwrapKey().orElseThrow(),
			TFBlocks.MINING_GATE.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_GATE.unwrapKey().orElseThrow());

		this.tag(BlockTags.WOODEN_PRESSURE_PLATES, ItemTags.WOODEN_PRESSURE_PLATES).add(
			TFBlocks.TWILIGHT_OAK_PLATE.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_PLATE.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_PLATE.unwrapKey().orElseThrow(),
			TFBlocks.DARK_PLATE.unwrapKey().orElseThrow(),
			TFBlocks.TIME_PLATE.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_PLATE.unwrapKey().orElseThrow(),
			TFBlocks.MINING_PLATE.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_PLATE.unwrapKey().orElseThrow());

		this.tag(BlockItemTags.SAPLINGS.block(), BlockItemTags.SAPLINGS.item()).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.DARKWOOD_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.TIME_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.MINING_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_OAK_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.RAINBOW_OAK_SAPLING.unwrapKey().orElseThrow());


		this.tag(BlockItemTags.LOGS_THAT_BURN.block(), BlockItemTags.LOGS_THAT_BURN.item()).twilightforest$addTags(
			TFBlockTags.TWILIGHT_OAK_LOGS,
			TFBlockTags.CANOPY_LOGS,
			TFBlockTags.MANGROVE_LOGS,
			TFBlockTags.DARKWOOD_LOGS,
			TFBlockTags.TIME_LOGS,
			TFBlockTags.TRANSFORMATION_LOGS,
			TFBlockTags.MINING_LOGS,
			TFBlockTags.SORTING_LOGS);

		this.tag(BlockItemTags.SLABS.block(), BlockItemTags.SLABS.item()).add(TFBlocks.AURORA_SLAB.unwrapKey().orElseThrow());
		this.tag(BlockTags.WALLS, ItemTags.WALLS).twilightforest$add(TFBlocks.WROUGHT_IRON_FENCE.unwrapKey().orElseThrow());
		this.tag(BlockItemTags.STAIRS.block(), BlockItemTags.STAIRS.item()).twilightforest$add(
			TFBlocks.CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.WORN_CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.MOSSY_CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.ENCASED_CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.BOLD_CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.NAGASTONE_STAIRS_LEFT.unwrapKey().orElseThrow(),
			TFBlocks.NAGASTONE_STAIRS_RIGHT.unwrapKey().orElseThrow(),
			TFBlocks.MOSSY_NAGASTONE_STAIRS_LEFT.unwrapKey().orElseThrow(),
			TFBlocks.MOSSY_NAGASTONE_STAIRS_RIGHT.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_NAGASTONE_STAIRS_LEFT.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_NAGASTONE_STAIRS_RIGHT.unwrapKey().orElseThrow());

		this.tag(BlockTags.LEAVES, ItemTags.LEAVES).add(
			TFBlocks.RAINBOW_OAK_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.TWILIGHT_OAK_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.DARK_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.TIME_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.MINING_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.THORN_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.BEANSTALK_LEAVES.unwrapKey().orElseThrow());

		this.tag(BlockTags.WOODEN_TRAPDOORS, ItemTags.WOODEN_TRAPDOORS).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_TRAPDOOR.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_TRAPDOOR.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_TRAPDOOR.unwrapKey().orElseThrow(),
			TFBlocks.DARK_TRAPDOOR.unwrapKey().orElseThrow(),
			TFBlocks.TIME_TRAPDOOR.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_TRAPDOOR.unwrapKey().orElseThrow(),
			TFBlocks.MINING_TRAPDOOR.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_TRAPDOOR.unwrapKey().orElseThrow());

		this.tag(BlockItemTags.SMALL_FLOWERS.block(), BlockItemTags.SMALL_FLOWERS.item()).add(TFBlocks.THORN_ROSE.unwrapKey().orElseThrow());
		this.tag(BlockTags.DAMPENS_VIBRATIONS, ItemTags.DAMPENS_VIBRATIONS).addTag(TFBlockTags.CLOUDS).add(TFBlocks.ARCTIC_FUR_BLOCK.unwrapKey().orElseThrow());
		this.tag(BlockTags.DIRT, ItemTags.DIRT).add(TFBlocks.UBEROUS_SOIL.unwrapKey().orElseThrow());
		this.tag(BlockTags.STANDING_SIGNS, ItemTags.SIGNS).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.DARK_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.TIME_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.MINING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_SIGN.unwrapKey().orElseThrow());

		this.tag(BlockTags.CEILING_HANGING_SIGNS, ItemTags.HANGING_SIGNS).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.DARK_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.TIME_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.MINING_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_HANGING_SIGN.unwrapKey().orElseThrow());

		//------------
		// COMMON TAGS
		//------------

		this.tag(ConventionalBlockItemTags.WOODEN_FENCE_GATES.block(), ConventionalBlockItemTags.WOODEN_FENCE_GATES.item()).add(
			TFBlocks.TWILIGHT_OAK_GATE.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_GATE.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_GATE.unwrapKey().orElseThrow(),
			TFBlocks.DARK_GATE.unwrapKey().orElseThrow(),
			TFBlocks.TIME_GATE.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_GATE.unwrapKey().orElseThrow(),
			TFBlocks.MINING_GATE.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_GATE.unwrapKey().orElseThrow());

		this.tag(ConventionalBlockItemTags.WOODEN_CHESTS.block(), ConventionalBlockItemTags.WOODEN_CHESTS.item()).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.CANOPY_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.MANGROVE_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.DARK_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.TIME_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.TRANSFORMATION_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.MINING_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.SORTING_CHEST.unwrapKey().orElseThrow())
			.twilightforest$add(TFBlocks.TWILIGHT_OAK_TRAPPED_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.CANOPY_TRAPPED_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.MANGROVE_TRAPPED_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.DARK_TRAPPED_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.TIME_TRAPPED_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.TRANSFORMATION_TRAPPED_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.MINING_TRAPPED_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.SORTING_TRAPPED_CHEST.unwrapKey().orElseThrow());

		this.tag(ConventionalBlockItemTags.TRAPPED_CHESTS.block(), ConventionalBlockItemTags.TRAPPED_CHESTS.item()).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.DARK_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TIME_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.MINING_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_TRAPPED_CHEST.unwrapKey().orElseThrow());

		this.tag(ConventionalBlockItemTags.STORAGE_BLOCKS.block(), ConventionalBlockItemTags.STORAGE_BLOCKS.item()).twilightforest$addTags(
			TFBlockTags.STORAGE_BLOCKS_ARCTIC_FUR,
			TFBlockTags.STORAGE_BLOCKS_CARMINITE,
			TFBlockTags.STORAGE_BLOCKS_FIERY,
			TFBlockTags.STORAGE_BLOCKS_IRONWOOD,
			TFBlockTags.STORAGE_BLOCKS_KNIGHTMETAL,
			TFBlockTags.STORAGE_BLOCKS_STEELEAF,
			TFBlockTags.STORAGE_BLOCKS_MAZE_SLIME);

		this.tag(ConventionalBlockItemTags.STORAGE_BLOCKS_SLIME.block(), ConventionalBlockItemTags.STORAGE_BLOCKS_SLIME.item()).add(TFBlocks.MAZE_SLIME_BLOCK.unwrapKey().orElseThrow());
		this.tag(ConventionalBlockItemTags.NATURAL_LOGS.block(), ConventionalBlockItemTags.NATURAL_LOGS.item()).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_LOG.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_LOG.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_LOG.unwrapKey().orElseThrow(),
			TFBlocks.DARK_LOG.unwrapKey().orElseThrow(),
			TFBlocks.TIME_LOG.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_LOG.unwrapKey().orElseThrow(),
			TFBlocks.MINING_LOG.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_LOG.unwrapKey().orElseThrow());

		this.tag(ConventionalBlockItemTags.NATURAL_WOODS.block(), ConventionalBlockItemTags.NATURAL_WOODS.item()).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.DARK_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.TIME_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.MINING_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_WOOD.unwrapKey().orElseThrow());

		this.tag(ConventionalBlockItemTags.STRIPPED_LOGS.block(), ConventionalBlockItemTags.STRIPPED_LOGS.item()).twilightforest$add(
			TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_CANOPY_LOG.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_MANGROVE_LOG.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_DARK_LOG.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_TIME_LOG.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_TRANSFORMATION_LOG.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_MINING_LOG.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_SORTING_LOG.unwrapKey().orElseThrow());

		this.tag(ConventionalBlockItemTags.STRIPPED_WOODS.block(), ConventionalBlockItemTags.STRIPPED_WOODS.item()).twilightforest$add(
			TFBlocks.STRIPPED_TWILIGHT_OAK_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_CANOPY_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_MANGROVE_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_DARK_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_TIME_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_TRANSFORMATION_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_MINING_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.STRIPPED_SORTING_WOOD.unwrapKey().orElseThrow());

		this.tag(ConventionalBlockItemTags.BOOKSHELVES.block(), ConventionalBlockItemTags.BOOKSHELVES.item()).add(TFBlocks.CANOPY_BOOKSHELF.unwrapKey().orElseThrow());
		this.tag(ConventionalBlockItemTags.GLASS_BLOCKS.block(), ConventionalBlockItemTags.GLASS_BLOCKS.item()).add(TFBlocks.AURORALIZED_GLASS.unwrapKey().orElseThrow());
		this.tag(ConventionalBlockItemTags.PLAYER_WORKSTATIONS_CRAFTING_TABLES.block(), ConventionalBlockItemTags.PLAYER_WORKSTATIONS_CRAFTING_TABLES.item()).add(TFBlocks.UNCRAFTING_TABLE.unwrapKey().orElseThrow());
		this.tag(ConventionalBlockItemTags.ROPES.block(), ConventionalBlockItemTags.ROPES.item()).add(TFBlocks.ROPE.unwrapKey().orElseThrow());

		//-----------
		//  TF TAGS
		//-----------

		this.tag(TFBlockTags.TWILIGHT_OAK_LOGS, TFItemTags.TWILIGHT_OAK_LOGS).twilightforest$add(TFBlocks.TWILIGHT_OAK_LOG.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.unwrapKey().orElseThrow(), TFBlocks.TWILIGHT_OAK_WOOD.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_TWILIGHT_OAK_WOOD.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.CANOPY_LOGS, TFItemTags.CANOPY_LOGS).twilightforest$add(TFBlocks.CANOPY_LOG.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_CANOPY_LOG.unwrapKey().orElseThrow(), TFBlocks.CANOPY_WOOD.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_CANOPY_WOOD.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.MANGROVE_LOGS, TFItemTags.MANGROVE_LOGS).twilightforest$add(TFBlocks.MANGROVE_LOG.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_MANGROVE_LOG.unwrapKey().orElseThrow(), TFBlocks.MANGROVE_WOOD.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_MANGROVE_WOOD.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.DARKWOOD_LOGS, TFItemTags.DARKWOOD_LOGS).twilightforest$add(TFBlocks.DARK_LOG.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_DARK_LOG.unwrapKey().orElseThrow(), TFBlocks.DARK_WOOD.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_DARK_WOOD.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.TIME_LOGS, TFItemTags.TIME_LOGS).twilightforest$add(TFBlocks.TIME_LOG.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_TIME_LOG.unwrapKey().orElseThrow(), TFBlocks.TIME_WOOD.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_TIME_WOOD.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.TRANSFORMATION_LOGS, TFItemTags.TRANSFORMATION_LOGS).twilightforest$add(TFBlocks.TRANSFORMATION_LOG.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_TRANSFORMATION_LOG.unwrapKey().orElseThrow(), TFBlocks.TRANSFORMATION_WOOD.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_TRANSFORMATION_WOOD.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.MINING_LOGS, TFItemTags.MINING_LOGS).twilightforest$add(TFBlocks.MINING_LOG.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_MINING_LOG.unwrapKey().orElseThrow(), TFBlocks.MINING_WOOD.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_MINING_WOOD.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.SORTING_LOGS, TFItemTags.SORTING_LOGS).twilightforest$add(TFBlocks.SORTING_LOG.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_SORTING_LOG.unwrapKey().orElseThrow(), TFBlocks.SORTING_WOOD.unwrapKey().orElseThrow(), TFBlocks.STRIPPED_SORTING_WOOD.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.BANISTERS, TFItemTags.BANISTERS).twilightforest$add(
			TFBlocks.OAK_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.SPRUCE_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.BIRCH_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.JUNGLE_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.ACACIA_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.DARK_OAK_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.CRIMSON_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.WARPED_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.VANGROVE_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.BAMBOO_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.CHERRY_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.PALE_OAK_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.POPLAR_BANISTER.unwrapKey().orElseThrow(),

			TFBlocks.TWILIGHT_OAK_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.DARK_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.TIME_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.MINING_BANISTER.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_BANISTER.unwrapKey().orElseThrow()
		);

		this.tag(TFBlockTags.STORAGE_BLOCKS_ARCTIC_FUR, TFItemTags.STORAGE_BLOCKS_ARCTIC_FUR).add(TFBlocks.ARCTIC_FUR_BLOCK.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.STORAGE_BLOCKS_CARMINITE, TFItemTags.STORAGE_BLOCKS_CARMINITE).add(TFBlocks.CARMINITE_BLOCK.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.STORAGE_BLOCKS_FIERY, TFItemTags.STORAGE_BLOCKS_FIERY).add(TFBlocks.FIERY_BLOCK.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.STORAGE_BLOCKS_IRONWOOD, TFItemTags.STORAGE_BLOCKS_IRONWOOD).add(TFBlocks.IRONWOOD_BLOCK.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.STORAGE_BLOCKS_KNIGHTMETAL, TFItemTags.STORAGE_BLOCKS_KNIGHTMETAL).add(TFBlocks.KNIGHTMETAL_BLOCK.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.STORAGE_BLOCKS_STEELEAF, TFItemTags.STORAGE_BLOCKS_STEELEAF).add(TFBlocks.STEELEAF_BLOCK.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.DRYING_RACKS, TFItemTags.DRYING_RACKS).twilightforest$add(
			TFBlocks.OAK_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.SPRUCE_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.BIRCH_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.JUNGLE_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.ACACIA_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.DARK_OAK_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.CRIMSON_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.WARPED_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.VANGROVE_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.BAMBOO_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.CHERRY_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.PALE_OAK_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.POPLAR_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.TWILIGHT_OAK_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.DARK_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.TIME_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.MINING_DRYING_RACK.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_DRYING_RACK.unwrapKey().orElseThrow()
		);

		this.tag(TFBlockTags.TOWERWOOD, TFItemTags.TOWERWOOD).add(
			TFBlocks.TOWERWOOD.unwrapKey().orElseThrow(),
			TFBlocks.MOSSY_TOWERWOOD.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_TOWERWOOD.unwrapKey().orElseThrow(),
			TFBlocks.INFESTED_TOWERWOOD.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.STORAGE_BLOCKS_MAZE_SLIME, TFItemTags.STORAGE_BLOCKS_MAZE_SLIME).add(TFBlocks.MAZE_SLIME_BLOCK.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.CLOUDS, TFItemTags.CLOUDS).add(
			TFBlocks.FLUFFY_CLOUD.unwrapKey().orElseThrow(),
			TFBlocks.WISPY_CLOUD.unwrapKey().orElseThrow(),
			TFBlocks.RAINY_CLOUD.unwrapKey().orElseThrow(),
			TFBlocks.SNOWY_CLOUD.unwrapKey().orElseThrow());
	}

	protected abstract TagAppender<Block> tag(TagKey<Block> blockTag, TagKey<Item> itemTag);
}
