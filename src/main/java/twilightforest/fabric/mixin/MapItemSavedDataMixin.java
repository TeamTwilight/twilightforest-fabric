package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.components.item.ItemDisplayContents;
import twilightforest.init.TFDataComponents;
import twilightforest.init.custom.TravellersModifiersManager;

import java.util.function.Predicate;

@Mixin(MapItemSavedData.class)
abstract class MapItemSavedDataMixin {

	@WrapOperation(
		method = "tickCarriedBy(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/decoration/ItemFrame;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/player/Inventory;contains(Ljava/util/function/Predicate;)Z"
		),
		expect = 2
	)
	private boolean tf$tickCarriedBy(
		Inventory instance,
		Predicate<ItemStack> predicate,
		Operation<Boolean> original
	) {
		boolean o = original.call(instance, predicate);
		if (o)
			return true;
		ItemStack headStack = instance.player.getItemBySlot(EquipmentSlot.HEAD);
		if (!TravellersModifiersManager.isModifierActive(instance.player, headStack, TravellersModifiersManager.ITEM_DISPLAY_MODIFIER))
			return false;
		ItemDisplayContents contents = headStack.get(TFDataComponents.ITEM_DISPLAY.value());
		if (contents == null || contents.isEmpty())
			return false;
		NonNullList<ItemStack> items = contents.items();
		int activeMapSlot = contents.findActiveMapSlot();
		if (activeMapSlot < 0)
			return false;
		ItemStack map = items.get(activeMapSlot);
		return !map.isEmpty() && predicate.test(map);
	}
}
