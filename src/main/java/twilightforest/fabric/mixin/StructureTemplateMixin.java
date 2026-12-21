package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestStructureProcessorExtension;
import twilightforest.fabric.util.ExtensionUtil;

@Mixin(StructureTemplate.class)
abstract class StructureTemplateMixin {

	@WrapOperation(
		method = "processBlockInfos(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructurePlaceSettings;Ljava/util/List;)Ljava/util/List;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructureProcessor;processBlock(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructureTemplate$StructureBlockInfo;Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructurePlaceSettings;)Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructureTemplate$StructureBlockInfo;"
		)
	)
	private static StructureTemplate.@Nullable StructureBlockInfo tf$processBlockInfos(
		StructureProcessor instance,
		LevelReader level,
		BlockPos targetPosition,
		BlockPos referencePos,
		BlockPos templateRelativePos,
		StructureTemplate.StructureBlockInfo processedBlockInfo,
		StructurePlaceSettings settings,
		Operation<StructureTemplate.StructureBlockInfo> original,
		@Local(name = "blockInfo") StructureTemplate.StructureBlockInfo blockInfo
	) {
		return ExtensionUtil.overridesMethod(instance, TwilightForestStructureProcessorExtension.class, "twilightforest$processBlock", LevelReader.class, BlockPos.class, BlockPos.class, StructureTemplate.StructureBlockInfo.class, StructureTemplate.StructureBlockInfo.class, StructurePlaceSettings.class)
			? instance.twilightforest$processBlock(level, targetPosition, referencePos, blockInfo, processedBlockInfo, settings)
			: original.call(instance, level, targetPosition, referencePos, templateRelativePos, processedBlockInfo, settings);
	}
}
