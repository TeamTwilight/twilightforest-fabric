package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jspecify.annotations.Nullable;

public interface TwilightForestStructureProcessorExtension {

	default StructureTemplate.@Nullable StructureBlockInfo twilightforest$processBlock(LevelReader level, BlockPos targetPosition, BlockPos referencePos, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo processedBlockInfo, StructurePlaceSettings settings) {
		return self().processBlock(level, targetPosition, referencePos, originalBlockInfo.pos(), processedBlockInfo, settings);
	}

	private StructureProcessor self() {
		return (StructureProcessor) this;
	}
}
