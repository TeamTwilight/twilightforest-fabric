package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.MapHooks;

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
		return MapHooks.updateMapsInGoggles(instance, predicate, original.call(instance, predicate));
	}
}
