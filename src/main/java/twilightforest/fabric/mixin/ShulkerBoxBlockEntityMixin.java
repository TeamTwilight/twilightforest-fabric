package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestItemExtension;
import twilightforest.fabric.util.ExtensionUtil;

@Mixin(ShulkerBoxBlockEntity.class)
abstract class ShulkerBoxBlockEntityMixin {

	@ModifyReturnValue(
		method = "canPlaceItemThroughFace(ILnet/minecraft/world/item/ItemStack;Lnet/minecraft/core/Direction;)Z",
		at = @At("RETURN")
	)
	private boolean tf$canPlaceItemThroughFace(
		boolean original,
		@Local(argsOnly = true, name = "itemStack") ItemStack itemStack
	) {
		return ExtensionUtil.overridesMethod(itemStack.getItem(), TwilightForestItemExtension.class, "twilightforest$canFitInsideContainerItems", ItemStack.class)
			? original && itemStack.twilightforest$canFitInsideContainerItems()
			: original;
	}
}
