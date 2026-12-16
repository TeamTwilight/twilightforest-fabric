package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import twilightforest.fabric.TFCommonEvents;
import twilightforest.fabric.util.ItemAttributeModifierContext;

public interface TwilightForestItemStackExtension {

	default boolean twilightforest$canWalkOnPowderedSnow(LivingEntity wearer) {
		return self().getItem().twilightforest$canWalkOnPowderedSnow(self(), wearer);
	}

	default boolean twilightforest$canFitInsideContainerItems() {
		return self().getItem().twilightforest$canFitInsideContainerItems(self());
	}

	default boolean twilightforest$supportsEnchantment(Holder<Enchantment> enchantment) {
		return self().getItem().twilightforest$supportsEnchantment(self(), enchantment);
	}

	default boolean twilightforest$isPrimaryItemFor(Holder<Enchantment> enchantment) {
		return self().getItem().twilightforest$isPrimaryItemFor(self(), enchantment);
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
