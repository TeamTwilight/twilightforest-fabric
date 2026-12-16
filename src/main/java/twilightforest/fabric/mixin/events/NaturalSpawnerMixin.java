package twilightforest.fabric.mixin.events;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.util.random.Weighted;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.MobSpawnSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.events.EntityEvents;

import java.util.ArrayList;
import java.util.List;

@Mixin(NaturalSpawner.class)
abstract class NaturalSpawnerMixin {

	@ModifyExpressionValue(
		method = "mobsAt(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/chunk/ChunkGenerator;Lnet/minecraft/world/entity/MobCategory;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/util/random/WeightedList;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/chunk/ChunkGenerator;getMobsAt(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/entity/MobCategory;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/util/random/WeightedList;"
		),
		allow = 1
	)
	private static WeightedList<MobSpawnSettings.SpawnerData> tf$mobsAt(
		WeightedList<MobSpawnSettings.SpawnerData> original,
		@Local(argsOnly = true, name = "structureManager") StructureManager structureManager,
		@Local(argsOnly = true, name = "mobCategory") MobCategory mobCategory,
		@Local(argsOnly = true, name = "pos") BlockPos pos
	) {
		List<Weighted<MobSpawnSettings.SpawnerData>> potentialSpawns = new ArrayList<>();

		EntityEvents.gatherPotentialSpawns(
			structureManager,
			mobCategory,
			pos,
			potentialSpawns::add
		);

		return potentialSpawns.isEmpty()
			? original
			: WeightedList.of(potentialSpawns);
	}
}
