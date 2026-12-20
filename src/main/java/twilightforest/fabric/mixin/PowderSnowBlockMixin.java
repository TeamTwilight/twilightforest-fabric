package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.PowderSnowBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.init.TFItems;

@Mixin(PowderSnowBlock.class)
abstract class PowderSnowBlockMixin {

	@ModifyExpressionValue(
		method = "canEntityWalkOnPowderSnow(Lnet/minecraft/world/entity/Entity;)Z",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/ItemStack;is(Ljava/lang/Object;)Z"
		)
	)
	private static boolean tf$canEntityWalkOnPowderSnow(
		boolean original,
		@Local(name = "livingEntity") LivingEntity livingEntity
	) {
		ItemStack wearing = livingEntity.getItemBySlot(EquipmentSlot.FEET);
		return wearing.is(TFItems.YETI_BOOTS) || wearing.is(TFItems.ARCTIC_BOOTS) || wearing.is(TFItems.TRAVELLERS_BOOTS) || original;
	}
}
