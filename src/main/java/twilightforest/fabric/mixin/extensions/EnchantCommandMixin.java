package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.server.commands.EnchantCommand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EnchantCommand.class)
abstract class EnchantCommandMixin {

	@ModifyExpressionValue(
		method = "enchant(Lnet/minecraft/commands/CommandSourceStack;Ljava/util/Collection;Lnet/minecraft/core/Holder;I)I",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/enchantment/Enchantment;canEnchant(Lnet/minecraft/world/item/ItemStack;)Z"
		),
		allow = 1
	)
	private static boolean tf$enchant(
		boolean original,
		@Local(argsOnly = true, name = "enchantmentHolder") Holder<Enchantment> enchantmentHolder,
		@Local(name = "item") ItemStack item
	) {
		return item.twilightforest$supportsEnchantment(enchantmentHolder);
	}
}
