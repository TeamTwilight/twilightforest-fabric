package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.events.HostileMountEvents;
import twilightforest.fabric.TFCommonEvents;

@Mixin(Entity.class)
abstract class EntityMixin {

	@Shadow
	private Level level;

	@Definition(id = "blockState", local =  @Local(name = "blockState"))
	@Definition(id = "getRenderShape", method = "Lnet/minecraft/world/level/block/state/BlockState;getRenderShape()Lnet/minecraft/world/level/block/RenderShape;")
	@Definition(id = "INVISIBLE", field = "Lnet/minecraft/world/level/block/RenderShape;INVISIBLE:Lnet/minecraft/world/level/block/RenderShape;")
	@Expression("blockState.getRenderShape() != INVISIBLE")
	@ModifyExpressionValue(
		method = "spawnSprintParticle()V",
		at = @At("MIXINEXTRAS:EXPRESSION"),
		allow = 1
	)
	private boolean tf$spawnSprintParticle(
		boolean original,
		@Local(name = "pos") BlockPos pos,
		@Local(name = "blockState") BlockState blockState
	) {
		return !blockState.twilightforest$addRunningEffects(this.level, pos, (Entity) (Object) this) && original;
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
		TFCommonEvents.ENTITY_TICK_POST.invoker().entityTickPost(instance);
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
}
