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
import twilightforest.asmhooks.MultipartHooks;

import java.util.List;
import java.util.function.Predicate;

@Mixin(Level.class)
abstract class LevelMixin {

	@ModifyReturnValue(
		method = "getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;",
		at = @At("RETURN")
	)
	private List<Entity> tf$getEntities(
		List<Entity> original,
		@Local(argsOnly = true, name = "except") @Nullable Entity except,
		@Local(argsOnly = true, name = "bb") AABB bb,
		@Local(argsOnly = true, name = "selector") Predicate<? super Entity> selector
	) {
		return MultipartHooks.getMultipartEntities(original, (Level) (Object) this, except, bb, selector);
	}

	@Inject(
		method = "getEntities(Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;Ljava/util/List;I)V",
		at = @At("TAIL")
	)
	private <T extends Entity> void tf$getEntities$typeTest(
		EntityTypeTest<Entity, T> type,
		AABB bb,
		Predicate<? super T> selector,
		List<? super T> output,
		int maxResults,
		CallbackInfo ci
	) {
		MultipartHooks.getMultipartEntitiesWithTypeTest((Level) (Object) this, type, bb, selector, output, maxResults);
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
		MultipartHooks.hasMultipartEntities((Level) (Object) this, type, bb, selector, hasEntities);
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
