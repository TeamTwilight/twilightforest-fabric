package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(MapItem.class)
abstract class MapItemMixin {

	@WrapMethod(
		method = "getSavedData(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/Level;)Lnet/minecraft/world/level/saveddata/maps/MapItemSavedData;",
		allow = 1
	)
	private static @Nullable MapItemSavedData tf$getSavedData(
		ItemStack itemStack,
		Level level,
		Operation<MapItemSavedData> original
	) {
		return itemStack.getItem() instanceof MapItem mapItem
			? mapItem.twilightforest$getCustomMapData(itemStack, level)
			: null;
	}
}
