package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.init.TFAdvancements;
import twilightforest.init.TFDataComponents;
import twilightforest.init.TFItems;
import twilightforest.init.custom.TravellersModifiersManager;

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
		if (instance.is(TFItems.MOONWORM_QUEEN))
			player.level().playLocalSound(player.blockPosition(), SoundEvents.CAMEL_EAT, SoundSource.PLAYERS, 0.75F, 1.5F + (player.getRandom().nextFloat() * 0.25F), false);
		if (player instanceof ServerPlayer serverPlayer && instance.has(TFDataComponents.IS_TRAVELLERS_GEAR.value())) {
			ItemStack compareStack = ItemStack.EMPTY;
			for (int i = 0; i < this.craftSlots.getContainerSize(); i++)
				if (this.craftSlots.getItem(i).is(instance.getItem()))
					compareStack = this.craftSlots.getItem(i);
			if (!compareStack.isEmpty()) {
				var oldMods = TravellersModifiersManager.findAllInsertableModifiers(serverPlayer, compareStack);
				TravellersModifiersManager.findAllInsertableModifiers(serverPlayer, instance).stream()
					.filter(modifier -> !oldMods.contains(modifier)).toList()
					.forEach(modifier -> TFAdvancements.ADD_MODIFIER.value().trigger(serverPlayer, modifier.key().identifier()));
			}
		}
	}
}
