package twilightforest.datagen.data.tags;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockItemTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import twilightforest.TFCommon;
import twilightforest.datagen.data.tags.compat.ModdedBlockTagGenerator;
import twilightforest.init.TFBlocks;
import twilightforest.tags.TFBlockTags;

import java.util.concurrent.CompletableFuture;

public class BlockTagGenerator extends ModdedBlockTagGenerator {

	public BlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, future);
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void addTags(HolderLookup.Provider provider) {
		super.addTags(provider);

		new BlockItemTagGenerator() {
			@Override
			protected TagAppender<Block> tag(TagKey<Block> blockTag, TagKey<Item> itemTag) {
				return BlockTagGenerator.this.tag(blockTag);
			}
		}.run();

		this.tag(TFBlockTags.LICH_DOES_NOT_TELEPORT_TO).forceAddTag(BlockTags.DANGEROUS_FOR_TELEPORTATION);
		this.tag(TFBlockTags.SNOW_QUEEN_MINION_DOES_NOT_TELEPORT_TO).forceAddTag(BlockTags.DANGEROUS_FOR_TELEPORTATION);

		this.tag(BlockTags.FLOWER_POTS).twilightforest$add(
			TFBlocks.POTTED_TWILIGHT_OAK_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_CANOPY_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_MANGROVE_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_DARKWOOD_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_RAINBOW_OAK_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_HOLLOW_OAK_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_TIME_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_TRANSFORMATION_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_MINING_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_SORTING_SAPLING.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_MAYAPPLE.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_FIDDLEHEAD.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_MUSHGLOOM.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_THORN.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_GREEN_THORN.unwrapKey().orElseThrow(),
			TFBlocks.POTTED_DEAD_THORN.unwrapKey().orElseThrow());

		this.tag(BlockTags.WALL_SIGNS).twilightforest$add(
			TFBlocks.TWILIGHT_WALL_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_WALL_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_WALL_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.DARK_WALL_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.TIME_WALL_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_WALL_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.MINING_WALL_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_WALL_SIGN.unwrapKey().orElseThrow());

		this.tag(BlockTags.WALL_HANGING_SIGNS).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_WALL_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_WALL_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_WALL_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.DARK_WALL_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.TIME_WALL_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_WALL_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.MINING_WALL_HANGING_SIGN.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_WALL_HANGING_SIGN.unwrapKey().orElseThrow());

		this.tag(BlockTags.DRAGON_IMMUNE).addTag(TFBlockTags.COMMON_PROTECTIONS).add(TFBlocks.GIANT_OBSIDIAN.unwrapKey().orElseThrow(), TFBlocks.FAKE_DIAMOND.unwrapKey().orElseThrow(), TFBlocks.FAKE_GOLD.unwrapKey().orElseThrow());
		this.tag(BlockTags.WITHER_IMMUNE).addTag(TFBlockTags.COMMON_PROTECTIONS).add(TFBlocks.FAKE_DIAMOND.unwrapKey().orElseThrow(), TFBlocks.FAKE_GOLD.unwrapKey().orElseThrow());
		this.tag(BlockTags.PORTALS).twilightforest$add(TFBlocks.TWILIGHT_PORTAL.unwrapKey().orElseThrow());
		this.tag(BlockTags.FIRE).twilightforest$add(TFBlocks.OMINOUS_FIRE.unwrapKey().orElseThrow());
		this.tag(BlockTags.BEACON_BASE_BLOCKS).twilightforest$addTags(TFBlockTags.STORAGE_BLOCKS_FIERY, TFBlockTags.STORAGE_BLOCKS_IRONWOOD, TFBlockTags.STORAGE_BLOCKS_KNIGHTMETAL, TFBlockTags.STORAGE_BLOCKS_STEELEAF);
		this.tag(BlockTags.CLIMBABLE).add(TFBlocks.IRON_LADDER.unwrapKey().orElseThrow(), TFBlocks.ROPE.unwrapKey().orElseThrow(), TFBlocks.ROOT_STRAND.unwrapKey().orElseThrow()).addTag(TFBlockTags.HOLLOW_LOGS_CLIMBABLE);
		this.tag(BlockTags.STRIDER_WARM_BLOCKS).add(TFBlocks.FIERY_BLOCK.unwrapKey().orElseThrow());
		this.tag(BlockTags.GUARDED_BY_PIGLINS).addTag(TFBlockTags.TF_CHESTS);
		this.tag(BlockTags.EDIBLE_FOR_SHEEP).add(TFBlocks.MAYAPPLE.unwrapKey().orElseThrow(), TFBlocks.FIDDLEHEAD.unwrapKey().orElseThrow());
		this.tag(BlockTags.CAN_GLIDE_THROUGH).add(TFBlocks.ROOT_STRAND.unwrapKey().orElseThrow());
		this.tag(BlockTags.INSIDE_STEP_SOUND_BLOCKS).add(TFBlocks.HUGE_LILY_PAD.unwrapKey().orElseThrow(), TFBlocks.FALLEN_LEAVES.unwrapKey().orElseThrow(), TFBlocks.ROOT_STRAND.unwrapKey().orElseThrow());
		this.tag(BlockTags.DRIPSTONE_REPLACEABLE).add(TFBlocks.TROLLSTEINN.unwrapKey().orElseThrow(), TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(), TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow());
		this.tag(BlockTags.MOSS_REPLACEABLE).add(TFBlocks.TROLLSTEINN.unwrapKey().orElseThrow(), TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(), TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow());
		this.tag(BlockTags.AZALEA_ROOT_REPLACEABLE).add(TFBlocks.TROLLSTEINN.unwrapKey().orElseThrow(), TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(), TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow());
		this.tag(BlockTags.FOREST_ROCK_CAN_PLACE_ON).add(TFBlocks.TROLLSTEINN.unwrapKey().orElseThrow(), TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(), TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow());
		this.tag(BlockTags.OCCLUDES_VIBRATION_SIGNALS).add(TFBlocks.ARCTIC_FUR_BLOCK.unwrapKey().orElseThrow());
		this.toolTierTags();
		this.tag(BlockTags.FEATURES_CANNOT_REPLACE).addTag(TFBlockTags.COMMON_PROTECTIONS).add(TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow(), TFBlocks.MANGROVE_ROOT.unwrapKey().orElseThrow(), TFBlocks.SINISTER_SPAWNER.unwrapKey().orElseThrow());
		this.tag(BlockTags.FROG_PREFER_JUMP_TO).add(TFBlocks.HUGE_LILY_PAD.unwrapKey().orElseThrow());
		this.tag(BlockTags.SCULK_REPLACEABLE).add(TFBlocks.TROLLSTEINN.unwrapKey().orElseThrow());
		this.tag(BlockTags.REPLACEABLE_BY_TREES).add(
			TFBlocks.HARDENED_DARK_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.MAYAPPLE.unwrapKey().orElseThrow(),
			TFBlocks.FIDDLEHEAD.unwrapKey().orElseThrow(),
			TFBlocks.MOSS_PATCH.unwrapKey().orElseThrow(),
			TFBlocks.CLOVER_PATCH.unwrapKey().orElseThrow(),
			TFBlocks.MUSHGLOOM.unwrapKey().orElseThrow(),
			TFBlocks.FIREFLY.unwrapKey().orElseThrow(),
			TFBlocks.CICADA.unwrapKey().orElseThrow(),
			TFBlocks.FALLEN_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.TORCHBERRY_PLANT.unwrapKey().orElseThrow(),
			TFBlocks.ROOT_STRAND.unwrapKey().orElseThrow(),
			TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.RASPBERRY_BUSH.unwrapKey().orElseThrow(),
			TFBlocks.BLUEBERRY_BUSH.unwrapKey().orElseThrow(),
			TFBlocks.BLACKBERRY_BUSH.unwrapKey().orElseThrow(),
			TFBlocks.MALOBERRY_BUSH.unwrapKey().orElseThrow()
		);
		this.tag(BlockTags.REPLACEABLE_BY_MUSHROOMS).add(TFBlocks.MAYAPPLE.unwrapKey().orElseThrow(), TFBlocks.FIDDLEHEAD.unwrapKey().orElseThrow(), TFBlocks.FALLEN_LEAVES.unwrapKey().orElseThrow());
		this.tag(BlockTags.PREVENTS_NEARBY_LEAF_DECAY).twilightforest$add(TFBlocks.HUGE_STALK.unwrapKey().orElseThrow(), TFBlocks.BROWN_THORNS.unwrapKey().orElseThrow(), TFBlocks.GREEN_THORNS.unwrapKey().orElseThrow());
		this.tag(BlockTags.SUPPORTS_CROPS).add(TFBlocks.UBEROUS_SOIL.unwrapKey().orElseThrow());
		this.tag(BlockTags.SUPPORTS_BIG_DRIPLEAF).add(TFBlocks.UBEROUS_SOIL.unwrapKey().orElseThrow());
		this.tag(BlockTags.OVERRIDES_MUSHROOM_LIGHT_REQUIREMENT).add(TFBlocks.UBEROUS_SOIL.unwrapKey().orElseThrow());
		this.tag(BlockTags.INVALID_SPAWN_INSIDE).twilightforest$add(TFBlocks.TWILIGHT_PORTAL.unwrapKey().orElseThrow());
		this.tag(BlockTags.REPLACEABLE).addAll(
			BuiltInRegistries.BLOCK.stream()
				.filter(b -> BuiltInRegistries.BLOCK.getKey(b).getNamespace().equals(TFCommon.ID))
				.filter(b -> b.defaultBlockState().canBeReplaced())
				.map(b -> BuiltInRegistries.BLOCK.getResourceKey(b).orElseThrow())
				.toList()
		);
		this.tag(BlockTags.ENCHANTMENT_POWER_PROVIDER).add(TFBlocks.CANOPY_BOOKSHELF.unwrapKey().orElseThrow());

		this.tag(ConventionalBlockTags.RELOCATION_NOT_SUPPORTED).twilightforest$add(TFBlocks.TWILIGHT_PORTAL.unwrapKey().orElseThrow(), TFBlocks.STRONGHOLD_SHIELD.unwrapKey().orElseThrow(),
			TFBlocks.TIME_LOG_CORE.unwrapKey().orElseThrow(), TFBlocks.TRANSFORMATION_LOG_CORE.unwrapKey().orElseThrow(),
			TFBlocks.MINING_LOG_CORE.unwrapKey().orElseThrow(), TFBlocks.SORTING_LOG_CORE.unwrapKey().orElseThrow(),
			TFBlocks.ANTIBUILDER.unwrapKey().orElseThrow(), TFBlocks.BUILT_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.FAKE_DIAMOND.unwrapKey().orElseThrow(), TFBlocks.FAKE_GOLD.unwrapKey().orElseThrow(),
			TFBlocks.REACTOR_DEBRIS.unwrapKey().orElseThrow(), TFBlocks.LOCKED_VANISHING_BLOCK.unwrapKey().orElseThrow(), TFBlocks.VANISHING_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.UNBREAKABLE_VANISHING_BLOCK.unwrapKey().orElseThrow(), TFBlocks.REAPPEARING_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.BEANSTALK_GROWER.unwrapKey().orElseThrow(), TFBlocks.GIANT_COBBLESTONE.unwrapKey().orElseThrow(),
			TFBlocks.GIANT_LOG.unwrapKey().orElseThrow(), TFBlocks.GIANT_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.GIANT_OBSIDIAN.unwrapKey().orElseThrow(), TFBlocks.BROWN_THORNS.unwrapKey().orElseThrow(),
			TFBlocks.GREEN_THORNS.unwrapKey().orElseThrow(), TFBlocks.BURNT_THORNS.unwrapKey().orElseThrow(),
			TFBlocks.PINK_FORCE_FIELD.unwrapKey().orElseThrow(), TFBlocks.ORANGE_FORCE_FIELD.unwrapKey().orElseThrow(),
			TFBlocks.GREEN_FORCE_FIELD.unwrapKey().orElseThrow(), TFBlocks.BLUE_FORCE_FIELD.unwrapKey().orElseThrow(),
			TFBlocks.VIOLET_FORCE_FIELD.unwrapKey().orElseThrow(), TFBlocks.FINAL_BOSS_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.NAGA_BOSS_SPAWNER.unwrapKey().orElseThrow(), TFBlocks.LICH_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.MINOSHROOM_BOSS_SPAWNER.unwrapKey().orElseThrow(), TFBlocks.HYDRA_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.KNIGHT_PHANTOM_BOSS_SPAWNER.unwrapKey().orElseThrow(), TFBlocks.UR_GHAST_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.ALPHA_YETI_BOSS_SPAWNER.unwrapKey().orElseThrow(), TFBlocks.SNOW_QUEEN_BOSS_SPAWNER.unwrapKey().orElseThrow());
		this.tag(ConventionalBlockTags.SKULLS).twilightforest$add(
			TFBlocks.SKELETON_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.SKELETON_WALL_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.WITHER_SKELE_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.WITHER_SKELE_WALL_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.PLAYER_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.PLAYER_WALL_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.ZOMBIE_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.ZOMBIE_WALL_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.CREEPER_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.CREEPER_WALL_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.PIGLIN_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFBlocks.PIGLIN_WALL_SKULL_CANDLE.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.HOLLOW_LOGS_HORIZONTAL).twilightforest$add(
			TFBlocks.HOLLOW_OAK_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_SPRUCE_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_BIRCH_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_JUNGLE_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_ACACIA_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_DARK_OAK_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_CRIMSON_STEM_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_WARPED_STEM_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_VANGROVE_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_CHERRY_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_PALE_OAK_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_POPLAR_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_CANOPY_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_MANGROVE_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_DARK_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_TIME_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_TRANSFORMATION_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_MINING_LOG_HORIZONTAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_SORTING_LOG_HORIZONTAL.unwrapKey().orElseThrow()
		);

		this.tag(TFBlockTags.HOLLOW_LOGS_VERTICAL).twilightforest$add(
			TFBlocks.HOLLOW_OAK_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_SPRUCE_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_BIRCH_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_JUNGLE_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_ACACIA_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_DARK_OAK_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_CRIMSON_STEM_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_WARPED_STEM_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_VANGROVE_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_CHERRY_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_PALE_OAK_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_POPLAR_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_CANOPY_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_MANGROVE_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_DARK_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_TIME_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_TRANSFORMATION_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_MINING_LOG_VERTICAL.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_SORTING_LOG_VERTICAL.unwrapKey().orElseThrow()
		);

		this.tag(TFBlockTags.HOLLOW_LOGS_CLIMBABLE).twilightforest$add(
			TFBlocks.HOLLOW_OAK_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_SPRUCE_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_BIRCH_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_JUNGLE_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_ACACIA_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_DARK_OAK_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_CRIMSON_STEM_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_WARPED_STEM_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_VANGROVE_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_CHERRY_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_PALE_OAK_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_POPLAR_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_CANOPY_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_MANGROVE_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_DARK_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_TIME_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_TRANSFORMATION_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_MINING_LOG_CLIMBABLE.unwrapKey().orElseThrow(),
			TFBlocks.HOLLOW_SORTING_LOG_CLIMBABLE.unwrapKey().orElseThrow()
		);

		this.tag(TFBlockTags.HOLLOW_LOGS).twilightforest$addTags(TFBlockTags.HOLLOW_LOGS_HORIZONTAL, TFBlockTags.HOLLOW_LOGS_VERTICAL, TFBlockTags.HOLLOW_LOGS_CLIMBABLE);



		this.tag(TFBlockTags.MAZESTONE).add(
			TFBlocks.MAZESTONE.unwrapKey().orElseThrow(), TFBlocks.MAZESTONE_BRICK.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_MAZESTONE.unwrapKey().orElseThrow(), TFBlocks.MOSSY_MAZESTONE.unwrapKey().orElseThrow(),
			TFBlocks.CUT_MAZESTONE.unwrapKey().orElseThrow(), TFBlocks.DECORATIVE_MAZESTONE.unwrapKey().orElseThrow(),
			TFBlocks.MAZESTONE_MOSAIC.unwrapKey().orElseThrow(), TFBlocks.MAZESTONE_BORDER.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.CASTLE_BLOCKS).twilightforest$add(
			TFBlocks.CASTLE_BRICK.unwrapKey().orElseThrow(), TFBlocks.WORN_CASTLE_BRICK.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_CASTLE_BRICK.unwrapKey().orElseThrow(), TFBlocks.MOSSY_CASTLE_BRICK.unwrapKey().orElseThrow(),
			TFBlocks.CASTLE_ROOF_TILE.unwrapKey().orElseThrow(), TFBlocks.THICK_CASTLE_BRICK.unwrapKey().orElseThrow(),
			TFBlocks.BOLD_CASTLE_BRICK_TILE.unwrapKey().orElseThrow(), TFBlocks.BOLD_CASTLE_BRICK_PILLAR.unwrapKey().orElseThrow(),
			TFBlocks.ENCASED_CASTLE_BRICK_TILE.unwrapKey().orElseThrow(), TFBlocks.ENCASED_CASTLE_BRICK_PILLAR.unwrapKey().orElseThrow(),
			TFBlocks.CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(), TFBlocks.WORN_CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(), TFBlocks.MOSSY_CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.ENCASED_CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(), TFBlocks.BOLD_CASTLE_BRICK_STAIRS.unwrapKey().orElseThrow(),
			TFBlocks.PINK_CASTLE_RUNE_BRICK.unwrapKey().orElseThrow(), TFBlocks.YELLOW_CASTLE_RUNE_BRICK.unwrapKey().orElseThrow(),
			TFBlocks.BLUE_CASTLE_RUNE_BRICK.unwrapKey().orElseThrow(), TFBlocks.VIOLET_CASTLE_RUNE_BRICK.unwrapKey().orElseThrow(),
			TFBlocks.PINK_CASTLE_DOOR.unwrapKey().orElseThrow(), TFBlocks.YELLOW_CASTLE_DOOR.unwrapKey().orElseThrow(),
			TFBlocks.BLUE_CASTLE_DOOR.unwrapKey().orElseThrow(), TFBlocks.VIOLET_CASTLE_DOOR.unwrapKey().orElseThrow()
		);

		this.tag(TFBlockTags.MAZEBREAKER_ACCELERATED).addTag(TFBlockTags.MAZESTONE).addTag(TFBlockTags.CASTLE_BLOCKS);
		this.tag(TFBlockTags.PORTAL_POOL).add(BlockIds.WATER);

		//GUIDELINE: The portal frame requires dirt. The blocks we use are all essentially that with their nature unchanged (e.g unlike Mud) and remain similar-looking.
		this.tag(TFBlockTags.PORTAL_EDGE).add(BlockItemIds.FARMLAND.block()).forceAddTag(BlockTags.DIRT).forceAddTag(BlockTags.GRASS_BLOCKS);

		//GUIDELINE: Organic vegetation. No vegetation from alien, hostile worlds like the Nether or End.
		//Vegetation from dimensions more similar to the Overworld (e.g. The Aether, Tropics, etc.) would logically work.
		//Must be placed on top of the frame blocks and/or supported by them (e.g. no Cocoa Beans that float above it/are grown from another block).
		this.tag(TFBlockTags.PORTAL_DECO).add(
				BlockItemIds.BAMBOO.block(), BlockIds.BAMBOO_SAPLING,
				BlockItemIds.SHORT_GRASS.block(), BlockItemIds.TALL_GRASS.block(),
				BlockItemIds.FERN.block(), BlockItemIds.LARGE_FERN.block(),
				BlockItemIds.DEAD_BUSH.block(), BlockItemIds.BUSH.block(), BlockItemIds.FIREFLY_BUSH.block(),
				BlockItemIds.SUGAR_CANE.block(),
				BlockItemIds.SWEET_BERRY_CROP.block(),
				BlockItemIds.GLOW_LICHEN.block(),
				BlockItemIds.RED_MUSHROOM.block(), BlockItemIds.BROWN_MUSHROOM.block(),
				BlockIds.ATTACHED_MELON_STEM, BlockIds.ATTACHED_PUMPKIN_STEM,
				BlockItemIds.PINK_PETALS.block(), BlockItemIds.WILDFLOWERS.block(),
				BlockItemIds.LEAF_LITTER.block(),
				BlockItemIds.SHORT_DRY_GRASS.block(), BlockItemIds.TALL_DRY_GRASS.block(),
				BlockItemIds.BIG_DRIPLEAF.block(), BlockIds.BIG_DRIPLEAF_STEM,
				BlockItemIds.SMALL_DRIPLEAF.block(),
				TFBlocks.FIDDLEHEAD.unwrapKey().orElseThrow(),
				TFBlocks.MOSS_PATCH.unwrapKey().orElseThrow(),
				TFBlocks.MAYAPPLE.unwrapKey().orElseThrow(),
				TFBlocks.CLOVER_PATCH.unwrapKey().orElseThrow(),
				TFBlocks.MUSHGLOOM.unwrapKey().orElseThrow(),
				TFBlocks.FALLEN_LEAVES.unwrapKey().orElseThrow(),
				TFBlocks.GIANT_LEAVES.unwrapKey().orElseThrow(),
				TFBlocks.HARDENED_DARK_LEAVES.unwrapKey().orElseThrow(),
				TFBlocks.RASPBERRY_BUSH.unwrapKey().orElseThrow(),
				TFBlocks.BLACKBERRY_BUSH.unwrapKey().orElseThrow(),
				TFBlocks.BLUEBERRY_BUSH.unwrapKey().orElseThrow(),
				TFBlocks.MALOBERRY_BUSH.unwrapKey().orElseThrow(),
				TFBlocks.COPPER_OREBERRY_BUSH.unwrapKey().orElseThrow(),
				TFBlocks.IRON_OREBERRY_BUSH.unwrapKey().orElseThrow(),
				TFBlocks.GOLD_OREBERRY_BUSH.unwrapKey().orElseThrow(),
				TFBlocks.ESSENCE_OREBERRY_BUSH.unwrapKey().orElseThrow()
			).forceAddTag(BlockTags.FLOWERS).forceAddTag(BlockTags.LEAVES).forceAddTag(BlockItemTags.SAPLINGS.block()).forceAddTag(BlockTags.CROPS);

		this.tag(TFBlockTags.GENERATED_PORTAL_DECO)
			.add(BlockItemIds.BROWN_MUSHROOM.block(), BlockItemIds.RED_MUSHROOM.block(),
				BlockItemIds.SHORT_GRASS.block(), BlockItemIds.FERN.block(),
				BlockItemIds.BLUE_ORCHID.block(), BlockItemIds.AZURE_BLUET.block(),
				BlockItemIds.LILY_OF_THE_VALLEY.block(), BlockItemIds.OXEYE_DAISY.block(),
				BlockItemIds.ALLIUM.block(), BlockItemIds.CORNFLOWER.block(),
				BlockItemIds.WHITE_TULIP.block(), BlockItemIds.PINK_TULIP.block(),
				BlockItemIds.ORANGE_TULIP.block(), BlockItemIds.RED_TULIP.block(),
				TFBlocks.MUSHGLOOM.unwrapKey().orElseThrow(),
				TFBlocks.MAYAPPLE.unwrapKey().orElseThrow(),
				TFBlocks.FIDDLEHEAD.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.DARK_TOWER_ALLOWED_POTS)
			.twilightforest$add(TFBlocks.POTTED_TWILIGHT_OAK_SAPLING.unwrapKey().orElseThrow(), TFBlocks.POTTED_CANOPY_SAPLING.unwrapKey().orElseThrow(), TFBlocks.POTTED_MANGROVE_SAPLING.unwrapKey().orElseThrow(),
				TFBlocks.POTTED_DARKWOOD_SAPLING.unwrapKey().orElseThrow(), TFBlocks.POTTED_RAINBOW_OAK_SAPLING.unwrapKey().orElseThrow(), TFBlocks.POTTED_MAYAPPLE.unwrapKey().orElseThrow(),
				TFBlocks.POTTED_FIDDLEHEAD.unwrapKey().orElseThrow(), TFBlocks.POTTED_MUSHGLOOM.unwrapKey().orElseThrow())
			.add(BlockItemIds.FLOWER_POT.block(), BlockIds.POTTED_POPPY, BlockIds.POTTED_BLUE_ORCHID, BlockIds.POTTED_ALLIUM, BlockIds.POTTED_AZURE_BLUET,
				BlockIds.POTTED_RED_TULIP, BlockIds.POTTED_ORANGE_TULIP, BlockIds.POTTED_WHITE_TULIP, BlockIds.POTTED_PINK_TULIP,
				BlockIds.POTTED_OXEYE_DAISY, BlockIds.POTTED_DANDELION, BlockIds.POTTED_OAK_SAPLING, BlockIds.POTTED_SPRUCE_SAPLING,
				BlockIds.POTTED_BIRCH_SAPLING, BlockIds.POTTED_JUNGLE_SAPLING, BlockIds.POTTED_ACACIA_SAPLING, BlockIds.POTTED_DARK_OAK_SAPLING,
				BlockIds.POTTED_RED_MUSHROOM, BlockIds.POTTED_BROWN_MUSHROOM, BlockIds.POTTED_DEAD_BUSH, BlockIds.POTTED_FERN,
				BlockIds.POTTED_CACTUS, BlockIds.POTTED_CORNFLOWER, BlockIds.POTTED_LILY_OF_THE_VALLEY, BlockIds.POTTED_WITHER_ROSE,
				BlockIds.POTTED_BAMBOO, BlockIds.POTTED_CRIMSON_FUNGUS, BlockIds.POTTED_WARPED_FUNGUS, BlockIds.POTTED_CRIMSON_ROOTS,
				BlockIds.POTTED_WARPED_ROOTS, BlockIds.POTTED_AZALEA_BUSH, BlockIds.POTTED_FLOWERING_AZALEA_BUSH, BlockIds.POTTED_MANGROVE_PROPAGULE,
				BlockIds.POTTED_CHERRY_SAPLING, BlockIds.POTTED_TORCHFLOWER);

		this.tag(TFBlockTags.TROPHY_PEDESTAL_ACTIVATION_BLOCKS)
			.twilightforest$add(TFBlocks.NAGA_TROPHY.unwrapKey().orElseThrow(), TFBlocks.NAGA_WALL_TROPHY.unwrapKey().orElseThrow())
			.twilightforest$add(TFBlocks.LICH_TROPHY.unwrapKey().orElseThrow(), TFBlocks.LICH_WALL_TROPHY.unwrapKey().orElseThrow())
			.twilightforest$add(TFBlocks.MINOSHROOM_TROPHY.unwrapKey().orElseThrow(), TFBlocks.MINOSHROOM_WALL_TROPHY.unwrapKey().orElseThrow())
			.twilightforest$add(TFBlocks.HYDRA_TROPHY.unwrapKey().orElseThrow(), TFBlocks.HYDRA_WALL_TROPHY.unwrapKey().orElseThrow())
			.twilightforest$add(TFBlocks.KNIGHT_PHANTOM_TROPHY.unwrapKey().orElseThrow(), TFBlocks.KNIGHT_PHANTOM_WALL_TROPHY.unwrapKey().orElseThrow())
			.twilightforest$add(TFBlocks.UR_GHAST_TROPHY.unwrapKey().orElseThrow(), TFBlocks.UR_GHAST_WALL_TROPHY.unwrapKey().orElseThrow())
			.twilightforest$add(TFBlocks.ALPHA_YETI_TROPHY.unwrapKey().orElseThrow(), TFBlocks.ALPHA_YETI_WALL_TROPHY.unwrapKey().orElseThrow())
			.twilightforest$add(TFBlocks.SNOW_QUEEN_TROPHY.unwrapKey().orElseThrow(), TFBlocks.SNOW_QUEEN_WALL_TROPHY.unwrapKey().orElseThrow())
			.twilightforest$add(TFBlocks.QUEST_RAM_TROPHY.unwrapKey().orElseThrow(), TFBlocks.QUEST_RAM_WALL_TROPHY.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.FIRE_JET_FUEL).add(BlockIds.LAVA);
		this.tag(TFBlockTags.ICE_BOMB_REPLACEABLES)
			.add(TFBlocks.MAYAPPLE.unwrapKey().orElseThrow(), TFBlocks.FIDDLEHEAD.unwrapKey().orElseThrow(), BlockItemIds.SHORT_GRASS.block(), BlockItemIds.TALL_GRASS.block(), BlockItemIds.FERN.block(), BlockItemIds.LARGE_FERN.block())
			.forceAddTag(BlockTags.FLOWERS);

		this.tag(TFBlockTags.PLANTS_HANG_ON)
			.forceAddTag(BlockTags.SUBSTRATE_OVERWORLD)
			.add(BlockItemIds.MOSS_BLOCK.block(), TFBlocks.MANGROVE_ROOT.unwrapKey().orElseThrow(), TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(), TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.OREBERRY_BUSHES_SURVIVE)
				.forceAddTag(ConventionalBlockItemTags.STONES.block())
				.forceAddTag(BlockTags.STONE_BRICKS)
				.forceAddTag(ConventionalBlockItemTags.ORES_IN_GROUND_STONE.block())
				.forceAddTag(ConventionalBlockItemTags.ORES_IN_GROUND_DEEPSLATE.block())
				.forceAddTag(ConventionalBlockItemTags.ORES_IN_GROUND_NETHERRACK.block())
				.forceAddTag(ConventionalBlockItemTags.COBBLESTONES.block())
				.forceAddTag(ConventionalBlockItemTags.NETHERRACKS.block())
				.add(TFBlocks.GIANT_COBBLESTONE.unwrapKey().orElseThrow())
				.add(BlockItemIds.POLISHED_ANDESITE.block())
				.add(BlockItemIds.POLISHED_DIORITE.block())
				.add(BlockItemIds.POLISHED_GRANITE.block())
				.add(BlockItemIds.SMOOTH_STONE.block())
				.add(BlockItemIds.INFESTED_CHISELED_STONE_BRICKS.block())
				.add(BlockItemIds.INFESTED_CRACKED_STONE_BRICKS.block())
				.add(BlockItemIds.INFESTED_MOSSY_STONE_BRICKS.block())
				.add(BlockItemIds.INFESTED_STONE_BRICKS.block());

		this.tag(TFBlockTags.TF_BERRY_BUSHES_REPLACE)
				.forceAddTag(BlockTags.REPLACEABLE)
				.forceAddTag(BlockTags.FLOWERS)
				.add(TFBlocks.MAYAPPLE.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.TF_BERRY_BUSHES_SURVIVE)
				.forceAddTag(BlockTags.SUBSTRATE_OVERWORLD)
				.add(BlockItemIds.SNOW_BLOCK.block());

		this.tag(TFBlockTags.DARK_TOWER_BERRY_BUSHES_SURVIVE)
				.forceAddTag(ConventionalBlockItemTags.NETHERRACKS.block())
				.forceAddTag(ConventionalBlockItemTags.ORES_IN_GROUND_NETHERRACK.block())
				.add(BlockItemIds.BLACKSTONE.block())
				.add(BlockItemIds.SOUL_SAND.block())
				.add(BlockItemIds.SOUL_SOIL.block());

		this.tag(TFBlockTags.DARK_TOWER_BERRY_BUSHES_DIE)
				.forceAddTag(BlockTags.NYLIUM);

		this.tag(TFBlockTags.COMMON_PROTECTIONS).add( // For any blocks that absolutely should not be meddled with
			TFBlocks.NAGA_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.LICH_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.MINOSHROOM_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.HYDRA_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.KNIGHT_PHANTOM_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.UR_GHAST_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.ALPHA_YETI_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.SNOW_QUEEN_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.FINAL_BOSS_BOSS_SPAWNER.unwrapKey().orElseThrow(),
			TFBlocks.STRONGHOLD_SHIELD.unwrapKey().orElseThrow(),
			TFBlocks.UNBREAKABLE_VANISHING_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.LOCKED_VANISHING_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.PINK_FORCE_FIELD.unwrapKey().orElseThrow(),
			TFBlocks.ORANGE_FORCE_FIELD.unwrapKey().orElseThrow(),
			TFBlocks.GREEN_FORCE_FIELD.unwrapKey().orElseThrow(),
			TFBlocks.BLUE_FORCE_FIELD.unwrapKey().orElseThrow(),
			TFBlocks.VIOLET_FORCE_FIELD.unwrapKey().orElseThrow(),
			TFBlocks.SKULL_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.KEEPSAKE_CASKET.unwrapKey().orElseThrow(),
			TFBlocks.TROPHY_PEDESTAL.unwrapKey().orElseThrow()
		).add( // [VanillaCopy] WITHER_IMMUNE - Do NOT include that tag in this tag
			BlockItemIds.BARRIER.block(),
			BlockItemIds.BEDROCK.block(),
			BlockIds.END_PORTAL,
			BlockItemIds.END_PORTAL_FRAME.block(),
			BlockIds.END_GATEWAY,
			BlockItemIds.COMMAND_BLOCK.block(),
			BlockItemIds.REPEATING_COMMAND_BLOCK.block(),
			BlockItemIds.CHAIN_COMMAND_BLOCK.block(),
			BlockItemIds.STRUCTURE_BLOCK.block(),
			BlockItemIds.JIGSAW.block(),
			BlockIds.MOVING_PISTON,
			BlockItemIds.LIGHT.block(),
			BlockItemIds.REINFORCED_DEEPSLATE.block()
		);

		this.tag(TFBlockTags.CARMINITE_REACTOR_IMMUNE).addTag(TFBlockTags.COMMON_PROTECTIONS);
		this.tag(TFBlockTags.CARMINITE_REACTOR_ORES).add(BlockItemIds.NETHER_QUARTZ_ORE.block(), BlockItemIds.NETHER_GOLD_ORE.block());
		this.tag(TFBlockTags.DEADROCK).add(TFBlocks.DEADROCK.unwrapKey().orElseThrow(), TFBlocks.CRACKED_DEADROCK.unwrapKey().orElseThrow(), TFBlocks.WEATHERED_DEADROCK.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.ANNIHILATION_INCLUSIONS) // This is NOT a blacklist! This is a whitelist
			.add(BlockIds.NETHER_PORTAL)
			.addTag(TFBlockTags.DEADROCK)
			.add(TFBlocks.CASTLE_BRICK.unwrapKey().orElseThrow(), TFBlocks.THICK_CASTLE_BRICK.unwrapKey().orElseThrow(), TFBlocks.MOSSY_CASTLE_BRICK.unwrapKey().orElseThrow(), TFBlocks.CASTLE_ROOF_TILE.unwrapKey().orElseThrow(), TFBlocks.WORN_CASTLE_BRICK.unwrapKey().orElseThrow())
			.add(TFBlocks.BLUE_CASTLE_RUNE_BRICK.unwrapKey().orElseThrow(), TFBlocks.VIOLET_CASTLE_RUNE_BRICK.unwrapKey().orElseThrow(), TFBlocks.YELLOW_CASTLE_RUNE_BRICK.unwrapKey().orElseThrow(), TFBlocks.PINK_CASTLE_RUNE_BRICK.unwrapKey().orElseThrow())
			.add(TFBlocks.PINK_FORCE_FIELD.unwrapKey().orElseThrow(), TFBlocks.ORANGE_FORCE_FIELD.unwrapKey().orElseThrow(), TFBlocks.GREEN_FORCE_FIELD.unwrapKey().orElseThrow(), TFBlocks.BLUE_FORCE_FIELD.unwrapKey().orElseThrow(), TFBlocks.VIOLET_FORCE_FIELD.unwrapKey().orElseThrow())
			.add(TFBlocks.BROWN_THORNS.unwrapKey().orElseThrow(), TFBlocks.GREEN_THORNS.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.ANTIBUILDER_IGNORES).twilightforest$add(
			BlockItemIds.REDSTONE_LAMP.block(),
			BlockItemIds.TNT.block(),
			BlockIds.WATER,
			TFBlocks.ANTIBUILDER.unwrapKey().orElseThrow(),
			TFBlocks.CARMINITE_BUILDER.unwrapKey().orElseThrow(),
			TFBlocks.BUILT_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.REACTOR_DEBRIS.unwrapKey().orElseThrow(),
			TFBlocks.CARMINITE_REACTOR.unwrapKey().orElseThrow(),
			TFBlocks.REAPPEARING_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.GHAST_TRAP.unwrapKey().orElseThrow(),
			TFBlocks.FAKE_DIAMOND.unwrapKey().orElseThrow(),
			TFBlocks.FAKE_GOLD.unwrapKey().orElseThrow()
		).addTag(TFBlockTags.COMMON_PROTECTIONS)/*.addOptional(Identifier.parse("gravestone:gravestone"))*/; //TODO: Restore

		this.tag(TFBlockTags.STRUCTURE_BANNED_INTERACTIONS).add(BlockItemIds.LEVER.block()).add(TFBlocks.ANTIBUILDER.unwrapKey().orElseThrow()).forceAddTag(BlockTags.BUTTONS).forceAddTag(ConventionalBlockItemTags.CHESTS.block());

		// TODO add more grave mods to this list
		this.tag(TFBlockTags.PROGRESSION_ALLOW_BREAKING)
			.add(TFBlocks.SKULL_CHEST.unwrapKey().orElseThrow())
			.add(TFBlocks.KEEPSAKE_CASKET.unwrapKey().orElseThrow())
			/*.addOptional(Identifier.fromNamespaceAndPath("gravestone", "gravestone"))*/;

		this.tag(TFBlockTags.CANNOT_TROLL_CAVE_HOLLOW)
			.add(BlockItemIds.RED_MUSHROOM_BLOCK.block())
			.add(BlockItemIds.BROWN_MUSHROOM_BLOCK.block())
			.add(TFBlocks.HUGE_MUSHGLOOM.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.ORE_MAGNET_SAFE_REPLACE_BLOCK)
			.forceAddTag(BlockTags.SUBSTRATE_OVERWORLD)
			.forceAddTag(ConventionalBlockItemTags.GRAVELS.block())
			.forceAddTag(ConventionalBlockItemTags.SANDS.block())
			.forceAddTag(BlockTags.NYLIUM)
			.forceAddTag(BlockTags.BASE_STONE_OVERWORLD)
			.forceAddTag(BlockTags.BASE_STONE_NETHER)
			.forceAddTag(ConventionalBlockItemTags.END_STONES.block())
			.forceAddTag(BlockTags.DEEPSLATE_ORE_REPLACEABLES)
			.forceAddTag(BlockTags.STONE_ORE_REPLACEABLES)
			.addTag(TFBlockTags.ROOT_GROUND
		);

		this.tag(TFBlockTags.ORE_MAGNET_IGNORE).forceAddTag(BlockItemTags.COAL_ORES.block());
		this.tag(TFBlockTags.MINING_CORE_EXCLUDED).forceAddTag(BlockItemTags.COAL_ORES.block());
		this.tag(TFBlockTags.ROOT_GROUND).add(TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.ROOT_ORES).add(TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.TF_CHESTS).twilightforest$add(
			TFBlocks.TWILIGHT_OAK_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.DARK_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TIME_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.MINING_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_CHEST.unwrapKey().orElseThrow());

		// For anything that permits replacement during Worldgen
		this.tag(TFBlockTags.WORLDGEN_REPLACEABLES).forceAddTag(BlockTags.LUSH_GROUND_REPLACEABLE).forceAddTag(BlockTags.REPLACEABLE_BY_TREES);
		this.tag(TFBlockTags.ROOT_TRACE_SKIP).forceAddTag(BlockTags.LOGS).twilightforest$add(TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(), TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow(), TFBlocks.MANGROVE_ROOT.unwrapKey().orElseThrow(), TFBlocks.TIME_WOOD.unwrapKey().orElseThrow()).twilightforest$addTags(BlockTags.FEATURES_CANNOT_REPLACE);
		this.tag(TFBlockTags.DRUID_PROJECTILE_REPLACEABLE).forceAddTag(BlockTags.LEAVES).forceAddTag(BlockTags.LOGS).forceAddTag(BlockTags.PLANKS).forceAddTag(BlockTags.REPLACEABLE_BY_TREES).forceAddTag(BlockTags.LUSH_GROUND_REPLACEABLE).forceAddTag(BlockTags.SCULK_REPLACEABLE).forceAddTag(ConventionalBlockItemTags.ORES.block());
		this.tag(TFBlockTags.HUGE_MUSHGLOOM_PLACEABLE).forceAddTag(BlockTags.SUBSTRATE_OVERWORLD).add(BlockItemIds.MYCELIUM.block()).add(BlockItemIds.PODZOL.block()).add(BlockItemIds.CRIMSON_NYLIUM.block()).add(BlockItemIds.WARPED_NYLIUM.block());
		this.tag(TFBlockTags.TIME_CORE_EXCLUDED).add(BlockIds.NETHER_PORTAL);
		this.tag(TFBlockTags.ORE_METER_TARGETABLE)
			.forceAddTag(ConventionalBlockItemTags.ORES.block())
			.forceAddTag(BlockTags.BASE_STONE_OVERWORLD)
			.forceAddTag(BlockTags.BASE_STONE_NETHER)
			.forceAddTag(BlockTags.SUBSTRATE_OVERWORLD)
			.forceAddTag(ConventionalBlockItemTags.SANDS.block())
			.forceAddTag(ConventionalBlockItemTags.SANDSTONE_BLOCKS.block())
			.forceAddTag(BlockTags.TERRACOTTA)
			.forceAddTag(ConventionalBlockItemTags.GRAVELS.block())
			.forceAddTag(BlockTags.NYLIUM)
			.forceAddTag(TFBlockTags.ROOT_ORES)
			.add(BlockItemIds.BUDDING_AMETHYST.block())
			.add(BlockItemIds.CALCITE.block())
			.add(BlockItemIds.SOUL_SAND.block())
			.add(BlockItemIds.SOUL_SOIL.block());

		this.tag(TFBlockTags.PENGUINS_SPAWNABLE_ON).forceAddTag(BlockTags.ICE);
		this.tag(TFBlockTags.GIANTS_SPAWNABLE_ON).addTag(TFBlockTags.CLOUDS);
		this.tag(TFBlockTags.SUPPORTS_STALAGMITES).addTag(TFBlockTags.DEADROCK).add(BlockItemIds.PACKED_ICE.block());
		// OVERWORLD_CARVER_REPLACEABLES no longer exists, so we're just filling this list with what the vanilla tag had prior to removal
		tag(TFBlockTags.CARVER_REPLACEABLES)
			.forceAddTag(BlockTags.BASE_STONE_OVERWORLD).forceAddTag(BlockTags.SUBSTRATE_OVERWORLD).forceAddTag(BlockTags.SAND).forceAddTag(BlockTags.TERRACOTTA).forceAddTag(BlockTags.IRON_ORES).forceAddTag(BlockTags.COPPER_ORES).forceAddTag(BlockTags.SNOW)
			.add(
				BlockIds.WATER,
				BlockItemIds.GRAVEL.block(),
				BlockItemIds.SUSPICIOUS_GRAVEL.block(),
				BlockItemIds.SANDSTONE.block(),
				BlockItemIds.RED_SANDSTONE.block(),
				BlockItemIds.CALCITE.block(),
				BlockItemIds.PACKED_ICE.block(),
				BlockItemIds.RAW_IRON_BLOCK.block(),
				BlockItemIds.RAW_COPPER_BLOCK.block(),
				BlockItemIds.CINNABAR.block(),
				BlockItemIds.SULFUR.block(),
				BlockItemIds.POTENT_SULFUR.block(),
				BlockItemIds.SNOW_BLOCK.block(),
				TFBlocks.TROLLSTEINN.unwrapKey().orElseThrow()
			);
		this.tag(TFBlockTags.MINEABLE_WITH_BLOCK_AND_CHAIN).twilightforest$addTags(BlockTags.MINEABLE_WITH_PICKAXE, BlockTags.MINEABLE_WITH_AXE, BlockTags.MINEABLE_WITH_SHOVEL, BlockTags.MINEABLE_WITH_HOE);
		this.tag(TFBlockTags.BLOCK_AND_CHAIN_NEVER_BREAKS).twilightforest$addTags(TFBlockTags.MAZESTONE, TFBlockTags.CASTLE_BLOCKS, TFBlockTags.DEADROCK, BlockTags.WITHER_IMMUNE)
			.add(TFBlocks.TIME_LOG_CORE.unwrapKey().orElseThrow(), TFBlocks.TRANSFORMATION_LOG_CORE.unwrapKey().orElseThrow(), TFBlocks.MINING_LOG_CORE.unwrapKey().orElseThrow(), TFBlocks.SORTING_LOG_CORE.unwrapKey().orElseThrow())
			.add(TFBlocks.GIANT_OBSIDIAN.unwrapKey().orElseThrow());

		this.tag(TFBlockTags.SMALL_LAKES_DONT_REPLACE).forceAddTag(BlockTags.FEATURES_CANNOT_REPLACE).forceAddTag(BlockTags.LOGS).forceAddTag(BlockTags.LEAVES)
			.add(TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(), TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow(), BlockItemIds.MUSHROOM_STEM.block());

		this.tag(BlockTags.BLOCKS_MOTION_NO_LEAVES)
			.addTag(TFBlockTags.MAZESTONE)
			.addTag(TFBlockTags.DEADROCK)
			.twilightforest$add(
				TFBlocks.HEDGE.unwrapKey().orElseThrow(),
				TFBlocks.MASON_JAR.unwrapKey().orElseThrow(),
				TFBlocks.FIREFLY_JAR.unwrapKey().orElseThrow(),
				TFBlocks.FIREFLY_SPAWNER.unwrapKey().orElseThrow(),
				TFBlocks.CICADA_JAR.unwrapKey().orElseThrow(),
				TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(),
				TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow(),
				TFBlocks.UNCRAFTING_TABLE.unwrapKey().orElseThrow(),
				TFBlocks.SMOKER.unwrapKey().orElseThrow(),
				TFBlocks.ENCASED_SMOKER.unwrapKey().orElseThrow(),
				TFBlocks.FIRE_JET.unwrapKey().orElseThrow(),
				TFBlocks.ENCASED_FIRE_JET.unwrapKey().orElseThrow(),
				TFBlocks.CANOPY_WINDOW.unwrapKey().orElseThrow(),
				TFBlocks.CANOPY_WINDOW_PANE.unwrapKey().orElseThrow(),
				TFBlocks.SINISTER_SPAWNER.unwrapKey().orElseThrow(),
				TFBlocks.BRAZIER.unwrapKey().orElseThrow(),
				TFBlocks.NAGASTONE_HEAD.unwrapKey().orElseThrow(),
				TFBlocks.NAGASTONE.unwrapKey().orElseThrow(),
				TFBlocks.SPIRAL_BRICKS.unwrapKey().orElseThrow(),
				TFBlocks.ETCHED_NAGASTONE.unwrapKey().orElseThrow(),
				TFBlocks.NAGASTONE_PILLAR.unwrapKey().orElseThrow(),
				TFBlocks.MOSSY_ETCHED_NAGASTONE.unwrapKey().orElseThrow(),
				TFBlocks.MOSSY_NAGASTONE_PILLAR.unwrapKey().orElseThrow(),
				TFBlocks.CRACKED_ETCHED_NAGASTONE.unwrapKey().orElseThrow(),
				TFBlocks.CRACKED_NAGASTONE_PILLAR.unwrapKey().orElseThrow(),
				TFBlocks.TWISTED_STONE.unwrapKey().orElseThrow(),
				TFBlocks.TWISTED_STONE_PILLAR.unwrapKey().orElseThrow(),
				TFBlocks.SKULL_CHEST.unwrapKey().orElseThrow(),
				TFBlocks.KEEPSAKE_CASKET.unwrapKey().orElseThrow(),
				TFBlocks.BOLD_STONE_PILLAR.unwrapKey().orElseThrow(),
				TFBlocks.CHISELED_CANOPY_BOOKSHELF.unwrapKey().orElseThrow(),
				TFBlocks.TERRORCOTTA_ARCS.unwrapKey().orElseThrow(),
				TFBlocks.TERRORCOTTA_CURVES.unwrapKey().orElseThrow(),
				TFBlocks.TERRORCOTTA_LINES.unwrapKey().orElseThrow(),
				TFBlocks.MAZE_SLIME_BLOCK.unwrapKey().orElseThrow(),
				TFBlocks.STRONGHOLD_SHIELD.unwrapKey().orElseThrow(),
				TFBlocks.TROPHY_PEDESTAL.unwrapKey().orElseThrow(),
				TFBlocks.UNDERBRICK.unwrapKey().orElseThrow(),
				TFBlocks.MOSSY_UNDERBRICK.unwrapKey().orElseThrow(),
				TFBlocks.CRACKED_UNDERBRICK.unwrapKey().orElseThrow(),
				TFBlocks.UNDERBRICK_FLOOR.unwrapKey().orElseThrow(),
				TFBlocks.ENCASED_TOWERWOOD.unwrapKey().orElseThrow());
		this.tag(BlockTags.BLOCKS_MOTION).add(TFBlocks.HARDENED_DARK_LEAVES.unwrapKey().orElseThrow());
	}

	@SuppressWarnings("unchecked")
	private void toolTierTags() {
		this.tag(BlockTags.MINEABLE_WITH_AXE).twilightforest$add(
			TFBlocks.HEDGE.unwrapKey().orElseThrow(),
			TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_ROOT.unwrapKey().orElseThrow(),
			TFBlocks.UNCRAFTING_TABLE.unwrapKey().orElseThrow(),
			TFBlocks.ENCASED_SMOKER.unwrapKey().orElseThrow(),
			TFBlocks.ENCASED_FIRE_JET.unwrapKey().orElseThrow(),
			TFBlocks.TIME_LOG_CORE.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_LOG_CORE.unwrapKey().orElseThrow(),
			TFBlocks.MINING_LOG_CORE.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_LOG_CORE.unwrapKey().orElseThrow(),
			TFBlocks.REAPPEARING_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.VANISHING_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.ANTIBUILDER.unwrapKey().orElseThrow(),
			TFBlocks.CARMINITE_REACTOR.unwrapKey().orElseThrow(),
			TFBlocks.CARMINITE_BUILDER.unwrapKey().orElseThrow(),
			TFBlocks.GHAST_TRAP.unwrapKey().orElseThrow(),
			TFBlocks.HUGE_STALK.unwrapKey().orElseThrow(),
			TFBlocks.HUGE_MUSHGLOOM.unwrapKey().orElseThrow(),
			TFBlocks.HUGE_MUSHGLOOM_STEM.unwrapKey().orElseThrow(),
			TFBlocks.CINDER_LOG.unwrapKey().orElseThrow(),
			TFBlocks.CINDER_WOOD.unwrapKey().orElseThrow(),
			TFBlocks.IRONWOOD_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.CHISELED_CANOPY_BOOKSHELF.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_BOOKSHELF.unwrapKey().orElseThrow(),
			TFBlocks.TWILIGHT_OAK_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.DARK_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TIME_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.MINING_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TWILIGHT_OAK_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.DARK_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TIME_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.MINING_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.HUGE_LILY_PAD.unwrapKey().orElseThrow(),
			TFBlocks.ENCASED_TOWERWOOD.unwrapKey().orElseThrow()
		).twilightforest$addTags(TFBlockTags.BANISTERS, TFBlockTags.HOLLOW_LOGS, TFBlockTags.TOWERWOOD, TFBlockTags.DRYING_RACKS);

		this.tag(BlockTags.MINEABLE_WITH_HOE).add(
			//vanilla doesnt use the leaves tag
			TFBlocks.TWILIGHT_OAK_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.DARK_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.RAINBOW_OAK_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.TIME_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.MINING_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.THORN_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.THORN_ROSE.unwrapKey().orElseThrow(),
			TFBlocks.BEANSTALK_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.STEELEAF_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.ARCTIC_FUR_BLOCK.unwrapKey().orElseThrow()
		);

		this.tag(BlockTags.MINEABLE_WITH_PICKAXE).twilightforest$add(
			TFBlocks.NAGASTONE.unwrapKey().orElseThrow(),
			TFBlocks.NAGASTONE_HEAD.unwrapKey().orElseThrow(),
			TFBlocks.STRONGHOLD_SHIELD.unwrapKey().orElseThrow(),
			TFBlocks.TROPHY_PEDESTAL.unwrapKey().orElseThrow(),
			TFBlocks.AURORA_PILLAR.unwrapKey().orElseThrow(),
			TFBlocks.AURORA_SLAB.unwrapKey().orElseThrow(),
			TFBlocks.UNDERBRICK.unwrapKey().orElseThrow(),
			TFBlocks.MOSSY_UNDERBRICK.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_UNDERBRICK.unwrapKey().orElseThrow(),
			TFBlocks.UNDERBRICK_FLOOR.unwrapKey().orElseThrow(),
			TFBlocks.TROLLSTEINN.unwrapKey().orElseThrow(),
			TFBlocks.GIANT_LEAVES.unwrapKey().orElseThrow(),
			TFBlocks.GIANT_OBSIDIAN.unwrapKey().orElseThrow(),
			TFBlocks.GIANT_COBBLESTONE.unwrapKey().orElseThrow(),
			TFBlocks.GIANT_LOG.unwrapKey().orElseThrow(),
			TFBlocks.CINDER_FURNACE.unwrapKey().orElseThrow(),
			TFBlocks.TWILIGHT_PORTAL_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			//TFBlocks.HEDGE_MAZE_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			//TFBlocks.HOLLOW_HILL_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			//TFBlocks.QUEST_GROVE_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			//TFBlocks.MUSHROOM_TOWER_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			TFBlocks.NAGA_COURTYARD_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			TFBlocks.LICH_TOWER_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			TFBlocks.MINOTAUR_LABYRINTH_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			//TFBlocks.HYDRA_LAIR_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			//TFBlocks.GOBLIN_STRONGHOLD_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			TFBlocks.DARK_TOWER_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			//TFBlocks.YETI_CAVE_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			//TFBlocks.AURORA_PALACE_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			//TFBlocks.TROLL_CAVE_COTTAGE_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			//TFBlocks.FINAL_CASTLE_MINIATURE_STRUCTURE.unwrapKey().orElseThrow(),
			TFBlocks.KNIGHTMETAL_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.IRONWOOD_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.FIERY_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.CARMINITE_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.SPIRAL_BRICKS.unwrapKey().orElseThrow(),
			TFBlocks.ETCHED_NAGASTONE.unwrapKey().orElseThrow(),
			TFBlocks.NAGASTONE_PILLAR.unwrapKey().orElseThrow(),
			TFBlocks.NAGASTONE_STAIRS_LEFT.unwrapKey().orElseThrow(),
			TFBlocks.NAGASTONE_STAIRS_RIGHT.unwrapKey().orElseThrow(),
			TFBlocks.MOSSY_ETCHED_NAGASTONE.unwrapKey().orElseThrow(),
			TFBlocks.MOSSY_NAGASTONE_PILLAR.unwrapKey().orElseThrow(),
			TFBlocks.MOSSY_NAGASTONE_STAIRS_LEFT.unwrapKey().orElseThrow(),
			TFBlocks.MOSSY_NAGASTONE_STAIRS_RIGHT.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_ETCHED_NAGASTONE.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_NAGASTONE_PILLAR.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_NAGASTONE_STAIRS_LEFT.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_NAGASTONE_STAIRS_RIGHT.unwrapKey().orElseThrow(),
			TFBlocks.IRON_LADDER.unwrapKey().orElseThrow(),
			TFBlocks.CANDELABRA.unwrapKey().orElseThrow(),
			TFBlocks.TWISTED_STONE.unwrapKey().orElseThrow(),
			TFBlocks.TWISTED_STONE_PILLAR.unwrapKey().orElseThrow(),
			TFBlocks.SKULL_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.KEEPSAKE_CASKET.unwrapKey().orElseThrow(),
			TFBlocks.BOLD_STONE_PILLAR.unwrapKey().orElseThrow(),
			TFBlocks.TERRORCOTTA_CURVES.unwrapKey().orElseThrow(),
			TFBlocks.TERRORCOTTA_LINES.unwrapKey().orElseThrow(),
			TFBlocks.TERRORCOTTA_ARCS.unwrapKey().orElseThrow(),
			TFBlocks.SINISTER_SPAWNER.unwrapKey().orElseThrow()
		).twilightforest$addTags(TFBlockTags.MAZESTONE, TFBlockTags.CASTLE_BLOCKS, TFBlockTags.DEADROCK);

		this.tag(BlockTags.MINEABLE_WITH_SHOVEL).add(
			TFBlocks.SMOKER.unwrapKey().orElseThrow(),
			TFBlocks.FIRE_JET.unwrapKey().orElseThrow(),
			TFBlocks.UBEROUS_SOIL.unwrapKey().orElseThrow()
		);

		this.tag(BlockTags.SWORD_EFFICIENT).add(TFBlocks.HUGE_LILY_PAD.unwrapKey().orElseThrow());

		this.tag(BlockTags.NEEDS_STONE_TOOL).add(
			TFBlocks.UNDERBRICK.unwrapKey().orElseThrow(),
			TFBlocks.CRACKED_UNDERBRICK.unwrapKey().orElseThrow(),
			TFBlocks.MOSSY_UNDERBRICK.unwrapKey().orElseThrow(),
			TFBlocks.UNDERBRICK_FLOOR.unwrapKey().orElseThrow(),
			TFBlocks.IRON_LADDER.unwrapKey().orElseThrow()
		);

		this.tag(BlockTags.NEEDS_IRON_TOOL).add(
			TFBlocks.FIERY_BLOCK.unwrapKey().orElseThrow(),
			TFBlocks.KNIGHTMETAL_BLOCK.unwrapKey().orElseThrow()
		);

		this.tag(BlockTags.NEEDS_DIAMOND_TOOL).add(TFBlocks.AURORA_BLOCK.unwrapKey().orElseThrow()).twilightforest$addTags(TFBlockTags.CASTLE_BLOCKS, TFBlockTags.MAZESTONE, TFBlockTags.DEADROCK);

		this.tag(TFBlockTags.INCORRECT_FOR_IRONWOOD_TOOL).forceAddTag(BlockTags.INCORRECT_FOR_IRON_TOOL);
		this.tag(TFBlockTags.INCORRECT_FOR_FIERY_TOOL).forceAddTag(BlockTags.INCORRECT_FOR_NETHERITE_TOOL);
		this.tag(TFBlockTags.INCORRECT_FOR_STEELEAF_TOOL).forceAddTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
		this.tag(TFBlockTags.INCORRECT_FOR_KNIGHTMETAL_TOOL).forceAddTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
		this.tag(TFBlockTags.INCORRECT_FOR_GIANT_TOOL).forceAddTag(BlockTags.INCORRECT_FOR_STONE_TOOL);
		this.tag(TFBlockTags.INCORRECT_FOR_ICE_TOOL).forceAddTag(BlockTags.INCORRECT_FOR_WOODEN_TOOL);
		this.tag(TFBlockTags.INCORRECT_FOR_GLASS_TOOL).forceAddTag(BlockTags.INCORRECT_FOR_WOODEN_TOOL);
	}

	@Override
	public String getName() {
		return "Twilight Forest Block Tags";
	}
}
