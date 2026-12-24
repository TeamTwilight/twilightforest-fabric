package twilightforest.asmhooks;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import twilightforest.fabric.util.ItemAttributeModifierContext;
import twilightforest.fabric.util.ServerAccess;
import twilightforest.init.TFDataComponents;
import twilightforest.item.travellers_gear.TravellersArmorItem;

import java.util.LinkedHashSet;
import java.util.Set;

public final class CommonHooks {

	public static void activateAndDeactivateTravellersModifiers(ItemAttributeModifierContext context) {
		if (ServerAccess.get() == null)
			return;

		ItemStack armor = context.getItemStack();
		if (!armor.has(TFDataComponents.IS_TRAVELLERS_GEAR.value()) || !armor.isDamageableItem())
			return;

		if (TravellersArmorItem.isTravellersArmorAndBroken(armor)) {
			if (armor.has(DataComponents.ATTRIBUTE_MODIFIERS)) {
				Set<ItemAttributeModifiers.Entry> entries = new LinkedHashSet<>(armor.get(DataComponents.ATTRIBUTE_MODIFIERS).modifiers());
				if (armor.has(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value())) {
					entries.addAll(armor.get(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value()).modifiers());
				}
				armor.set(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value(), new ItemAttributeModifiers(entries.stream().toList()));
				context.clearModifiers();
			}
		} else {
			if (armor.has(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value())) {
				armor.get(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value()).modifiers().forEach(entry -> context.replaceModifier(entry.attribute(), entry.modifier(), entry.slot()));
				armor.remove(TFDataComponents.STORED_BROKEN_ATTRIBUTES.value());
				armor.set(DataComponents.ATTRIBUTE_MODIFIERS, context.build());
			}
		}
	}
}
