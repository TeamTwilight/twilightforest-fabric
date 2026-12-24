package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twilightforest.asmhooks.BlockHooks;
import twilightforest.asmhooks.EntityHooks;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockExtension;
import twilightforest.fabric.util.ExtensionUtil;
import twilightforest.init.*;

@Mixin(LivingEntity.class)
abstract class LivingEntityMixin extends Entity {

	@Shadow
	public abstract ItemStack getItemInHand(InteractionHand hand);

	@Shadow
	public abstract InteractionHand getUsedItemHand();

	@Shadow
	protected ItemStack useItem;

	public LivingEntityMixin(EntityType<?> type, Level level) {
		super(type, level);
	}

	@ModifyExpressionValue(
		method = "handleOnClimbable(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;is(Ljava/lang/Object;)Z"
		)
	)
	private boolean tf$handleOnClimbable(boolean original) {
		return this.getInBlockState().is(TFBlocks.ROPE) || original;
	}

	@Inject(
		method = "checkFallDamage(DZLnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I"
		),
		cancellable = true
	)
	private void tf$checkFallDamage(
		double ya,
		boolean onGround,
		BlockState onState,
		BlockPos pos,
		CallbackInfo ci,
		@Local(name = "level") ServerLevel level,
		@Local(name = "particles") int particles
	) {
		if (ExtensionUtil.overridesMethod(onState.getBlock(), TwilightForestBlockExtension.class, "twilightforest$addLandingEffects", BlockState.class, ServerLevel.class, BlockPos.class, BlockState.class, LivingEntity.class, int.class)) {
			if (onState.twilightforest$addLandingEffects(level, pos, onState, (LivingEntity) (Object) this, particles))
				ci.cancel();
		}
	}

	@ModifyExpressionValue(
		method = "updatingUsingItem()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/ItemStack;isSameItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z"
		)
	)
	private boolean tf$updatingUsingItem(boolean original) {
		ItemStack itemStack = this.getItemInHand(this.getUsedItemHand());
		if (!this.useItem.isEmpty() && !itemStack.isEmpty() && this.useItem.getItem().twilightforest$canContinueUsing(this.useItem, itemStack))
			return true;
		return original;
	}

	@WrapWithCondition(
		method = "updatingUsingItem()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/LivingEntity;updateUsingItem(Lnet/minecraft/world/item/ItemStack;)V"
		)
	)
	private boolean tf$updatingUsingItem$updateUsingItem(
		LivingEntity instance,
		ItemStack useItem
	) {
		return this.getItemInHand(this.getUsedItemHand()) == this.useItem;
	}

	@Inject(
		method = "causeFallDamage(DFLnet/minecraft/world/damagesource/DamageSource;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;causeFallDamage(DFLnet/minecraft/world/damagesource/DamageSource;)Z"
		),
		cancellable = true
	)
	private void tf$causeFallDamage(
		double fallDistance,
		float damageModifier,
		DamageSource damageSource,
		CallbackInfoReturnable<Boolean> cir,
		@Local(name = "effectiveFallDistance") double effectiveFallDistance
	) {
		if (!EntityHooks.reduceSlimySolesFallDamage((LivingEntity) (Object) this, effectiveFallDistance, damageModifier))
			cir.setReturnValue(false);
	}

	@Inject(
		method = "jumpFromGround()V",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/world/entity/LivingEntity;needsSync:Z",
			opcode = Opcodes.PUTFIELD,
			shift = At.Shift.AFTER
		)
	)
	private void tf$jumpFromGround(CallbackInfo ci) {
		LivingEntity self = (LivingEntity) (Object) this;
		EntityHooks.addCloudJumpParticles(self);
		EntityHooks.cancelSlimySolesJump(self);
	}

	@ModifyArg(
		method = "getVisibilityPercent(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;)D",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/util/Mth;clamp(DDD)D"
		),
		index = 0
	)
	private double tf$getVisibilityPercent(double visibilityPercent) {
		return EntityHooks.modifyArmorVisibility(visibilityPercent, (LivingEntity) (Object) this);
	}

	@ModifyExpressionValue(
		method = "checkPositionAndTeleport(DDDZLjava/util/function/Predicate;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/LivingEntity;canRandomlyTeleportTo(DDD)Z"
		)
	)
	private boolean tf$checkPositionAndTeleport(boolean original) {
		return EntityHooks.preventTeleportingOffHostileMounts((LivingEntity) (Object) this) && original;
	}

	@ModifyArg(
		method = "doHurtEquipment(Lnet/minecraft/world/damagesource/DamageSource;F[Lnet/minecraft/world/entity/EquipmentSlot;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/ItemStack;hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V"
		),
		index = 0
	)
	private int tf$doHurtEquipment(
		int amount,
		@Local(name = "itemStack") ItemStack itemStack
	) {
		LivingEntity self = (LivingEntity) (Object) this;
		int newDamage = EntityHooks.modifyEquipmentDamage(amount, itemStack, self);
		EntityHooks.trackLastArmorDamageTime(newDamage, self);
		return newDamage;
	}

	@ModifyExpressionValue(
		method = "travelInAir(Lnet/minecraft/world/phys/Vec3;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/Block;getFriction()F"
		)
	)
	private float tf$travelInAir(float original) {
		return BlockHooks.resetBlockFrictionWithUnrestrained(original, (LivingEntity) (Object) this);
	}

	@ModifyReturnValue(
		method = "canStandOnFluid(Lnet/minecraft/world/level/material/FluidState;)Z",
		at = @At("RETURN")
	)
	private boolean tf$canStandOnFluid(
		boolean original,
		@Local(argsOnly = true, name = "fluid") FluidState fluid
	) {
		return EntityHooks.processWaterWalking(original, (LivingEntity) (Object) this, fluid);
	}

	@ModifyReturnValue(
		method = "getLiquidCollisionShape()Lnet/minecraft/world/phys/shapes/VoxelShape;",
		at = @At("RETURN")
	)
	private VoxelShape tf$getLiquidCollisionShape(VoxelShape original) {
		return EntityHooks.processLiquidCollisionShape(original, (LivingEntity) (Object) this);
	}

	@WrapMethod(method = "actuallyHurt(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)V")
	private void tf$actuallyHurt(
		ServerLevel level,
		DamageSource source,
		float dmg,
		Operation<Void> original
	) {
		original.call(level, source, EntityHooks.modifyIncomingDamage(dmg, (LivingEntity) (Object) this, source));
	}
}
