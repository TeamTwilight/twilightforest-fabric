package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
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
import twilightforest.components.entity.SlimySolesAttachment;
import twilightforest.events.HostileMountEvents;
import twilightforest.events.ToolEvents;
import twilightforest.events.TravellersGearEvents;
import twilightforest.fabric.TFCommonHooks;
import twilightforest.fabric.interfaces.extensions.TwilightForestBlockExtension;
import twilightforest.fabric.util.BeanAccess;
import twilightforest.fabric.util.ExtensionUtil;
import twilightforest.init.*;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.item.MinotaurAxeItem;
import twilightforest.item.travellers_gear.TravellersGearLogic;

@Mixin(LivingEntity.class)
abstract class LivingEntityMixin extends Entity {

	@Shadow
	public abstract ItemStack getItemInHand(InteractionHand hand);

	@Shadow
	public abstract InteractionHand getUsedItemHand();

	@Shadow
	protected ItemStack useItem;

	@Shadow
	public abstract boolean isUsingItem();

	@Shadow
	protected abstract void updateUsingItem(ItemStack useItem);

	@Shadow
	public abstract void stopUsingItem();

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
		LivingEntity self = (LivingEntity) (Object) this;
		ItemStack boots = self.getItemBySlot(EquipmentSlot.FEET);
		Float coefficient = boots.get(TFDataComponents.SLIMY_SOLES_COEFFICIENT.value());
		SlimySolesAttachment slimySolesAttachment = self.getAttachedOrCreate(TFDataAttachments.SLIMY_SOLES_BOUNCE_INFO);
		if (!self.isShiftKeyDown() && TravellersModifiersManager.isModifierActive(self, boots, TravellersModifiersManager.SLIMY_SOLES_MODIFIER) && coefficient != null && (TravellersGearEvents.calculateFallDamage(self, effectiveFallDistance, damageModifier) > 0 || slimySolesAttachment.forceBounce)) {
			slimySolesAttachment.bounceVelocity = -self.getDeltaMovement().y() * Math.sqrt(coefficient);
			slimySolesAttachment.doubleJumpBoostVelocity = slimySolesAttachment.bounceVelocity;
			slimySolesAttachment.hasBounced = false;
			self.setAttached(TFDataAttachments.SLIMY_SOLES_BOUNCE_INFO, slimySolesAttachment);
			cir.setReturnValue(false);
		}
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
		TFCommonHooks.addCloudJumpParticles(self);
		TFCommonHooks.cancelSlimySolesJump(self);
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
		LivingEntity self = (LivingEntity) (Object) this;
		if (!self.isInvisible())
			return visibilityPercent;
		float cover = self.getArmorCoverPercentage();
		return Math.max(0, visibilityPercent * Math.max(cover - BeanAccess.armorUtil.getShroudedArmorPercentage(self), 0.1F) / Math.max(cover, 0.1F));
	}

	@ModifyExpressionValue(
		method = "checkPositionAndTeleport(DDDZLjava/util/function/Predicate;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/LivingEntity;canRandomlyTeleportTo(DDD)Z"
		)
	)
	private boolean tf$checkPositionAndTeleport(boolean original) {
		return HostileMountEvents.preventTeleportingOffHostileMounts((LivingEntity) (Object) this) && original;
	}

	@WrapOperation(
		method = "doHurtEquipment(Lnet/minecraft/world/damagesource/DamageSource;F[Lnet/minecraft/world/entity/EquipmentSlot;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/ItemStack;hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V"
		)
	)
	private void tf$doHurtEquipment(
		ItemStack instance,
		int amount,
		LivingEntity owner,
		EquipmentSlot slot,
		Operation<Void> original
	) {
		if (instance.has(TFDataComponents.IS_TRAVELLERS_GEAR.value())) {
			int currentDamage = instance.getDamageValue();
			float incomingDamage = amount;
			int maxDamage = instance.getMaxDamage();
			if (currentDamage < maxDamage - 1 && currentDamage + incomingDamage >= maxDamage - 1 && owner instanceof ServerPlayer player)
				player.connection.send(new ClientboundSoundPacket(SoundEvents.ITEM_BREAK, SoundSource.PLAYERS, player.getX(), player.getY(), player.getZ(), 1.0F, player.getVoicePitch(), player.getRandom().nextLong()));
			if (currentDamage + incomingDamage >= maxDamage)
				amount = maxDamage - currentDamage - 1;
		}
		if (amount > 0)
			owner.setAttached(TFDataAttachments.LAST_DAMAGE_ARMOR_TIME, owner.level().getGameTime());
		original.call(instance, amount, owner, slot);
	}

	@ModifyExpressionValue(
		method = "travelInAir(Lnet/minecraft/world/phys/Vec3;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/Block;getFriction()F"
		)
	)
	private float tf$travelInAir(float original) {
		return TravellersModifiersManager.isModifierActive((LivingEntity) (Object) this, TravellersModifiersManager.UNRESTRAINED_MODIFIER) ? 0.6F : original;
	}

	@ModifyReturnValue(
		method = "canStandOnFluid(Lnet/minecraft/world/level/material/FluidState;)Z",
		at = @At("RETURN")
	)
	private boolean tf$canStandOnFluid(
		boolean original,
		@Local(argsOnly = true, name = "fluid") FluidState fluid
	) {
		if (!fluid.is(FluidTags.WATER))
			return original;
		LivingEntity self = (LivingEntity) (Object) this;
		if (!TravellersModifiersManager.isModifierActive(self, TravellersModifiersManager.WATER_WALK_MODIFIER))
			return original;
		boolean isWaterWalking = TravellersGearLogic.isWaterWalking(self);
		if (self.getFluidHeight(FluidTags.WATER) > 0 && isWaterWalking && self.level().getGameTime() % 3 == 1)
			TravellersGearLogic.waterWalkingSplashEffect(self);
		return isWaterWalking;
	}

	@ModifyReturnValue(
		method = "getLiquidCollisionShape()Lnet/minecraft/world/phys/shapes/VoxelShape;",
		at = @At("RETURN")
	)
	private VoxelShape tf$getLiquidCollisionShape(VoxelShape original) {
		LivingEntity self = (LivingEntity) (Object) this;
		if (!TravellersModifiersManager.isModifierActive(self, TravellersModifiersManager.WATER_WALK_MODIFIER))
			return original;
		return TravellersGearLogic.isWaterWalking(self) ? TravellersGearLogic.WATER_WALKING_COLLISION_SHAPE : original;
	}

	@WrapMethod(method = "actuallyHurt(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)V")
	private void tf$actuallyHurt(
		ServerLevel level,
		DamageSource source,
		float dmg,
		Operation<Void> original
	) {
		LivingEntity self = (LivingEntity) (Object) this;
		float newDamage = dmg;

		MobEffectInstance mobEffectInstance = self.getEffect(TFMobEffects.FROSTY);
		if (mobEffectInstance != null) {
			if (source.typeHolder().is(DamageTypes.FREEZE)) {
				newDamage = dmg + (float) (mobEffectInstance.getAmplifier() / 2);
			} else if (source.typeHolder().is(DamageTypeTags.IS_FIRE)) {
				self.removeEffect(TFMobEffects.FROSTY);
				mobEffectInstance.amplifier -= 1;
				if (mobEffectInstance.amplifier >= 0)
					self.addEffect(mobEffectInstance);
			}
		}

		if (!self.level().isClientSide() && source.getDirectEntity() instanceof LivingEntity living && living.isSprinting()) {
			ItemStack weapon = living.getMainHandItem();
			if (!weapon.isEmpty() && weapon.getItem() instanceof MinotaurAxeItem) {
				newDamage += ToolEvents.MINOTAUR_AXE_BONUS_DAMAGE;
				((ServerLevel) self.level()).getChunkSource().sendToTrackingPlayersAndSelf(self, new ClientboundAnimatePacket(self, ClientboundAnimatePacket.MAGIC_CRITICAL_HIT));
			}
		}

		if (!self.level().isClientSide() && source.getDirectEntity() instanceof LivingEntity living) {
			ItemStack weapon = living.getMainHandItem();
			if (!weapon.isEmpty()) {
				if (self.getArmorValue() > 0 && (weapon.is(TFItems.KNIGHTMETAL_PICKAXE.value()) || weapon.is(TFItems.KNIGHTMETAL_SWORD.value()))) {
					if (self.getArmorCoverPercentage() > 0) {
						int moreBonus = (int) (ToolEvents.KNIGHTMETAL_BONUS_DAMAGE * self.getArmorCoverPercentage());
						newDamage = newDamage + moreBonus;
					} else {
						newDamage = newDamage + ToolEvents.KNIGHTMETAL_BONUS_DAMAGE;
					}
					((ServerLevel) self.level()).getChunkSource().sendToTrackingPlayersAndSelf(self, new ClientboundAnimatePacket(self, ClientboundAnimatePacket.MAGIC_CRITICAL_HIT));
				} else if (self.getArmorValue() == 0 && weapon.is(TFItems.KNIGHTMETAL_AXE.value())) {
					newDamage = dmg + ToolEvents.KNIGHTMETAL_BONUS_DAMAGE;
					((ServerLevel) self.level()).getChunkSource().sendToTrackingPlayersAndSelf(self, new ClientboundAnimatePacket(self, ClientboundAnimatePacket.MAGIC_CRITICAL_HIT));
				}
			}
		}

		original.call(level, source, newDamage);
	}
}
