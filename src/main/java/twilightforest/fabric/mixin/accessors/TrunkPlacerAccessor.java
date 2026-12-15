package twilightforest.fabric.mixin.accessors;

import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(TrunkPlacer.class)
public interface TrunkPlacerAccessor {

	@Accessor("heightRandA")
	int tf$getHeightRandA();

	@Accessor("heightRandB")
	int tf$getHeightRandB();
}
