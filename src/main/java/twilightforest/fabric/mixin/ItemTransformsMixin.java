package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.interfaces.extensions.TwilightForestItemTransformsExtension;

@Mixin(ItemTransforms.class)
abstract class ItemTransformsMixin implements TwilightForestItemTransformsExtension {

	@Shadow
	public abstract ItemTransform fixed();

	@Unique
	private ItemTransform tf$jarredTransform = ItemTransform.NO_TRANSFORM;

	@Override
	public void twilightforest$setJarredTransform(ItemTransform transform) {
		this.tf$jarredTransform = transform;
	}

	@ModifyReturnValue(
		method = "getTransform(Lnet/minecraft/world/item/ItemDisplayContext;)Lnet/minecraft/client/resources/model/cuboid/ItemTransform;",
		at = @At("RETURN"),
		allow = 1
	)
	private ItemTransform tf$getTransform(
		ItemTransform original,
		@Local(argsOnly = true, name = "type") ItemDisplayContext type
	) {
		if (type == ItemDisplayContext.TWILIGHTFOREST_JARRED)
			return this.tf$jarredTransform != ItemTransform.NO_TRANSFORM
				? this.tf$jarredTransform
				: this.fixed();

		return original;
	}
}
