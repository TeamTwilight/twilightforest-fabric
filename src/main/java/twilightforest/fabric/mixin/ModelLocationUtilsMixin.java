package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ModelLocationUtils.class)
abstract class ModelLocationUtilsMixin {

	@WrapOperation(
		method = "decorateBlockModelLocation(Ljava/lang/String;)Lnet/minecraft/resources/Identifier;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/resources/Identifier;withDefaultNamespace(Ljava/lang/String;)Lnet/minecraft/resources/Identifier;"
		),
		allow = 1
	)
	private static Identifier tf$decorateBlockModelLocation(
		String path,
		Operation<Identifier> original,
		@Local(argsOnly = true, name = "id") String id
	) {
		return Identifier.parse(id).withPrefix("block/");
	}

	@WrapOperation(
		method = "decorateItemModelLocation(Ljava/lang/String;)Lnet/minecraft/resources/Identifier;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/resources/Identifier;withDefaultNamespace(Ljava/lang/String;)Lnet/minecraft/resources/Identifier;"
		),
		allow = 1
	)
	private static Identifier tf$decorateItemModelLocation(
		String path,
		Operation<Identifier> original,
		@Local(argsOnly = true, name = "id") String id
	) {
		return Identifier.parse(id).withPrefix("item/");
	}
}
