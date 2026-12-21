package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import twilightforest.fabric.TFCommonHooks;
import twilightforest.fabric.util.ItemAttributeModifierContext;

public interface TwilightForestItemStackExtension {

	default boolean twilightforest$canFitInsideContainerItems() {
		return self().getItem().twilightforest$canFitInsideContainerItems(self());
	}

	default ItemAttributeModifiers twilightforest$getAttributeModifiers() {
		ItemAttributeModifierContext context = new ItemAttributeModifierContext(self(), self().getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY));
		TFCommonHooks.activateAndDeactivateTravellersModifiers(context);
		return context.build();
	}

	private ItemStack self() {
		return (ItemStack) this;
	}
}
