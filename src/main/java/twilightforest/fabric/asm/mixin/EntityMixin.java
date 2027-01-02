package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.data.tags.BlockTagGenerator;
import twilightforest.events.CapabilityEvents;
import twilightforest.events.HostileMountEvents;
import twilightforest.fabric.asm.hooks.CloudBlockHooks;

@Mixin(Entity.class)
abstract class EntityMixin {

	@Shadow
	private Level level;

	@WrapOperation(
		method = "rideTick()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;tick()V"
		)
	)
	private void tf$rideTick(
		Entity instance,
		Operation<Void> original
	) {
		original.call(instance);
		CapabilityEvents.updateShields(instance);
		HostileMountEvents.livingUpdate(instance);
	}

	@Definition(id = "getRenderShape", method = "Lnet/minecraft/world/level/block/state/BlockState;getRenderShape()Lnet/minecraft/world/level/block/RenderShape;")
	@Definition(id = "INVISIBLE", field = "Lnet/minecraft/world/level/block/RenderShape;INVISIBLE:Lnet/minecraft/world/level/block/RenderShape;")
	@Expression("?.getRenderShape() != INVISIBLE")
	@ModifyExpressionValue(
		method = "spawnSprintParticle()V",
		at = @At("MIXINEXTRAS:EXPRESSION")
	)
	private boolean tf$spawnSprintParticle(
		boolean original,
		@Local(name = "blockPos") BlockPos blockPos,
		@Local(name = "blockState") BlockState blockState
	) {
		if (blockState.is(BlockTagGenerator.CLOUDS)) {
			CloudBlockHooks.addRunningEffects(blockState, this.level, blockPos, (Entity) (Object) this);
			return false;
		}
		return original;
	}
}
