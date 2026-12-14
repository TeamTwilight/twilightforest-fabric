package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EnchantmentHelper.class)
abstract class EnchantmentHelperMixin {

	@ModifyReturnValue(
		method = "lambda$getAvailableEnchantmentResults$0",
		at = @At("RETURN"),
		allow = 1
	)
	private static boolean tf$getAvailableEnchantmentResults(
		boolean original,
		@Local(argsOnly = true, name = "itemStack") ItemStack itemStack,
		@Local(argsOnly = true, name = "enchantment") Holder<Enchantment> enchantment
	) {
		return itemStack.twilightforest$isPrimaryItemFor(enchantment);
	}
}
