package twilightforest.asmhooks;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.random.Weighted;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.chunk.CarverOutput;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pieces.PiecesContainer;
import org.jspecify.annotations.Nullable;
import twilightforest.events.EntityEvents;
import twilightforest.init.custom.ChunkBlanketProcessors;
import twilightforest.world.components.carver.BlockAwareCarver;
import twilightforest.world.components.carver.TFCarverBlockOutput;
import twilightforest.world.components.chunkgenerators.CustomTerrainBeardifier;
import twilightforest.world.components.structures.CustomDensitySource;
import twilightforest.world.components.structures.util.CustomStructureData;

import java.util.ArrayList;
import java.util.List;

public final class WorldgenHooks {

	public static Beardifier gatherCustomTerrain(Beardifier vanilla, StructureManager structureManager, ChunkAccess chunkAccess, RandomState randomState) {
		ChunkPos chunkPos = chunkAccess.getPos();
		List<StructureStart> structureStarts = structureManager.startsForStructure(chunkPos.x(), chunkPos.z(), s -> s instanceof CustomDensitySource);

		if (structureStarts.isEmpty())
			return vanilla;

		ObjectArrayList<DensitySampler> customStructureTerraforms = new ObjectArrayList<>(structureStarts.size());

		for (StructureStart structureStart : structureStarts)
			if (structureStart.getStructure() instanceof CustomDensitySource customDensitySource)
				customStructureTerraforms.add(customDensitySource.getStructureTerraformer(chunkPos, structureStart, randomState));

		return customStructureTerraforms.isEmpty() ? vanilla : new CustomTerrainBeardifier(vanilla, customStructureTerraforms);
	}

	public static void chunkBlanketing(ChunkAccess access, @Nullable WorldGenRegion region) {
		if (region == null)
			return;
		ChunkBlanketProcessors.chunkBlanketing(access, region);
	}

	public static StructureStart loadStaticStart(StructureStart start, PiecesContainer piecesContainer, CompoundTag nbt) {
		if (start.getStructure() instanceof CustomStructureData s)
			return s.forDeserialization(start.getStructure(), start.getChunkPos(), start.getReferences(), piecesContainer, nbt);
		return start;
	}

	public static CarverOutput carverOutput(CarverOutput mask, WorldCarver carver, ChunkGenerator generator, ChunkAccess chunk, Blender blender, NoiseChunk noiseChunk, RandomState randomState, BiomeManager biomeManager, @Nullable WorldGenRegion carverBiomeRegion, MaterialRule materialRule) {
		if (carver instanceof BlockAwareCarver blockAwareCarver)
			return new TFCarverBlockOutput(blockAwareCarver, mask, generator, chunk, blender, noiseChunk, randomState, biomeManager, carverBiomeRegion, materialRule);
		return mask;
	}

	public static WeightedList<MobSpawnSettings.SpawnerData> handleStructureSpawns(WeightedList<MobSpawnSettings.SpawnerData> o, StructureManager structureManager, MobCategory mobCategory, BlockPos pos) {
		List<Weighted<MobSpawnSettings.SpawnerData>> potentialSpawns = new ArrayList<>();
		EntityEvents.gatherPotentialSpawns(structureManager, mobCategory, pos, potentialSpawns::add);
		return potentialSpawns.isEmpty() ? o : WeightedList.of(potentialSpawns);
	}
}
