package twilightforest.fabric.util;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.jspecify.annotations.Nullable;

import java.util.*;

public final class ItemAttributeModifierContext {

	private final ItemStack stack;
	private final ItemAttributeModifiers defaultModifiers;
	private @Nullable ItemAttributeModifiersBuilder builder;

	public ItemAttributeModifierContext(ItemStack stack, ItemAttributeModifiers defaultModifiers) {
		this.stack = stack;
		this.defaultModifiers = defaultModifiers;
	}

	public ItemStack getItemStack() {
		return this.stack;
	}

	public List<ItemAttributeModifiers.Entry> getModifiers() {
		return this.builder == null ? this.defaultModifiers.modifiers() : this.builder.getEntryView();
	}

	public void replaceModifier(Holder<Attribute> attribute, AttributeModifier modifier, EquipmentSlotGroup slot) {
		getBuilder().replaceModifier(attribute, modifier, slot);
	}

	public void clearModifiers() {
		getBuilder().clear();
	}

	public ItemAttributeModifiers build() {
		return this.builder == null ? this.defaultModifiers : this.builder.build();
	}

	private ItemAttributeModifiersBuilder getBuilder() {
		if (this.builder == null) {
			this.builder = new ItemAttributeModifiersBuilder(this.defaultModifiers);
		}

		return this.builder;
	}

	private static class ItemAttributeModifiersBuilder {
		private List<ItemAttributeModifiers.Entry> entries;
		private Map<Key, ItemAttributeModifiers.Entry> entriesByKey;

		ItemAttributeModifiersBuilder(ItemAttributeModifiers defaultModifiers) {
			this.entries = new LinkedList<>();
			this.entriesByKey = new HashMap<>(defaultModifiers.modifiers().size());

			for (ItemAttributeModifiers.Entry entry : defaultModifiers.modifiers()) {
				entries.add(entry);
				entriesByKey.put(new Key(entry.attribute(), entry.modifier().id()), entry);
			}
		}

		List<ItemAttributeModifiers.Entry> getEntryView() {
			return Collections.unmodifiableList(this.entries);
		}

		ItemAttributeModifiers.@Nullable Entry replaceModifier(Holder<Attribute> attribute, AttributeModifier modifier, EquipmentSlotGroup slot) {
			Key key = new Key(attribute, modifier.id());
			ItemAttributeModifiers.Entry entry = new ItemAttributeModifiers.Entry(attribute, modifier, slot);
			if (entriesByKey.containsKey(key)) {
				ItemAttributeModifiers.Entry previousEntry = entriesByKey.get(key);
				int index = entries.indexOf(previousEntry);
				if (index != -1) {
					entries.set(index, entry);
				} else {
					entries.add(entry);
				}
				entriesByKey.put(key, entry);
				return previousEntry;
			} else {
				entries.add(entry);
				entriesByKey.put(key, entry);
				return null;
			}
		}

		void clear() {
			this.entries.clear();
			this.entriesByKey.clear();
		}

		public ItemAttributeModifiers build() {
			return new ItemAttributeModifiers(ImmutableList.copyOf(this.entries));
		}

		private record Key(Holder<Attribute> attr, Identifier id) {
		}
	}
}
