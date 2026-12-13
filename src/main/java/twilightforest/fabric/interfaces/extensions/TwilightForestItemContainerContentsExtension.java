package twilightforest.fabric.interfaces.extensions;

import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.ItemContainerContents;

import java.util.Optional;

public interface TwilightForestItemContainerContentsExtension {

	default Optional<ItemStackTemplate> twilightforest$getTemplateInSlot(int slot) {
		if (slot < 0 || slot >= self().items.size())
			throw new UnsupportedOperationException("Slot " + slot + " not in valid range - [0," + self().items.size() + ")");
		return self().items.get(slot);
	}

	private ItemContainerContents self() {
		return (ItemContainerContents) this;
	}
}
