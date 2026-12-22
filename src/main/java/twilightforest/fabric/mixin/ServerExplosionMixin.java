package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ServerExplosion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.EntityHooks;

import java.util.List;

@Mixin(ServerExplosion.class)
abstract class ServerExplosionMixin {

	@ModifyExpressionValue(
		method = "hurtEntities()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;)Ljava/util/List;"
		)
	)
	private List<Entity> tf$hurtEntities(List<Entity> original) {
		return EntityHooks.handleLichBombAffectedEntities(original, (ServerExplosion) (Object)this);
	}
}
