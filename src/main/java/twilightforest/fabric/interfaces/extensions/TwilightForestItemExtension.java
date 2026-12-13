package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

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

	private Item self() {
		return (Item) this;
	}
}
