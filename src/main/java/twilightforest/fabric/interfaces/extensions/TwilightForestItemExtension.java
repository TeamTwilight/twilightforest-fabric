package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.Optional;

public interface TwilightForestItemExtension {

	default boolean twilightforest$canWalkOnPowderedSnow(ItemStack stack, LivingEntity wearer) {
		return stack.is(Items.LEATHER_BOOTS);
	}

	default int twilightforest$getMaxStackSize(ItemStack stack) {
		return stack.getOrDefault(DataComponents.MAX_STACK_SIZE, 1);
	}

	default boolean twilightforest$shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
		return oldStack != newStack;
	}

	default boolean twilightforest$canContinueUsing(ItemStack oldStack, ItemStack newStack) {
		if (oldStack == newStack)
			return true;
		else
			return !oldStack.isEmpty() && !newStack.isEmpty() && ItemStack.isSameItem(newStack, oldStack);
	}
	default boolean twilightforest$canFitInsideContainerItems(ItemStack stack) {
		return self().canFitInsideContainerItems();
	}

	default boolean twilightforest$supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
		return stack.is(Items.ENCHANTED_BOOK) || enchantment.value().isSupportedItem(stack);
	}

	default boolean twilightforest$isPrimaryItemFor(ItemStack stack, Holder<Enchantment> enchantment) {
		if (stack.getItem() == Items.BOOK)
			return true;
		Optional<HolderSet<Item>> primaryItems = enchantment.value().definition().primaryItems();
		return this.twilightforest$supportsEnchantment(stack, enchantment) && (primaryItems.isEmpty() || stack.is(primaryItems.get()));
	}

	default ItemAttributeModifiers twilightforest$getDefaultAttributeModifiers(ItemStack stack) {
		return ItemAttributeModifiers.EMPTY;
	}

	private Item self() {
		return (Item) this;
	}
}
