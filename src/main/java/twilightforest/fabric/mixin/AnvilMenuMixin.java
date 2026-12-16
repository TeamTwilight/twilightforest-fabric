package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.init.TFDataComponents;

@Mixin(AnvilMenu.class)
abstract class AnvilMenuMixin extends ItemCombinerMenu {

	@Shadow
	@Final
	private DataSlot cost;

	@Shadow
	private int repairItemCountCost;

	public AnvilMenuMixin(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, ContainerLevelAccess access, ItemCombinerMenuSlotDefinition itemInputSlots) {
		super(menuType, containerId, inventory, access, itemInputSlots);
	}

	@WrapMethod(
		method = "createResult()V",
		allow = 1
	)
	private void tf$createResult(Operation<Void> original) {
		original.call();
		ItemStack leftInput = this.inputSlots.getItem(0);
		ItemStack rightInput = this.inputSlots.getItem(1);
		if (!leftInput.isEmpty() && leftInput.has(TFDataComponents.IS_TRAVELLERS_GEAR.value()) && rightInput.has(TFDataComponents.IS_TRAVELLERS_GEAR.value())) {
			this.resultSlots.setItem(0, ItemStack.EMPTY);
			this.cost.set(0);
			this.repairItemCountCost = 0;
		}
	}

	@ModifyExpressionValue(
		method = "createResult()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/enchantment/Enchantment;canEnchant(Lnet/minecraft/world/item/ItemStack;)Z"
		),
		allow = 1
	)
	private boolean tf$createResult$canEnchant(
		boolean original,
		@Local(name = "input") ItemStack input,
		@Local(name = "enchantmentHolder") Holder<Enchantment> enchantmentHolder
	) {
		return input.twilightforest$supportsEnchantment(enchantmentHolder);
	}
}
