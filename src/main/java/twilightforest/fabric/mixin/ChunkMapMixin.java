package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragonPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.util.PartEntity;

@Mixin(ChunkMap.class)
abstract class ChunkMapMixin {

	@Definition(id = "EnderDragonPart", type = EnderDragonPart.class)
	@Expression("? instanceof EnderDragonPart")
	@ModifyExpressionValue(
		method = "addEntity(Lnet/minecraft/world/entity/Entity;)V",
		at = @At("MIXINEXTRAS:EXPRESSION")
	)
	private boolean tf$addEntity(
		boolean original,
		@Local(argsOnly = true, name = "entity") Entity entity
	) {
		return original || entity instanceof PartEntity<?>;
	}
}
