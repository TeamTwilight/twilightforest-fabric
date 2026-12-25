package twilightforest.fabric.registry;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.Nullable;


public class LazyRegistrar<T> {

	public static <T> LazyRegistrar<T> create(Registry<T> registry, String namespace) {
		return new LazyRegistrar<>(registry.key(), namespace);
	}

	public static <T> LazyRegistrar<T> create(ResourceKey<? extends Registry<T>> key, String namespace) {
		return new LazyRegistrar<>(key, namespace);
	}

	public static <B> LazyRegistrar<B> create(ResourceLocation registryName, String modid) {
		return new LazyRegistrar<>(ResourceKey.createRegistryKey(registryName), modid);
	}

	public static LazyRegistrar.Items createItems(String modid) {
		return new Items(modid);
	}

	public static LazyRegistrar.Blocks createBlocks(String modid) {
		return new Blocks(modid);
	}

	public static DataComponents createDataComponents(String modid) {
		return new DataComponents(modid);
	}

	private final ResourceKey<? extends Registry<T>> registryKey;
	private final String namespace;
	private final Map<LazyHolder<T, ? extends T>, Supplier<? extends T>> entries = new LinkedHashMap<>();
	private final Set<LazyHolder<T, ? extends T>> entriesView = Collections.unmodifiableSet(entries.keySet());

	@Nullable
	private RegistryHolder<T> registryHolder;
	private boolean seenRegisterEvent = false;
	private boolean registeredEventBus = false;

	protected LazyRegistrar(ResourceKey<? extends Registry<T>> registryKey, String namespace) {
		this.registryKey = Objects.requireNonNull(registryKey);
		this.namespace = Objects.requireNonNull(namespace);
	}

	public <I extends T> LazyHolder<T, I> register(final String name, final Supplier<? extends I> sup) {
		return this.register(name, key -> sup.get());
	}

	public <I extends T> LazyHolder<T, I> register(final String name, final Function<ResourceLocation, ? extends I> func) {
		if (seenRegisterEvent)
			throw new IllegalStateException("Cannot register new entries to LazyRegistrar after the entries have already been initialized.");
		Objects.requireNonNull(name);
		Objects.requireNonNull(func);
		final ResourceLocation key = new ResourceLocation(namespace, name);

		LazyHolder<T, I> ret = createHolder(this.registryKey, key);

		if (entries.putIfAbsent(ret, () -> func.apply(key)) != null) {
			throw new IllegalArgumentException("Duplicate registration " + name);
		}

		return ret;
	}

	protected <I extends T> LazyHolder<T, I> createHolder(ResourceKey<? extends Registry<T>> registryKey, ResourceLocation key) {
		return LazyHolder.create(registryKey, key);
	}

	public Supplier<Registry<T>> getRegistry() {
		if (this.registryHolder == null)
			this.registryHolder = new RegistryHolder<>(this.registryKey);

		return this.registryHolder;
	}

	public TagKey<T> createTagKey(String path) {
		Objects.requireNonNull(path);
		return createTagKey(new ResourceLocation(this.namespace, path));
	}

	public TagKey<T> createTagKey(ResourceLocation location) {
		Objects.requireNonNull(location);
		return TagKey.create(this.registryKey, location);
	}

	public void register() {
		if (this.registeredEventBus)
			throw new IllegalStateException("Cannot register LazyRegistrar more than once.");
		this.registeredEventBus = true;
		this.addEntries();
	}

	public Collection<LazyHolder<T, ? extends T>> getEntries() {
		return entriesView;
	}

	public ResourceKey<? extends Registry<T>> getRegistryKey() {
		return this.registryKey;
	}

	public ResourceLocation getRegistryName() {
		return this.registryKey.location();
	}

	public String getNamespace() {
		return this.namespace;
	}

	private void addEntries() {
		this.seenRegisterEvent = true;
		Registry<T> registry = getRegistry().get();
		for (Entry<LazyHolder<T, ? extends T>, Supplier<? extends T>> e : entries.entrySet()) {
			Registry.register(registry, e.getKey().getId(), e.getValue().get());
			e.getKey().bind(false);
		}
	}

	public static class Blocks extends LazyRegistrar<Block> {
		protected Blocks(String namespace) {
			super(Registries.BLOCK, namespace);
		}

