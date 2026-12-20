package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import twilightforest.fabric.TFCommonHooks;
import twilightforest.fabric.util.PartEntity;

@Mixin(Player.class)
abstract class PlayerMixin {

	@ModifyVariable(
		method = "itemAttackInteraction(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/damagesource/DamageSource;Z)V",
		at = @At(
			value = "STORE",
			ordinal = 0
		),
		name = "hurtTarget"
	)
	private Entity tf$itemAttackInteraction(
		Entity hurtTarget,
		@Local(argsOnly = true, name = "entity") Entity entity
	) {
		return entity instanceof PartEntity<?> partEntity
			? partEntity.getParent()
			: hurtTarget;
	}

	@WrapMethod(method = "tick()V")
	private void tf$tick(Operation<Void> original) {
		Player self = (Player) (Object) this;
		TFCommonHooks.tickMovementModifiers(self);
		TFCommonHooks.disableHighStepWhileSneaking(self);
		original.call();
		TFCommonHooks.updatePlayerCaps(self);
		TFCommonHooks.performProtectionAndPortalChecks(self);
		TFCommonHooks.performStealth(self);
	}
}
