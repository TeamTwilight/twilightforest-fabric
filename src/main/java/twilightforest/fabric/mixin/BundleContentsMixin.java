package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestItemExtension;
import twilightforest.fabric.util.ExtensionUtil;

@Mixin(BundleContents.class)
abstract class BundleContentsMixin {

	@ModifyExpressionValue(
		method = "canItemBeInBundle(Lnet/minecraft/world/item/ItemStack;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/Item;canFitInsideContainerItems()Z"
		)
	)
	private static boolean tf$canItemBeInBundle(
		boolean original,
		@Local(argsOnly = true, name = "itemToAdd") ItemStack itemToAdd
	) {
		return ExtensionUtil.overridesMethod(itemToAdd.getItem(), TwilightForestItemExtension.class, "twilightforest$canFitInsideContainerItems", ItemStack.class)
			? itemToAdd.twilightforest$canFitInsideContainerItems()
			: original;
	}
}