		@SuppressWarnings("unchecked")
		@Override
		public <B extends Block> LazyBlock<B> register(String name, Function<ResourceLocation, ? extends B> func) {
			return (LazyBlock<B>) super.register(name, func);
		}

		@Override
		public <B extends Block> LazyBlock<B> register(String name, Supplier<? extends B> sup) {
			return this.register(name, key -> sup.get());
		}

		public <B extends Block> LazyBlock<B> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends B> func, BlockBehaviour.Properties props) {
			return this.register(name, () -> func.apply(props));
		}

		public LazyBlock<Block> registerSimpleBlock(String name, BlockBehaviour.Properties props) {
			return this.registerBlock(name, Block::new, props);
		}

		@Override
		protected <I extends Block> LazyBlock<I> createHolder(ResourceKey<? extends Registry<Block>> registryKey, ResourceLocation key) {
			return LazyBlock.createBlock(ResourceKey.create(registryKey, key));
		}
	}

	public static class Items extends LazyRegistrar<Item> {
		protected Items(String namespace) {
			super(Registries.ITEM, namespace);
		}

		@SuppressWarnings("unchecked")
		@Override
		public <I extends Item> LazyItem<I> register(String name, Function<ResourceLocation, ? extends I> func) {
			return (LazyItem<I>) super.register(name, func);
		}

		@Override
		public <I extends Item> LazyItem<I> register(String name, Supplier<? extends I> sup) {
			return this.register(name, key -> sup.get());
		}

		public LazyItem<BlockItem> registerSimpleBlockItem(String name, Supplier<? extends Block> block, Item.Properties properties) {
			return this.register(name, key -> new BlockItem(block.get(), properties));
		}

		public LazyItem<BlockItem> registerSimpleBlockItem(String name, Supplier<? extends Block> block) {
			return this.registerSimpleBlockItem(name, block, new Item.Properties());
		}

		public LazyItem<BlockItem> registerSimpleBlockItem(Holder<Block> block, Item.Properties properties) {
			return this.registerSimpleBlockItem(block.unwrapKey().orElseThrow().location().getPath(), block::value, properties);
		}

		public LazyItem<BlockItem> registerSimpleBlockItem(Holder<Block> block) {
			return this.registerSimpleBlockItem(block, new Item.Properties());
		}

		public <I extends Item> LazyItem<I> registerItem(String name, Function<Item.Properties, ? extends I> func, Item.Properties props) {
			return this.register(name, () -> func.apply(props));
		}

		public <I extends Item> LazyItem<I> registerItem(String name, Function<Item.Properties, ? extends I> func) {
			return this.registerItem(name, func, new Item.Properties());
		}

		public LazyItem<Item> registerSimpleItem(String name, Item.Properties props) {
			return this.registerItem(name, Item::new, props);
		}

		public LazyItem<Item> registerSimpleItem(String name) {
			return this.registerItem(name, Item::new, new Item.Properties());
		}

		@Override
		protected <I extends Item> LazyItem<I> createHolder(ResourceKey<? extends Registry<Item>> registryKey, ResourceLocation key) {
			return LazyItem.createItem(ResourceKey.create(registryKey, key));
		}
	}

	public static class DataComponents extends LazyRegistrar<DataComponentType<?>> {
		protected DataComponents(String namespace) {
			super(Registries.DATA_COMPONENT_TYPE, namespace);
		}

		public <D> LazyHolder<DataComponentType<?>, DataComponentType<D>> registerComponentType(String name, UnaryOperator<DataComponentType.Builder<D>> builder) {
			return this.register(name, () -> builder.apply(DataComponentType.builder()).build());
		}
	}

	private static class RegistryHolder<V> implements Supplier<Registry<V>> {
		private final ResourceKey<? extends Registry<V>> registryKey;
		private Registry<V> registry = null;

		private RegistryHolder(ResourceKey<? extends Registry<V>> registryKey) {
			this.registryKey = registryKey;
		}

		@SuppressWarnings("unchecked")
		@Override
		public @Nullable Registry<V> get() {
			if (this.registry == null)
				this.registry = (Registry<V>) BuiltInRegistries.REGISTRY.get(this.registryKey.location());

			return this.registry;
		}
	}
}
