package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.resources.model.ResolvedModel;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ResolvedModel.class)
interface ResolvedModelMixin {

	@ModifyReturnValue(
		method = "findTopTransforms(Lnet/minecraft/client/resources/model/ResolvedModel;)Lnet/minecraft/client/resources/model/cuboid/ItemTransforms;",
		at = @At("RETURN"),
		allow = 1
	)
	private static ItemTransforms tf$findTopTransforms(
		ItemTransforms original,
		@Local(argsOnly = true, name = "top") ResolvedModel top,
		@Local(name = "fixed") ItemTransform fixed
	) {
		ItemTransform jarred = ResolvedModel.findTopTransform(top, ItemDisplayContext.TWILIGHTFOREST_JARRED);
		if (jarred == ItemTransform.NO_TRANSFORM)
			jarred = fixed;
		original.twilightforest$setJarredTransform(jarred);
		return original;
	}
}
