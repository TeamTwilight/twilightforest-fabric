package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Holder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.chunk.CarverOutput;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twilightforest.asmhooks.WorldgenHooks;

import java.util.Set;

@Mixin(NoiseBasedChunkGenerator.class)
abstract class NoiseBasedChunkGeneratorMixin {

	@ModifyExpressionValue(
		method = "createNoiseChunk(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/levelgen/blending/Blender;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/levelgen/NoiseSettings;)Lnet/minecraft/world/level/levelgen/NoiseChunk;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/Beardifier;forStructuresInChunk(Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/ChunkPos;)Lnet/minecraft/world/level/levelgen/Beardifier;"
		)
	)
	private Beardifier tf$createNoiseChunk(
		Beardifier original,
		@Local(argsOnly = true, name = "chunk") ChunkAccess chunk,
		@Local(argsOnly = true, name = "structureManager") StructureManager structureManager,
		@Local(argsOnly = true, name = "randomState") RandomState randomState
	) {
		return WorldgenHooks.gatherCustomTerrain(original, structureManager, chunk, randomState);
	}

	@Inject(
		method = "lambda$buildTerrain$0",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/NoiseBasedChunkGenerator;buildSurface(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/NoiseChunk;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/biome/BiomeManager;Ljava/util/Set;Lnet/minecraft/world/level/levelgen/material/rule/MaterialRule;)V",
			shift = At.Shift.AFTER
		)
	)
	private void tf$buildTerrain(
		ChunkAccess chunk,
		StructureManager structureManager,
		Blender blender,
		RandomState randomState,
		NoiseSettings noiseSettings,
		BiomeManager biomeManager,
		Set<Holder<Biome>> possibleBiomes,
		@Nullable WorldGenRegion carverBiomeRegion,
		CallbackInfoReturnable<ChunkAccess> cir
	) {
		WorldgenHooks.chunkBlanketing(chunk, carverBiomeRegion);
	}

	@ModifyArg(
		method = "generateCarvers(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/blending/Blender;Lnet/minecraft/world/level/levelgen/NoiseChunk;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/biome/BiomeManager;Lnet/minecraft/server/level/WorldGenRegion;Lnet/minecraft/world/level/levelgen/material/rule/MaterialRule;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/carver/WorldCarver;carve(Lnet/minecraft/world/level/levelgen/WorldGenerationContext;Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/chunk/CarverOutput;)Z"
		),
		index = 4
	)
	private CarverOutput tf$generateCarvers(
		CarverOutput output,
		@Local(argsOnly = true, name = "chunk") ChunkAccess chunk,
		@Local(argsOnly = true, name = "blender") Blender blender,
		@Local(argsOnly = true, name = "noiseChunk") NoiseChunk noiseChunk,
		@Local(argsOnly = true, name = "randomState") RandomState randomState,
		@Local(argsOnly = true, name = "biomeManager") BiomeManager biomeManager,
		@Local(argsOnly = true, name = "carverBiomeRegion") @Nullable WorldGenRegion carverBiomeRegion,
		@Local(argsOnly = true, name = "materialRule") MaterialRule materialRule,
		@Local(name = "carver") WorldCarver carver
	) {
		return WorldgenHooks.carverOutput(output, carver, (NoiseBasedChunkGenerator) (Object) this, chunk, blender, noiseChunk, randomState, biomeManager, carverBiomeRegion, materialRule);
	}
}
