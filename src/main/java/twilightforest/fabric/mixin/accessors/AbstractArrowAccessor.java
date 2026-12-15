package twilightforest.fabric.mixin.accessors;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractArrow.class)
public interface AbstractArrowAccessor {

	@Invoker("doPostHurtEffects")
	void tf$doPostHurtEffects(LivingEntity mob);
}
