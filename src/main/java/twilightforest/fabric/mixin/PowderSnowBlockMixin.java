package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.PowderSnowBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(PowderSnowBlock.class)
abstract class PowderSnowBlockMixin {

	@Redirect(
		method = "canEntityWalkOnPowderSnow(Lnet/minecraft/world/entity/Entity;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/ItemStack;is(Ljava/lang/Object;)Z"
		),
		allow = 1
	)
	private static boolean tf$canEntityWalkOnPowderSnow(
		ItemStack instance,
		Object o,
		@Local(name = "livingEntity") LivingEntity livingEntity
	) {
		return instance.twilightforest$canWalkOnPowderedSnow(livingEntity);
	}
}
