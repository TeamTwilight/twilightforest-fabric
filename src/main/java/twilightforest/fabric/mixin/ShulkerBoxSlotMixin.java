package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.inventory.ShulkerBoxSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestItemExtension;
import twilightforest.fabric.util.ExtensionUtil;

@Mixin(ShulkerBoxSlot.class)
abstract class ShulkerBoxSlotMixin {

	@ModifyExpressionValue(
		method = "mayPlace(Lnet/minecraft/world/item/ItemStack;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/Item;canFitInsideContainerItems()Z"
		)
	)
	private boolean tf$mayPlace(
		boolean original,
		@Local(argsOnly = true, name = "itemStack") ItemStack itemStack
	) {
		return ExtensionUtil.overridesMethod(itemStack.getItem(), TwilightForestItemExtension.class, "twilightforest$canFitInsideContainerItems", ItemStack.class)
			? itemStack.twilightforest$canFitInsideContainerItems()
			: original;
	}
}
