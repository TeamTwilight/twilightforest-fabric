package twilightforest.fabric.interfaces.extensions;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;

public interface TwilightForestBucketPickupExtension {

	default Optional<SoundEvent> twilightforest$getPickupSound(BlockState state) {
		return self().getPickupSound();
	}

	private BucketPickup self() {
		return (BucketPickup) this;
	}
}
