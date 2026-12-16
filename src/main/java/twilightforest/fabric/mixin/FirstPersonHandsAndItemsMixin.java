package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import net.minecraft.client.player.FirstPersonHandsAndItems;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FirstPersonHandsAndItems.class)
abstract class FirstPersonHandsAndItemsMixin {

	@Shadow
	private ItemStack mainHandItem;

	@Shadow
	private ItemStack offHandItem;

	@Unique
	private static int tf$slotMainHand = 0;

	@ModifyExpressionValue(
		method = "extractMapRenderState(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/renderer/state/MapRenderState;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/MapItem;getSavedData(Lnet/minecraft/world/level/saveddata/maps/MapId;Lnet/minecraft/world/level/Level;)Lnet/minecraft/world/level/saveddata/maps/MapItemSavedData;"
		),
		allow = 1
	)
	private @Nullable MapItemSavedData tf$extractMapRenderState(
		MapItemSavedData original,
		@Local(argsOnly = true, name = "player") LocalPlayer player,
		@Local(argsOnly = true, name = "itemStack") ItemStack itemStack
	) {
		return MapItem.getSavedData(itemStack, player.level());
	}

	@Inject(
		method = "tick(Lnet/minecraft/client/player/LocalPlayer;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/player/LocalPlayer;getItemSwapScale(F)F"
		)
	)
	private void tf$tick(
		LocalPlayer player,
		CallbackInfo ci,
		@Local(name = "nextMainHand") ItemStack nextMainHand,
		@Local(name = "nextOffHand") ItemStack nextOffHand,
		@Share(value = "swapAnimMain", namespace = "tf") LocalBooleanRef swapAnimMain,
		@Share(value = "swapAnimOff", namespace = "tf") LocalBooleanRef swapAnimOff
	) {
		swapAnimMain.set(tf$shouldCauseReequipAnimation(this.mainHandItem, nextMainHand, player.getInventory().getSelectedSlot()));
		swapAnimOff.set(tf$shouldCauseReequipAnimation(this.offHandItem, nextOffHand, -1));

		if (!swapAnimMain.get() && this.mainHandItem != nextMainHand)
			this.mainHandItem = nextMainHand;

		if (!swapAnimOff.get() && this.offHandItem != nextOffHand)
			this.offHandItem = nextOffHand;
	}


	@Definition(id = "mainHandItem", field = "Lnet/minecraft/client/player/FirstPersonHandsAndItems;mainHandItem:Lnet/minecraft/world/item/ItemStack;")
	@Definition(id = "nextMainHand", local = @Local(type = ItemStack.class, ordinal = 0))
	@Expression("this.mainHandItem != nextMainHand")
	@ModifyExpressionValue(
		method = "tick",
		at = @At(value = "MIXINEXTRAS:EXPRESSION")
	)
	private boolean tf$tick$mainHandTargetHeight(
		boolean original,
		@Share(value = "swapAnimMain", namespace = "tf") LocalBooleanRef swapAnimMain
	) {
		return swapAnimMain.get();
	}

	@Definition(id = "offHandItem", field = "Lnet/minecraft/client/player/FirstPersonHandsAndItems;offHandItem:Lnet/minecraft/world/item/ItemStack;")
	@Definition(id = "nextOffHand", local = @Local(type = ItemStack.class, ordinal = 1))
	@Expression("this.offHandItem != nextOffHand")
	@ModifyExpressionValue(
		method = "tick",
		at = @At(value = "MIXINEXTRAS:EXPRESSION")
	)
	private boolean tf$tick$offHandTargetHeight(
		boolean original,
		@Share(value = "swapAnimOff", namespace = "tf") LocalBooleanRef swapAnimOff
	) {
		return swapAnimOff.get();
	}

	@Unique
	private static boolean tf$shouldCauseReequipAnimation(ItemStack from, ItemStack to, int slot) {
		boolean fromInvalid = from.isEmpty();
		boolean toInvalid = to.isEmpty();

		if (fromInvalid && toInvalid)
			return false;

		if (fromInvalid || toInvalid)
			return true;

		boolean changed = false;
		if (slot != -1) {
			changed = slot != tf$slotMainHand;
			tf$slotMainHand = slot;
		}

		return from.getItem().twilightforest$shouldCauseReequipAnimation(
			from,
			to,
			changed
		);
	}
}
