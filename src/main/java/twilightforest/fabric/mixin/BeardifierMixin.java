package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.PieceBeardifierModifier;

import java.util.List;

@Mixin(Beardifier.class)
abstract class BeardifierMixin {

	@Definition(id = "PoolElementStructurePiece", type = PoolElementStructurePiece.class)
	@Expression("? instanceof PoolElementStructurePiece")
	@ModifyExpressionValue(
		method = "forStructuresInChunk(Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/ChunkPos;)Lnet/minecraft/world/level/levelgen/Beardifier;",
		at = @At("MIXINEXTRAS:EXPRESSION"),
		allow = 1
	)
	private static boolean tf$forStructuresInChunk(
		boolean original,
		@Local(name = "rigids") List<Beardifier.Rigid> rigids,
		@Local(name = "piece") StructurePiece piece,
		@Local(name = "anyPieceBoundingBox") LocalRef<BoundingBox> anyPieceBoundingBox
	) {
		if (piece instanceof PieceBeardifierModifier pieceBeardifierModifier) {
			if (pieceBeardifierModifier.getTerrainAdjustment() != TerrainAdjustment.NONE) {
				rigids.add(new Beardifier.Rigid(pieceBeardifierModifier.getBeardifierBox(), pieceBeardifierModifier.getTerrainAdjustment(), pieceBeardifierModifier.getGroundLevelDelta()));
				anyPieceBoundingBox.set(Beardifier.includeBoundingBox(anyPieceBoundingBox.get(), pieceBeardifierModifier.getBeardifierBox()));
			}
			return false;
		}
		return original;
	}

	@WrapOperation(
		method = "forStructuresInChunk(Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/ChunkPos;)Lnet/minecraft/world/level/levelgen/Beardifier;",
		at = @At(
			value = "INVOKE",
			target = "Ljava/util/List;add(Ljava/lang/Object;)Z",
			ordinal = 2
		),
		allow = 1
	)
	private static <E> boolean tf$forStructuresInChunk$add(
		List<Beardifier.Rigid> instance,
		E e,
		Operation<Boolean> original,
		@Local(name = "piece") StructurePiece piece
	) {
		return !(piece instanceof PieceBeardifierModifier) && original.call(instance, e);
	}

	@WrapOperation(
		method = "forStructuresInChunk(Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/ChunkPos;)Lnet/minecraft/world/level/levelgen/Beardifier;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/Beardifier;includeBoundingBox(Lnet/minecraft/world/level/levelgen/structure/BoundingBox;Lnet/minecraft/world/level/levelgen/structure/BoundingBox;)Lnet/minecraft/world/level/levelgen/structure/BoundingBox;",
			ordinal = 2
		),
		allow = 1
	)
	private static BoundingBox tf$forStructuresInChunk$includeBoundingBox(
		BoundingBox encompassingBox,
		BoundingBox newBox,
		Operation<BoundingBox> original,
		@Local(name = "piece") StructurePiece piece
	) {
		return (piece instanceof PieceBeardifierModifier) ? encompassingBox : original.call(encompassingBox, newBox);
	}
}
