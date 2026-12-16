package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.TFCommonEvents;

@Mixin(ResultSlot.class)
abstract class ResultSlotMixin {

	@Shadow
	@Final
	private CraftingContainer craftSlots;

	@WrapOperation(
		method = "checkTakeAchievements(Lnet/minecraft/world/item/ItemStack;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/ItemStack;onCraftedBy(Lnet/minecraft/world/entity/player/Player;I)V"
		),
		allow = 1
	)
	private void tf$checkTakeAchievements(
		ItemStack instance,
		Player player,
		int craftCount,
		Operation<Void> original
	) {
		original.call(instance, player, craftCount);
		TFCommonEvents.PLAYER_ITEM_CRAFTED.invoker().playerItemCrafted(player, instance, this.craftSlots);
	}
}
