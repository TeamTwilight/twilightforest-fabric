package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.commands.EnchantCommand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.item.travellers_gear.TravellersArmorItem;

@Mixin(EnchantCommand.class)
abstract class EnchantCommandMixin {

	@ModifyExpressionValue(
		method = "enchant(Lnet/minecraft/commands/CommandSourceStack;Ljava/util/Collection;Lnet/minecraft/core/Holder;I)I",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/enchantment/Enchantment;canEnchant(Lnet/minecraft/world/item/ItemStack;)Z"
		)
	)
	private static boolean tf$enchant(
		boolean original,
		@Local(name = "item") ItemStack item
	) {
		return !(item.getItem() instanceof TravellersArmorItem) && original;
	}
}
