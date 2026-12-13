package twilightforest.fabric.mixin.events;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import twilightforest.fabric.TFCommonEvents;

@Mixin(targets = "net.minecraft.world.inventory.GrindstoneMenu$4")
abstract class GrindStoneMenu$4Mixin {

	@Shadow
	@Final
	GrindstoneMenu this$0;

	@WrapMethod(
		method = "onTake(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V -> Ljava/util/function/BiConsumer;",
		allow = 1
	)
	private void tf$onTake(
		Level level,
		BlockPos pos,
		Operation<Void> original,
		@Local(argsOnly = true, name = "player") Player player
	) {
		TFCommonEvents.GRINDSTONE_TAKE.invoker().grindstoneTake(player, this$0.repairSlots.getItem(0), this$0.repairSlots.getItem(1));
		original.call(level, pos);
	}
}
