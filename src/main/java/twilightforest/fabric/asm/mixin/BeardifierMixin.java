package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.common.PieceBeardifierModifier;

@Mixin(Beardifier.class)
abstract class BeardifierMixin {

	@Definition(id = "PoolElementStructurePiece", type = PoolElementStructurePiece.class)
	@Expression("? instanceof PoolElementStructurePiece")
	@ModifyExpressionValue(
		method = "forStructuresInChunk(Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/ChunkPos;)Lnet/minecraft/world/level/levelgen/Beardifier; -> Ljava/util/function/Consumer;accept",
		at = @At("MIXINEXTRAS:EXPRESSION")
	)
	private static boolean tf$forStructuresInChunk(
		boolean original,
		@Local(name = "objectList", argsOnly = true) ObjectList<Beardifier.Rigid> objectList,
		@Local(name = "structurePiece") StructurePiece structurePiece
	) {
		if (structurePiece instanceof PieceBeardifierModifier pieceBeardifierModifier) {
			if (pieceBeardifierModifier.getTerrainAdjustment() != TerrainAdjustment.NONE) {
				objectList.add(new Beardifier.Rigid(pieceBeardifierModifier.getBeardifierBox(), pieceBeardifierModifier.getTerrainAdjustment(), pieceBeardifierModifier.getGroundLevelDelta()));
			}
			return false;
		}
		return original;
	}

	@WrapOperation(
		method = "forStructuresInChunk(Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/ChunkPos;)Lnet/minecraft/world/level/levelgen/Beardifier; -> Ljava/util/function/Consumer;accept",
		at = @At(
			value = "INVOKE",
			target = "Lit/unimi/dsi/fastutil/objects/ObjectList;add(Ljava/lang/Object;)Z",
			ordinal = 2
		)
	)
	private static <K> boolean tf$forStructuresInChunk$add(
		ObjectList<K> instance,
		Object o,
		Operation<Boolean> original,
		@Local(name = "structurePiece") StructurePiece structurePiece
	) {
		return !(structurePiece instanceof PieceBeardifierModifier) && original.call(instance, o);
	}
}
