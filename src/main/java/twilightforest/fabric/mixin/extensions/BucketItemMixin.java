package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Mixin(BucketItem.class)
abstract class BucketItemMixin {

	@ModifyExpressionValue(
		method = "use(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/BucketPickup;getPickupSound()Ljava/util/Optional;"
		),
		allow = 1
	)
	private Optional<SoundEvent> tf$use(
		Optional<SoundEvent> original,
		@Local(name = "blockState") BlockState blockState,
		@Local(name = "bucketPickupBlock") BucketPickup bucketPickupBlock
	) {
		return bucketPickupBlock.twilightforest$getPickupSound(blockState);
	}
}
