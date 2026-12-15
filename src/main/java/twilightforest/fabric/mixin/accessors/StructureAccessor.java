package twilightforest.fabric.mixin.accessors;

import net.minecraft.world.level.levelgen.structure.Structure;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Optional;

@Mixin(Structure.class)
public interface StructureAccessor {

	@Invoker("findGenerationPoint")
	Optional<Structure.GenerationStub> tf$findGenerationPoint(Structure.GenerationContext context);
}
