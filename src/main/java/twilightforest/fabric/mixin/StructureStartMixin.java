package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pieces.PiecesContainer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.WorldgenHooks;

@Mixin(StructureStart.class)
abstract class StructureStartMixin {

	@Shadow
	@Final
	private PiecesContainer pieceContainer;

	@ModifyReturnValue(
		method = "loadStaticStart(Lnet/minecraft/world/level/levelgen/structure/pieces/StructurePieceSerializationContext;Lnet/minecraft/nbt/CompoundTag;J)Lnet/minecraft/world/level/levelgen/structure/StructureStart;",
		at = @At(
			value = "RETURN",
			ordinal = 2
		)
	)
	private static StructureStart tf$loadStaticStart(
		StructureStart original,
		@Local(argsOnly = true, name = "tag") CompoundTag tag,
		@Local(name = "pieces") PiecesContainer pieces
	) {
		return WorldgenHooks.loadStaticStart(original, pieces, tag);
	}
}
