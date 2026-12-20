package twilightforest.fabric.mixin;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import twilightforest.fabric.TFCommonHooks;

@Mixin(FireworkRocketEntity.class)
abstract class FireworkRocketEntityMixin extends Projectile {
	public FireworkRocketEntityMixin(EntityType<? extends Projectile> type, Level level) {
		super(type, level);
	}

	@Override
	protected void onHit(HitResult hitResult) {
		if (hitResult.getType() == HitResult.Type.MISS || TFCommonHooks.onProjectileImpact(this, hitResult))
			super.onHit(hitResult);
	}
}
