package twilightforest.fabric.asm.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ServerLevel.class)
public interface ServerLevelAccessor {

	@Invoker("findLightningTargetAround")
	BlockPos tf$invokeFindLightningTargetAround(BlockPos pos);
}
