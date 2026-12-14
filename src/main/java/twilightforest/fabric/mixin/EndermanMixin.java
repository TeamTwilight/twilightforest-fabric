package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.monster.Enderman;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.init.custom.TravellersModifiersManager;

@Mixin(Enderman.class)
abstract class EndermanMixin {

	@ModifyExpressionValue(
		method = "isBeingStaredBy(Lnet/minecraft/world/entity/player/Player;)Z",
		at = @At(
			value = "INVOKE",
			target = "Ljava/util/function/Predicate;test(Ljava/lang/Object;)Z"
		),
		allow = 1
	)
	private boolean tf$isBeingStaredBy(
		boolean original,
		@Local(argsOnly = true, name = "player") Player player
	) {
		return !TravellersModifiersManager.isModifierActive(player, TravellersModifiersManager.ALL_NIGHT_GOGGLES_MODIFIER) && original;
	}
}
