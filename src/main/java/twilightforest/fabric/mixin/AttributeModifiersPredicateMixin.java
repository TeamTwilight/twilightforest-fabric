package twilightforest.fabric.mixin;

import net.minecraft.advancements.predicates.SingleComponentItemPredicate;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.predicates.AttributeModifiersPredicate;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AttributeModifiersPredicate.class)
abstract class AttributeModifiersPredicateMixin implements SingleComponentItemPredicate<ItemAttributeModifiers> {

	@Override
	public boolean matches(DataComponentGetter components) {
		return (components instanceof ItemStack stack)
			? this.matches(stack.twilightforest$getAttributeModifiers())
			: SingleComponentItemPredicate.super.matches(components);
	}
}
