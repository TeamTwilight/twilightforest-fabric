package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.MapHooks;

@Mixin(ChunkGenerator.class)
abstract class ChunkGeneratorMixin {

	@ModifyReturnValue(
		method = "findNearestMapStructure(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/HolderSet;Lnet/minecraft/core/BlockPos;IZ)Lcom/mojang/datafixers/util/Pair;",
		at = @At(
			value = "RETURN",
			ordinal = 4
		)
	)
	private @Nullable Pair<BlockPos, Holder<Structure>> tf$findNearestMapStructure(
		@Nullable Pair<BlockPos, Holder<Structure>> original,
		@Local(argsOnly = true, name = "level") final ServerLevel level,
		@Local(argsOnly = true, name = "wantedStructures") HolderSet<Structure> wantedStructures,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(argsOnly = true, name = "maxSearchRadius") int maxSearchRadius,
		@Local(argsOnly = true, name = "createReference") boolean createReference
	) {
		return MapHooks.resolveNearestNonRandomSpreadMapStructure(original, level, wantedStructures, pos, maxSearchRadius, createReference);
	}
}
