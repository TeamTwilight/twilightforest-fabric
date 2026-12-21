package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStack.class)
abstract class ItemStackMixin implements ItemInstance {

	@Shadow
	public abstract Item getItem();

	@Override
	public int getMaxStackSize() {
		return this.getItem().twilightforest$getMaxStackSize((ItemStack) (Object) this);
	}

	@WrapOperation(
		method = "forEachModifier*",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/ItemStack;getOrDefault(Lnet/minecraft/core/component/DataComponentType;Ljava/lang/Object;)Ljava/lang/Object;"
		),
		expect = 2
	)
	private Object tf$forEachModifier$tri(
		ItemStack instance,
		DataComponentType<ItemAttributeModifiers> dataComponentType,
		Object o,
		Operation<Object> original
	) {
		return instance.twilightforest$getAttributeModifiers();
	}
}
