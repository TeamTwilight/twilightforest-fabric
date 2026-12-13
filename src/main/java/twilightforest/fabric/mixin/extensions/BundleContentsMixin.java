package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BundleContents.class)
public class BundleContentsMixin {

	@ModifyExpressionValue(
		method = "canItemBeInBundle(Lnet/minecraft/world/item/ItemStack;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/Item;canFitInsideContainerItems()Z"
		),
		allow = 1
	)
	private static boolean tf$canItemBeInBundle(
		boolean original,
		@Local(argsOnly = true, name = "itemToAdd") ItemStack itemToAdd
	) {
		return itemToAdd.twilightforest$canFitInsideContainerItems();
	}
}
