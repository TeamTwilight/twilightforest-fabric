package twilightforest.datagen.data.tags.compat;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.block.Block;
import twilightforest.init.TFBlocks;
import twilightforest.tags.TFBlockTags;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModdedBlockTagGenerator extends TagsProvider<Block> {

	public ModdedBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, Registries.BLOCK, future);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		this.tag(TFBlockTags.AC_FERROMAGNETIC_BLOCKS).addTag(TFBlockTags.STORAGE_BLOCKS_IRONWOOD).addTag(TFBlockTags.STORAGE_BLOCKS_STEELEAF).addTag(TFBlockTags.STORAGE_BLOCKS_KNIGHTMETAL).add(TFBlocks.CANDELABRA.unwrapKey().orElseThrow()).twilightforest$add(TFBlocks.WROUGHT_IRON_FENCE.unwrapKey().orElseThrow());
		this.tag(TFBlockTags.AC_GLOOMOTH_LIGHT_SOURCES).twilightforest$addAll(List.of(TFBlocks.FIREFLY_SPAWNER.unwrapKey().orElseThrow(), TFBlocks.FIREFLY_JAR.unwrapKey().orElseThrow()));
		this.tag(TFBlockTags.AC_UNDERZEALOT_LIGHT_SOURCES).addAll(List.of(TFBlocks.FIREFLY.unwrapKey().orElseThrow(), TFBlocks.MOONWORM.unwrapKey().orElseThrow()));

		this.tag(TFBlockTags.ARTIFACTS_CAMPSITE_CHESTS).addTag(TFBlockTags.TF_CHESTS);

		this.tag(TFBlockTags.CHEST_MOUNTED_STORAGE).addTag(TFBlockTags.TF_CHESTS).twilightforest$addAll(List.of(
			TFBlocks.TWILIGHT_OAK_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.CANOPY_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.MANGROVE_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.DARK_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TIME_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.TRANSFORMATION_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.MINING_TRAPPED_CHEST.unwrapKey().orElseThrow(),
			TFBlocks.SORTING_TRAPPED_CHEST.unwrapKey().orElseThrow()));
		this.tag(TFBlockTags.PASSIVE_BOILER_HEATERS).addTag(TFBlockTags.STORAGE_BLOCKS_FIERY);
		this.tag(TFBlockTags.TREE_ATTACHMENTS).addAll(List.of(
				TFBlocks.TIME_LOG_CORE.unwrapKey().orElseThrow(), TFBlocks.TRANSFORMATION_LOG_CORE.unwrapKey().orElseThrow(),
				TFBlocks.MINING_LOG_CORE.unwrapKey().orElseThrow(), TFBlocks.SORTING_LOG_CORE.unwrapKey().orElseThrow(),
				TFBlocks.ROOT_BLOCK.unwrapKey().orElseThrow(), TFBlocks.LIVEROOT_BLOCK.unwrapKey().orElseThrow(),
				TFBlocks.MANGROVE_ROOT.unwrapKey().orElseThrow(), TFBlocks.FIREFLY.unwrapKey().orElseThrow(), TFBlocks.CICADA.unwrapKey().orElseThrow()));

		this.tag(TFBlockTags.FD_COMPOST_ACTIVATORS).addAll(List.of(TFBlocks.UBEROUS_SOIL.unwrapKey().orElseThrow(), TFBlocks.MUSHGLOOM.unwrapKey().orElseThrow()));
		this.tag(TFBlockTags.FD_HEAT_SOURCES).addTag(TFBlockTags.STORAGE_BLOCKS_FIERY);

		this.tag(TFBlockTags.SUPPLEMENTARIES_MAP_FOLIAGE).addAll(List.of(TFBlocks.TWILIGHT_OAK_LEAVES.unwrapKey().orElseThrow(), TFBlocks.DARK_LEAVES.unwrapKey().orElseThrow(), TFBlocks.HARDENED_DARK_LEAVES.unwrapKey().orElseThrow(), TFBlocks.GIANT_LEAVES.unwrapKey().orElseThrow(), TFBlocks.FALLEN_LEAVES.unwrapKey().orElseThrow()));
		this.tag(TFBlockTags.SUPPLEMENTARIES_MAP_GRASS).add(TFBlocks.FIDDLEHEAD.unwrapKey().orElseThrow());
	}
}
