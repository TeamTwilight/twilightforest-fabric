package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import twilightforest.init.custom.ChunkBlanketProcessors;
import twilightforest.world.components.carver.BlockAwareCarver;
import twilightforest.world.components.carver.TFCarverBlockOutput;
import twilightforest.world.components.chunkgenerators.CustomTerrainBeardifier;
import twilightforest.world.components.structures.CustomDensitySource;

import java.util.List;
import java.util.Set;

@Mixin(NoiseBasedChunkGenerator.class)
abstract class NoiseBasedChunkGeneratorMixin {

	@ModifyExpressionValue(
		method = "createNoiseChunk(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/levelgen/blending/Blender;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/levelgen/NoiseSettings;)Lnet/minecraft/world/level/levelgen/NoiseChunk;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/Beardifier;forStructuresInChunk(Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/ChunkPos;)Lnet/minecraft/world/level/levelgen/Beardifier;"
		),
		allow = 1
	)
	private Beardifier tf$createNoiseChunk(
		Beardifier original,
		@Local(argsOnly = true, name = "chunk") ChunkAccess chunk,
		@Local(argsOnly = true, name = "structureManager") StructureManager structureManager,
		@Local(argsOnly = true, name = "randomState") RandomState randomState
	) {
		ChunkPos chunkPos = chunk.getPos();
		List<StructureStart> structureStarts = structureManager.startsForStructure(chunkPos.x(), chunkPos.z(), s -> s instanceof CustomDensitySource);
		if (structureStarts.isEmpty())
			return original;
		ObjectArrayList<DensitySampler> customStructureTerraforms = new ObjectArrayList<>(structureStarts.size());
		for (StructureStart structureStart : structureStarts)
			if (structureStart.getStructure() instanceof CustomDensitySource customDensitySource)
				customStructureTerraforms.add(customDensitySource.getStructureTerraformer(chunkPos, structureStart, randomState));
		return customStructureTerraforms.isEmpty()
			? original
			: new CustomTerrainBeardifier(original, customStructureTerraforms);
	}

	@Inject(
		method = "lambda$buildTerrain$0",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/NoiseBasedChunkGenerator;buildSurface(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/NoiseChunk;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/biome/BiomeManager;Ljava/util/Set;Lnet/minecraft/world/level/levelgen/material/rule/MaterialRule;)V",
			shift = At.Shift.AFTER
		),
		allow = 1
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
		if (carverBiomeRegion == null)
			return;
		ChunkBlanketProcessors.chunkBlanketing(chunk, carverBiomeRegion);
	}

	@ModifyArgs(
		method = "generateCarvers(Lnet/minecraft/world/level/chunk/ChunkAccess;Lnet/minecraft/world/level/levelgen/blending/Blender;Lnet/minecraft/world/level/levelgen/NoiseChunk;Lnet/minecraft/world/level/levelgen/RandomState;Lnet/minecraft/world/level/biome/BiomeManager;Lnet/minecraft/server/level/WorldGenRegion;Lnet/minecraft/world/level/levelgen/material/rule/MaterialRule;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/carver/WorldCarver;carve(Lnet/minecraft/world/level/levelgen/WorldGenerationContext;Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/chunk/CarverOutput;)Z"
		),
		allow = 1
	)
	private void tf$generateCarvers(
		Args args,
		@Local(argsOnly = true, name = "chunk") ChunkAccess chunk,
		@Local(argsOnly = true, name = "blender") Blender blender,
		@Local(argsOnly = true, name = "noiseChunk") NoiseChunk noiseChunk,
		@Local(argsOnly = true, name = "randomState") RandomState randomState,
		@Local(argsOnly = true, name = "biomeManager") BiomeManager biomeManager,
		@Local(argsOnly = true, name = "carverBiomeRegion") @Nullable WorldGenRegion carverBiomeRegion,
		@Local(argsOnly = true, name = "materialRule") MaterialRule materialRule,
		@Local(name = "mask") CarvingMask mask,
		@Local(name = "carver") WorldCarver carver
	) {
		if (carver instanceof BlockAwareCarver blockAwareCarver)
			args.set(4, new TFCarverBlockOutput(blockAwareCarver, mask, (NoiseBasedChunkGenerator) (Object) this, chunk, blender, noiseChunk, randomState, biomeManager, carverBiomeRegion, materialRule));
	}
}
