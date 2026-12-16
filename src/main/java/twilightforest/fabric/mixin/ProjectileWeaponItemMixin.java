package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ProjectileWeaponItem.class)
abstract class ProjectileWeaponItemMixin {

	@ModifyReturnValue(
		method = "createProjectile(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;Z)Lnet/minecraft/world/entity/projectile/Projectile;",
		at = @At("RETURN"),
		allow = 1
	)
	private Projectile tf$createProjectile(
		Projectile original,
		@Local(argsOnly = true, name = "weapon") ItemStack weapon,
		@Local(argsOnly = true, name = "projectile") ItemStack projectile,
		@Local(name = "arrow") AbstractArrow arrow
	) {
		ProjectileWeaponItem self = (ProjectileWeaponItem) (Object) this;
		return self.twilightforest$customArrow(
			arrow,
			projectile,
			weapon
		);
	}
}
