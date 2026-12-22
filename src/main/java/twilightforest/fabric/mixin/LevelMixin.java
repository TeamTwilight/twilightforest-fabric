package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twilightforest.asmhooks.BlockHooks;
import twilightforest.fabric.util.PartEntity;

import java.util.List;
import java.util.function.Predicate;

@Mixin(Level.class)
abstract class LevelMixin {

	@ModifyReturnValue(
		method = "getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;",
		at = @At("RETURN")
	)
	private List<Entity> carminite$appendPartEntitiesFirst(
		List<Entity> original,
		@Local(argsOnly = true, name = "except") @Nullable Entity except,
		@Local(argsOnly = true, name = "bb") AABB bb,
		@Local(argsOnly = true, name = "selector") Predicate<? super Entity> selector
	) {
		for (PartEntity<?> partEntity : ((Level) (Object) this).twilightforest$parts())
			if (partEntity != except && partEntity.getParent() != except && selector.test(partEntity) && bb.intersects(partEntity.getBoundingBox()))
				original.add(partEntity);
		return original;
	}

	@Inject(
		method = "getEntities(Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;Ljava/util/List;I)V",
		at = @At("TAIL")
	)
	private <T extends Entity> void tf$getEntitiesSecond(
		EntityTypeTest<Entity, T> type,
		AABB bb,
		Predicate<? super T> selector,
		List<? super T> output,
		int maxResults, CallbackInfo ci
	) {
		for (PartEntity<?> p : ((Level) (Object) this).twilightforest$parts()) {
			T t = type.tryCast(p);
			if (t != null && t.getBoundingBox().intersects(bb) && selector.test(t)) {
				output.add(t);
				if (output.size() >= maxResults)
					break;
			}
		}
	}

	@Inject(
		method = "hasEntities(Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Z",
		at = @At("TAIL")
	)
	private <T extends Entity> void tf$hasEntities(
		EntityTypeTest<Entity, T> type,
		AABB bb,
		Predicate<? super T> selector,
		CallbackInfoReturnable<Boolean> cir,
		@Local(name = "hasEntities") MutableBoolean hasEntities
	) {
		for (PartEntity<?> partEntity : ((Level) (Object) this).twilightforest$parts()) {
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
		expect = 4
	)
	private Biome.Precipitation tf$precipitationAt(
		Biome.Precipitation original,
		@Local(argsOnly = true, name = "pos") BlockPos pos
	) {
		return BlockHooks.precipitationAt(original, (Level) (Object) this, pos);
	}
}
