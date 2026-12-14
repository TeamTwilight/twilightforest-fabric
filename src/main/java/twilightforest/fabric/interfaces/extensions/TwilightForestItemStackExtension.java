package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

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

	private ItemStack self() {
		return (ItemStack) this;
	}
}
