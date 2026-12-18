package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import twilightforest.events.TravellersGearEvents;
import twilightforest.init.TFDataComponents;
import twilightforest.init.custom.TravellersModifiersManager;

@Mixin(targets = "net.minecraft.world.inventory.GrindstoneMenu$4")
abstract class GrindStoneMenu$4Mixin {

	@Shadow
	@Final
	GrindstoneMenu this$0;

	@WrapMethod(
		method = "onTake(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V",
		allow = 1
	)
	private void tf$onTake(
		Player player,
		ItemStack carried,
		Operation<Void> original
	) {
		ItemStack top = this$0.repairSlots.getItem(0);
		ItemStack bottom = this$0.repairSlots.getItem(1);
		TravellersGearEvents.returnModifierItems(player, top, bottom, TravellersModifiersManager.SWAP_HOTBAR_MODIFIER, DataComponents.CONTAINER, ItemContainerContents::nonEmptyItemCopyStream);
		TravellersGearEvents.returnModifierItems(player, top, bottom, TravellersModifiersManager.ITEM_DISPLAY_MODIFIER, TFDataComponents.ITEM_DISPLAY.value(), contents -> contents.items().stream());
		original.call(player, carried);
	}
}
