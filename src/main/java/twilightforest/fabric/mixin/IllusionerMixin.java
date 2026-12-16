package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.monster.illager.Illusioner;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Illusioner.class)
abstract class IllusionerMixin {

	@ModifyExpressionValue(
		method = "performRangedAttack(Lnet/minecraft/world/entity/LivingEntity;F)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/projectile/ProjectileUtil;getMobArrow(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;FLnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/entity/projectile/arrow/AbstractArrow;"
		),
		allow = 1
	)
	private AbstractArrow tf$performRangedAttack(
		AbstractArrow original,
		@Local(name = "bowItem") ItemStack bowItem,
		@Local(name = "projectile") ItemStack projectile
	) {
		return bowItem.getItem() instanceof ProjectileWeaponItem projectileWeaponItem
			? projectileWeaponItem.twilightforest$customArrow(original, projectile, bowItem)
			: original;
	}
}
