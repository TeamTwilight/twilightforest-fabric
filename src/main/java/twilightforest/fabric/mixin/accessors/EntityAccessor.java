package twilightforest.fabric.mixin.accessors;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Entity.class)
public interface EntityAccessor {

	@Accessor("stuckSpeedMultiplier")
	Vec3 tf$getStuckSpeedMultiplier();

	@Accessor("stuckSpeedMultiplier")
	void tf$setStuckSpeedMultiplier(Vec3 stuckSpeedMultiplier);
}
