package twilightforest.fabric.interfaces.extensions;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public interface TwilightForestItemStackExtension {

	default boolean twilightforest$canWalkOnPowderedSnow(LivingEntity wearer) {
		return self().getItem().twilightforest$canWalkOnPowderedSnow(self(), wearer);
	}

	default boolean twilightforest$canFitInsideContainerItems() {
		return self().getItem().twilightforest$canFitInsideContainerItems(self());
	}

	private ItemStack self() {
		return (ItemStack) this;
	}
}
