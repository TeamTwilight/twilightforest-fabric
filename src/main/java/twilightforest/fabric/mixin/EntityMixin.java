package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReceiver;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.block.CloudBlock;
import twilightforest.events.HostileMountEvents;
import twilightforest.fabric.TFCommonHooks;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.tags.TFBlockTags;

@Mixin(Entity.class)
abstract class EntityMixin {

	@Shadow
	private Level level;

	@Definition(id = "getRenderShape", method = "Lnet/minecraft/world/level/block/state/BlockState;getRenderShape()Lnet/minecraft/world/level/block/RenderShape;")
	@Definition(id = "INVISIBLE", field = "Lnet/minecraft/world/level/block/RenderShape;INVISIBLE:Lnet/minecraft/world/level/block/RenderShape;")
	@Expression("?.getRenderShape() != INVISIBLE")
	@ModifyExpressionValue(
		method = "spawnSprintParticle()V",
		at = @At("MIXINEXTRAS:EXPRESSION")
	)
	private boolean tf$spawnSprintParticle(
		boolean original,
		@Local(name = "pos") BlockPos pos,
		@Local(name = "blockState") BlockState blockState
	) {
		if (blockState.is(TFBlockTags.CLOUDS) && level.isClientSide() && original) {
			CloudBlock.addEntityMovementParticles(this.level, pos, (Entity) (Object) this, false);
			return false;
		}
		return original;
	}

	@WrapOperation(
		method = "rideTick()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;tick()V"
		),
		allow = 1
	)
	private void tf$rideTick(
		Entity instance,
		Operation<Void> original
	) {
		original.call(instance);
		TFCommonHooks.updateShields(instance);
		TFCommonHooks.preventHostileMountCrouching(instance);
		TFCommonHooks.updateOtherModifiers(instance);
	}

	@Inject(
		method = "removeVehicle()V",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/world/entity/Entity;vehicle:Lnet/minecraft/world/entity/Entity;",
			opcode = Opcodes.PUTFIELD
		),
		cancellable = true,
		allow = 1
	)
	private void tf$startRiding(
		CallbackInfo ci,
		@Local(name = "oldVehicle") Entity oldVehicle
	) {
		Entity self = (Entity) (Object) this;
		if (!self.level().isClientSide() && oldVehicle.isAlive() && self instanceof Player player && player.isAlive() && HostileMountEvents.isRidingUnfriendly(player) && !HostileMountEvents.allowDismount && !player.getAbilities().invulnerable) {
			self.absSnapTo(self.getX(), self.getY(), self.getZ(), self.yRotO, self.xRotO);
			ci.cancel();
		}
	}

	@ModifyReturnValue(
		method = {
			"getBlockJumpFactor()F",
			"getBlockSpeedFactor()F"
		},
		at = @At("RETURN"),
		allow = 3
	)
	private float tf$getBlockJumpFactor$getBlockSpeedFactor(float original) {
		return TravellersModifiersManager.isModifierActive((Entity) (Object) this, TravellersModifiersManager.UNRESTRAINED_MODIFIER) ? 1.0F : original;
	}

	@ModifyReceiver(
		method = "move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/world/entity/Entity;stuckSpeedMultiplier:Lnet/minecraft/world/phys/Vec3;",
			opcode = Opcodes.GETFIELD
		),
		allow = 2
	)
	private Entity tf$move(Entity instance) {
		if (!(instance instanceof LivingEntity living) || ((EntityAccessor) living).tf$getStuckSpeedMultiplier().lengthSqr() <= 1.0E-7 || !TravellersModifiersManager.isModifierActive(instance, TravellersModifiersManager.UNRESTRAINED_MODIFIER))
			return instance;
		((EntityAccessor) living).tf$setStuckSpeedMultiplier(Vec3.ZERO);
		return instance;
	}
}
