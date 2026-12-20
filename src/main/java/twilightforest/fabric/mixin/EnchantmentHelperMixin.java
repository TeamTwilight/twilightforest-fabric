package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.item.travellers_gear.TravellersArmorItem;

@Mixin(EnchantmentHelper.class)
abstract class EnchantmentHelperMixin {

	@ModifyReturnValue(
		method = "lambda$getAvailableEnchantmentResults$0",
		at = @At("RETURN")
	)
	private static boolean tf$getAvailableEnchantmentResults(
		boolean original,
		@Local(argsOnly = true, name = "itemStack") ItemStack itemStack
	) {
		return !(itemStack.getItem() instanceof TravellersArmorItem) && original;
	}
}
