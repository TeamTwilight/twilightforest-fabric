package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twilightforest.TFCommon;
import twilightforest.block.CloudBlock;
import twilightforest.fabric.interfaces.extensions.TwilightForestLevelExtension;
import twilightforest.fabric.util.PartEntity;

import java.util.List;
import java.util.function.Predicate;

@Mixin(Level.class)
abstract class LevelMixin implements TwilightForestLevelExtension {

	@Unique
	private final Int2ObjectMap<PartEntity<?>> tf$multipartMap = new Int2ObjectOpenHashMap<>();

	@Override
	public Int2ObjectMap<PartEntity<?>> twilightforest$getPartEntityMap() {
		return tf$multipartMap;
	}

	@Inject(
		method = "getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;",
		at = @At("TAIL"),
		allow = 1
	)
	private void carminite$appendPartEntitiesFirst(
		@Nullable Entity except,
		AABB bb,
		Predicate<? super Entity> selector,
		CallbackInfoReturnable<List<Entity>> cir,
		@Local(name = "output") List<Entity> output
	) {
		for (PartEntity<?> partEntity : twilightforest$getPartEntityMap().values())
			if (partEntity != except && partEntity.getBoundingBox().intersects(bb) && selector.test(partEntity))
				output.add(partEntity);
	}

	@Inject(
		method = "getEntities(Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;",
		at = @At("TAIL"),
		allow = 1
	)
	private <T extends Entity> void tf$appendPartEntitiesSecond(
		EntityTypeTest<Entity, T> type,
		AABB bb,
		Predicate<? super T> selector,
		CallbackInfoReturnable<List<T>> cir,
		@Local(name = "output") List<Entity> output
	) {
		for (PartEntity<?> partEntity : twilightforest$getPartEntityMap().values()) {
			T t = type.tryCast(partEntity);
			if (t != null && t.getBoundingBox().intersects(bb) && selector.test(t))
				output.add(t);
		}
	}

	@Inject(
		method = "hasEntities(Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Z",
		at = @At("TAIL"),
		allow = 1
	)
	private <T extends Entity> void tf$hasEntities(
		EntityTypeTest<Entity, T> type,
		AABB bb,
		Predicate<? super T> selector,
		CallbackInfoReturnable<Boolean> cir,
		@Local(name = "hasEntities") MutableBoolean hasEntities
	) {
		for (PartEntity<?> partEntity : twilightforest$getPartEntityMap().values()) {
			T t = type.tryCast(partEntity);
			if (t != null && t.getBoundingBox().intersects(bb) && selector.test(t)) {
				hasEntities.setTrue();
				break;
			}
		}
	}

	@ModifyReturnValue(
		method = "precipitationAt(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;",
		at = @At("RETURN"),
		allow = 4
	)
	private Biome.Precipitation tf$precipitationAt(
		Biome.Precipitation original,
		@Local(argsOnly = true, name = "pos") BlockPos pos
	) {
		Level self = (Level) (Object) this;
		if (original != Biome.Precipitation.RAIN && TFCommon.config().getCommonCloudBlockPrecipitationDistance() > 0) {
			if (!self.hasChunkAt(pos))
				return original;
			LevelChunk chunk = self.getChunkAt(pos);
			for (int y = pos.getY(); y < pos.getY() + TFCommon.config().getCommonCloudBlockPrecipitationDistance(); y++) {
				BlockPos newPos = pos.atY(y);
				BlockState state = chunk.getBlockState(newPos);
				if (state.getBlock() instanceof CloudBlock cloudBlock) {
					return cloudBlock.getCurrentPrecipitation(newPos, self, self.getRainLevel(1.0F)).getLeft();
				}
				if (Heightmap.Types.MOTION_BLOCKING.isOpaque().test(state)) {
					return original;
				}
			}
		}
		return original;
	}
}
