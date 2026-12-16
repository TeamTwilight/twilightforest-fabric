package twilightforest.fabric.mixin.events;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.ServerExplosion;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.entity.projectile.LichBomb;

import java.util.List;

@Mixin(ServerExplosion.class)
abstract class ServerExplosionMixin {

	@WrapOperation(
		method = "hurtEntities()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;)Ljava/util/List;"
		),
		allow = 1
	)
	private List<Entity> tf$hurtEntities(
		ServerLevel instance,
		Entity entity,
		AABB aabb,
		Operation<List<Entity>> original
	) {
		List<Entity> affectedEntities = original.call(instance, entity, aabb);
		if (((ServerExplosion)(Object)this).getDirectSourceEntity() instanceof LichBomb) {
			affectedEntities.removeIf(affected -> affected instanceof ItemEntity || affected instanceof LichBomb);
		}
		return affectedEntities;
	}
}
