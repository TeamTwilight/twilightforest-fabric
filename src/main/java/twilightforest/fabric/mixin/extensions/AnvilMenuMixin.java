package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AnvilMenu.class)
abstract class AnvilMenuMixin {

	@ModifyExpressionValue(
		method = "createResult()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/enchantment/Enchantment;canEnchant(Lnet/minecraft/world/item/ItemStack;)Z"
		),
		allow = 1
	)
	private boolean tf$createResult(
		boolean original,
		@Local(name = "input") ItemStack input,
		@Local(name = "enchantmentHolder") Holder<Enchantment> enchantmentHolder
	) {
		return input.twilightforest$supportsEnchantment(enchantmentHolder);
	}
}
