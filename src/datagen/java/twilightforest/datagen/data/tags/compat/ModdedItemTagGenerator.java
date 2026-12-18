package twilightforest.datagen.data.tags.compat;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import twilightforest.init.TFBlocks;
import twilightforest.init.TFItems;
import twilightforest.tags.TFItemTags;

import java.util.concurrent.CompletableFuture;

public class ModdedItemTagGenerator extends TagsProvider<Item> {

	public ModdedItemTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> future, CompletableFuture<TagLookup<Block>> provider) {
		super(output, Registries.ITEM, future);
	}

	@Override
	@SuppressWarnings("unchecked")
	protected void addTags(HolderLookup.Provider provider) {
		this.tag(TFItemTags.AC_FERNS).add(TFBlocks.FIDDLEHEAD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow());
		this.tag(TFItemTags.AC_FERROMAGNETIC_ITEMS)
			.addTag(TFItemTags.STORAGE_BLOCKS_IRONWOOD)
			.addTag(TFItemTags.STORAGE_BLOCKS_STEELEAF)
			.addTag(TFItemTags.STORAGE_BLOCKS_KNIGHTMETAL)
			.add(TFBlocks.CANDELABRA.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.WROUGHT_IRON_FENCE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow())
			.add(TFItems.RAW_IRONWOOD.unwrapKey().orElseThrow(), TFItems.IRONWOOD_INGOT.unwrapKey().orElseThrow(), TFItems.STEELEAF_INGOT.unwrapKey().orElseThrow(),
				TFItems.ARMOR_SHARD.unwrapKey().orElseThrow(), TFItems.ARMOR_SHARD_CLUSTER.unwrapKey().orElseThrow(), TFItems.KNIGHTMETAL_INGOT.unwrapKey().orElseThrow(), TFItems.KNIGHTMETAL_RING.unwrapKey().orElseThrow(),
				TFItems.FIERY_INGOT.unwrapKey().orElseThrow(), TFItems.CHARM_OF_KEEPING_2.unwrapKey().orElseThrow(), TFItems.ORE_MAGNET.unwrapKey().orElseThrow(),
				TFItems.IRONWOOD_HELMET.unwrapKey().orElseThrow(), TFItems.IRONWOOD_CHESTPLATE.unwrapKey().orElseThrow(), TFItems.IRONWOOD_LEGGINGS.unwrapKey().orElseThrow(), TFItems.IRONWOOD_BOOTS.unwrapKey().orElseThrow(),
				TFItems.STEELEAF_HELMET.unwrapKey().orElseThrow(), TFItems.STEELEAF_CHESTPLATE.unwrapKey().orElseThrow(), TFItems.STEELEAF_LEGGINGS.unwrapKey().orElseThrow(), TFItems.STEELEAF_BOOTS.unwrapKey().orElseThrow(),
				TFItems.KNIGHTMETAL_HELMET.unwrapKey().orElseThrow(), TFItems.KNIGHTMETAL_CHESTPLATE.unwrapKey().orElseThrow(), TFItems.KNIGHTMETAL_LEGGINGS.unwrapKey().orElseThrow(), TFItems.KNIGHTMETAL_BOOTS.unwrapKey().orElseThrow(),
				TFItems.FIERY_HELMET.unwrapKey().orElseThrow(), TFItems.FIERY_CHESTPLATE.unwrapKey().orElseThrow(), TFItems.FIERY_LEGGINGS.unwrapKey().orElseThrow(), TFItems.FIERY_BOOTS.unwrapKey().orElseThrow(),
				TFItems.IRONWOOD_SWORD.unwrapKey().orElseThrow(), TFItems.IRONWOOD_PICKAXE.unwrapKey().orElseThrow(), TFItems.IRONWOOD_AXE.unwrapKey().orElseThrow(), TFItems.IRONWOOD_SHOVEL.unwrapKey().orElseThrow(), TFItems.IRONWOOD_HOE.unwrapKey().orElseThrow(),
				TFItems.STEELEAF_SWORD.unwrapKey().orElseThrow(), TFItems.STEELEAF_PICKAXE.unwrapKey().orElseThrow(), TFItems.STEELEAF_AXE.unwrapKey().orElseThrow(), TFItems.STEELEAF_SHOVEL.unwrapKey().orElseThrow(), TFItems.STEELEAF_HOE.unwrapKey().orElseThrow(),
				TFItems.KNIGHTMETAL_SWORD.unwrapKey().orElseThrow(), TFItems.KNIGHTMETAL_PICKAXE.unwrapKey().orElseThrow(), TFItems.KNIGHTMETAL_AXE.unwrapKey().orElseThrow(), TFItems.BLOCK_AND_CHAIN.unwrapKey().orElseThrow(), TFItems.KNIGHTMETAL_SHIELD.unwrapKey().orElseThrow(),
				TFItems.FIERY_SWORD.unwrapKey().orElseThrow(), TFItems.FIERY_PICKAXE.unwrapKey().orElseThrow(), TFItems.MAZEBREAKER_PICKAXE.unwrapKey().orElseThrow());

		this.tag(TFItemTags.AC_RAW_MEATS).add(TFItems.RAW_VENISON.unwrapKey().orElseThrow(), TFItems.RAW_MEEF.unwrapKey().orElseThrow());

		this.tag(TFItemTags.CURIOS_CHARM).add(
			TFItems.CHARM_OF_LIFE_1.unwrapKey().orElseThrow(), TFItems.CHARM_OF_LIFE_2.unwrapKey().orElseThrow(),
			TFItems.CHARM_OF_KEEPING_1.unwrapKey().orElseThrow(), TFItems.CHARM_OF_KEEPING_2.unwrapKey().orElseThrow(), TFItems.CHARM_OF_KEEPING_3.unwrapKey().orElseThrow()
		);

		this.tag(TFItemTags.CURIOS_HEAD).add(
			TFItems.NAGA_TROPHY.unwrapKey().orElseThrow(),
			TFItems.LICH_TROPHY.unwrapKey().orElseThrow(),
			TFItems.MINOSHROOM_TROPHY.unwrapKey().orElseThrow(),
			TFItems.HYDRA_TROPHY.unwrapKey().orElseThrow(),
			TFItems.KNIGHT_PHANTOM_TROPHY.unwrapKey().orElseThrow(),
			TFItems.UR_GHAST_TROPHY.unwrapKey().orElseThrow(),
			TFItems.ALPHA_YETI_TROPHY.unwrapKey().orElseThrow(),
			TFItems.SNOW_QUEEN_TROPHY.unwrapKey().orElseThrow(),
			TFItems.QUEST_RAM_TROPHY.unwrapKey().orElseThrow(),
			TFBlocks.CICADA.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.FIREFLY.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.MOONWORM.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFItems.CREEPER_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.PIGLIN_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.PLAYER_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.SKELETON_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.WITHER_SKELETON_SKULL_CANDLE.unwrapKey().orElseThrow(),
			TFItems.ZOMBIE_SKULL_CANDLE.unwrapKey().orElseThrow());

		this.tag(TFItemTags.CA_PLANT_FOODS).add(TFItems.TORCHBERRIES.unwrapKey().orElseThrow());

		this.tag(TFItemTags.CA_PLANTS).add(TFItems.LIVEROOT.unwrapKey().orElseThrow(), TFItems.MAGIC_BEANS.unwrapKey().orElseThrow(),
			TFBlocks.HUGE_WATER_LILY.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.HUGE_LILY_PAD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.TROLLVIDR.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.UNRIPE_TROLLBER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.TROLLBER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.HUGE_STALK.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.THORN_ROSE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.MAYAPPLE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.CLOVER_PATCH.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.FIDDLEHEAD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.MUSHGLOOM.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.TORCHBERRY_PLANT.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.ROOT_STRAND.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.FALLEN_LEAVES.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.HEDGE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.ROOT_BLOCK.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.LIVEROOT_BLOCK.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow());

		this.tag(TFItemTags.FA_MODIFIER_ETERNAL_INCOMPATIBLE).add(TFItems.GLASS_SWORD.unwrapKey().orElseThrow());

		this.tag(TFItemTags.FD_CABBAGE_ROLL_INGREDIENTS).add(TFItems.RAW_VENISON.unwrapKey().orElseThrow(), TFItems.RAW_MEEF.unwrapKey().orElseThrow());

		this.tag(TFItemTags.RANDOMIUM_BLACKLIST).addTag(TFItemTags.WIP).add(TFItems.GLASS_SWORD.unwrapKey().orElseThrow(), //this one is here because the ore can give the unbreakable one
			TFBlocks.TIME_LOG_CORE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.TRANSFORMATION_LOG_CORE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.MINING_LOG_CORE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.SORTING_LOG_CORE.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.ANTIBUILDER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.STRONGHOLD_SHIELD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.LOCKED_VANISHING_BLOCK.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.BROWN_THORNS.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.GREEN_THORNS.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.BURNT_THORNS.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.PINK_FORCE_FIELD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.ORANGE_FORCE_FIELD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.GREEN_FORCE_FIELD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.BLUE_FORCE_FIELD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.VIOLET_FORCE_FIELD.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.FINAL_BOSS_BOSS_SPAWNER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.NAGA_BOSS_SPAWNER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.LICH_BOSS_SPAWNER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.MINOSHROOM_BOSS_SPAWNER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.HYDRA_BOSS_SPAWNER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.KNIGHT_PHANTOM_BOSS_SPAWNER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.UR_GHAST_BOSS_SPAWNER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFBlocks.ALPHA_YETI_BOSS_SPAWNER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow(), TFBlocks.SNOW_QUEEN_BOSS_SPAWNER.value().asItem().builtInRegistryHolder().unwrapKey().orElseThrow());
	}
}
