package twilightforest.fabric.asm.mixin;

import net.minecraft.world.entity.ai.control.MoveControl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MoveControl.class)
public interface MoveControlAccessor {

	@Accessor("operation")
	void tf$setOperation(MoveControl.Operation operation);
}
