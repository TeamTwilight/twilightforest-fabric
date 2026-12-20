package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import twilightforest.fabric.TFCommonEvents;
import twilightforest.fabric.util.ItemAttributeModifierContext;

public interface TwilightForestItemStackExtension {

	default boolean twilightforest$canFitInsideContainerItems() {
		return self().getItem().twilightforest$canFitInsideContainerItems(self());
	}

	default ItemAttributeModifiers twilightforest$getAttributeModifiers() {
		ItemAttributeModifiers defaultModifiers = self().getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
		if (defaultModifiers.modifiers().isEmpty())
			defaultModifiers = self().getItem().twilightforest$getDefaultAttributeModifiers(self());

		ItemAttributeModifierContext context = new ItemAttributeModifierContext(self(), defaultModifiers);
		TFCommonEvents.ITEM_ATTRIBUTE_MODIFIERS.invoker().itemAttributeModifiers(context);

		return context.build();
	}

	private ItemStack self() {
		return (ItemStack) this;
	}
}
