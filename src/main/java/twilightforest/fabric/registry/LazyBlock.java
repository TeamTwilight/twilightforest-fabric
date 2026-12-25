package twilightforest.fabric.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

public class LazyBlock<T extends Block> extends LazyHolder<Block, T> implements ItemLike {

	public ItemStack toStack() {
		return toStack(1);
	}

	public ItemStack toStack(int count) {
		ItemStack stack = asItem().getDefaultInstance();
		if (stack.isEmpty()) throw new IllegalStateException("Block does not have a corresponding item: " + this.key);
		stack.setCount(count);
		return stack;
	}

	public static <T extends Block> LazyBlock<T> createBlock(ResourceLocation key) {
		return createBlock(ResourceKey.create(Registries.BLOCK, key));
	}

	public static <T extends Block> LazyBlock<T> createBlock(ResourceKey<Block> key) {
		return new LazyBlock<>(key);
	}

	protected LazyBlock(ResourceKey<Block> key) {
		super(key);
	}

	@Override
	public Item asItem() {
		return get().asItem();
	}
}
