package twilightforest.fabric.mixin;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.lang.reflect.Type;

@Mixin(targets = "net/minecraft/client/resources/model/cuboid/ItemTransforms$Deserializer")
abstract class ItemTransforms$DeserializerMixin {

	@Inject(
		method = "deserialize(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lnet/minecraft/client/resources/model/cuboid/ItemTransforms;",
		at = @At("TAIL"),
		allow = 1
	)
	private void tf$deserialize(
		JsonElement json,
		Type typeOfT,
		JsonDeserializationContext context,
		CallbackInfoReturnable<ItemTransforms> cir,
		@Local(name = "object") JsonObject object
	) {
		if (object.has(ItemDisplayContext.TWILIGHTFOREST_JARRED.getSerializedName()))
			cir.getReturnValue().twilightforest$setJarredTransform(context.deserialize(object.get(ItemDisplayContext.TWILIGHTFOREST_JARRED.getSerializedName()), ItemTransform.class));
	}
}
