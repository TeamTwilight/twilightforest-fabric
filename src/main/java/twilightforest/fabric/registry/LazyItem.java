package twilightforest.fabric.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

public class LazyItem<T extends Item> extends LazyHolder<Item, T> implements ItemLike {

	public ItemStack toStack() {
		return toStack(1);
	}

	public ItemStack toStack(int count) {
		ItemStack stack = asItem().getDefaultInstance();
		if (stack.isEmpty()) throw new IllegalStateException("Obtained empty item stack; incorrect getDefaultInstance() call?");
		stack.setCount(count);
		return stack;
	}

	public static <T extends Item> LazyItem<T> createItem(ResourceLocation key) {
		return createItem(ResourceKey.create(Registries.ITEM, key));
	}

	public static <T extends Item> LazyItem<T> createItem(ResourceKey<Item> key) {
		return new LazyItem<>(key);
	}

	protected LazyItem(ResourceKey<Item> key) {
		super(key);
	}

	@Override
	public Item asItem() {
		return get();
	}
}
