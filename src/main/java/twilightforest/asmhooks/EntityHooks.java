package twilightforest.asmhooks;

import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.ServerExplosion;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import twilightforest.entity.IHostileMount;
import twilightforest.entity.projectile.LichBomb;
import twilightforest.events.HostileMountEvents;
import twilightforest.fabric.mixin.EntityAccessor;
import twilightforest.init.TFDataAttachments;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.item.travellers_gear.TravellersGearLogic;

import java.util.List;

public final class EntityHooks {

	public static boolean processWaterWalking(boolean o, LivingEntity livingEntity, FluidState fluidState) {
		if (!fluidState.is(FluidTags.WATER))
			return o;

		if (!TravellersModifiersManager.isModifierActive(livingEntity, TravellersModifiersManager.WATER_WALK_MODIFIER))
			return o;

		boolean isWaterWalking = TravellersGearLogic.isWaterWalking(livingEntity);
		if (livingEntity.getFluidHeight(FluidTags.WATER) > 0 && isWaterWalking && livingEntity.level().getGameTime() % 3 == 1)
			TravellersGearLogic.waterWalkingSplashEffect(livingEntity);
		return isWaterWalking;
	}

	public static VoxelShape processLiquidCollisionShape(VoxelShape o, LivingEntity livingEntity) {
		if (!TravellersModifiersManager.isModifierActive(livingEntity, TravellersModifiersManager.WATER_WALK_MODIFIER))
			return o;

		return TravellersGearLogic.isWaterWalking(livingEntity) ? TravellersGearLogic.WATER_WALKING_COLLISION_SHAPE : o;
	}

	public static boolean unrestrainedSprintingInWater(boolean isInWater, LivingEntity livingEntity) {
		if (!TravellersModifiersManager.isModifierActive(livingEntity, TravellersModifiersManager.UNRESTRAINED_MODIFIER))
			return isInWater;
		return !livingEntity.canStandOnFluid(livingEntity.level().getFluidState(livingEntity.blockPosition())) && isInWater;
	}

	public static boolean overrideStayCloseToHolder(boolean prior, PathfinderMob mob) {
		return prior && !mob.hasAttached(TFDataAttachments.LEASH_PATHFINDER_OVERRIDE);
	}

	public static float resetFactorWithUnrestrained(float o, Entity entity) {
		return TravellersModifiersManager.isModifierActive(entity, TravellersModifiersManager.UNRESTRAINED_MODIFIER) ? 1.0F : o;
	}

	public static Entity resetStuckUnrestrained(Entity entity) {
		if (!(entity instanceof LivingEntity living) || ((EntityAccessor) living).tf$getStuckSpeedMultiplier().lengthSqr() <= 1.0E-7 || !TravellersModifiersManager.isModifierActive(entity, TravellersModifiersManager.UNRESTRAINED_MODIFIER))
			return entity;
		((EntityAccessor) living).tf$setStuckSpeedMultiplier(Vec3.ZERO);

		return entity;
	}

	public static List<Entity> handleLichBombAffectedEntities(List<Entity> o, ServerExplosion explosion) {
		if (explosion.getDirectSourceEntity() instanceof LichBomb)
			o.removeIf(affected -> affected instanceof ItemEntity || affected instanceof LichBomb);
		return o;
	}

	public static boolean preventTeleportingOffHostileMounts(Entity entity) {
		return !(entity instanceof LivingEntity living) || !HostileMountEvents.isRidingUnfriendly(living);
	}

	public static void preventHostileMountCrouching(Entity entity) {
		if (entity instanceof IHostileMount)
			entity.getPassengers().forEach(e -> e.setShiftKeyDown(false));
	}
}
