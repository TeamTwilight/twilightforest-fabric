package twilightforest.fabric.mixin;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ItemStack.class)
abstract class ItemStackMixin implements ItemInstance {

	@Shadow
	public abstract Item getItem();

	@Override
	public int getMaxStackSize() {
		return this.getItem().twilightforest$getMaxStackSize((ItemStack) (Object) this);
	}
}
