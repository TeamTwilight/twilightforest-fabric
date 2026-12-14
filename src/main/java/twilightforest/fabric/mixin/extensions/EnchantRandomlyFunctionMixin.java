package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EnchantRandomlyFunction.class)
abstract class EnchantRandomlyFunctionMixin {

	@ModifyExpressionValue(
		method = "lambda$run$1",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/enchantment/Enchantment;canEnchant(Lnet/minecraft/world/item/ItemStack;)Z"
		),
		allow = 1
	)
	private static boolean tf$run(
		boolean original,
		@Local(argsOnly = true, name = "itemStack") ItemStack itemStack,
		@Local(argsOnly = true, name = "candidate") Holder<Enchantment> candidate
	) {
		return itemStack.twilightforest$supportsEnchantment(candidate);
	}
}
