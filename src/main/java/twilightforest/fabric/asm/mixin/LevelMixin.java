package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twilightforest.fabric.common.PartEntity;
import twilightforest.fabric.injections.TFLevelExtension;

import java.util.List;
import java.util.function.Predicate;

@Mixin(Level.class)
abstract class LevelMixin implements TFLevelExtension {

	@Unique
	final Int2ObjectMap<PartEntity<?>> tf$multiparts = new Int2ObjectOpenHashMap<>();

	@Override
	public Int2ObjectMap<PartEntity<?>> twilightforest$getPartEntityMap() {
		return tf$multiparts;
	}

	@Inject(
		method = "getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;",
		at = @At("TAIL")
	)
	private void tf$getEntities(
		Entity entity,
		AABB area,
		Predicate<? super Entity> predicate,
		CallbackInfoReturnable<List<Entity>> cir,
		@Local(name = "list") List<Entity> list
	) {
		for (PartEntity<?> p : this.twilightforest$getPartEntities())
			if (p != entity && p.getBoundingBox().intersects(area) && predicate.test(p))
				list.add(p);
	}

	@Inject(
		method = "getEntities(Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;Ljava/util/List;I)V",
		at = @At("TAIL")
	)
	private <T extends Entity> void tf$getEntities(
		EntityTypeTest<Entity, T> entityTypeTest,
		AABB bounds,
		Predicate<? super T> predicate,
		List<? super T> output,
		int maxResults,
		CallbackInfo ci
	) {
		for (PartEntity<?> p : this.twilightforest$getPartEntities()) {
			T t = entityTypeTest.tryCast(p);
			if (t != null && t.getBoundingBox().intersects(bounds) && predicate.test(t)) {
				output.add(t);
				if (output.size() >= maxResults)
					break;
			}
		}
	}
}
