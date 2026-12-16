package twilightforest.fabric.mixin;

import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.util.ServerAccess;
import twilightforest.init.TFDataComponents;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.item.travellers_gear.modifiers.InsertableTravellersModifier;
import twilightforest.item.travellers_gear.modifiers.TravellersModifier;

import java.util.List;
import java.util.stream.Stream;

@Mixin(GrindstoneMenu.class)
abstract class GrindstoneMenuMixin {

	@Shadow
	@Final
	public Container repairSlots;

	@Shadow
	@Final
	private Container resultSlots;

	@Inject(
		method = "createResult()V",
		at = @At("HEAD"),
		cancellable = true,
		allow = 1
	)
	private void tf$createResult(CallbackInfo ci) {
		if (ServerAccess.get() == null)
			return;
		RegistryAccess access = ServerAccess.get().registryAccess();
		ItemStack topItem = this.repairSlots.getItem(0);
		ItemStack bottomItem = this.repairSlots.getItem( 1);
		List<ItemStack> travellersItemStacks = Stream.of(topItem, bottomItem)
			.filter(stack -> stack.has(TFDataComponents.IS_TRAVELLERS_GEAR.value()))
			.toList();
		if (travellersItemStacks.isEmpty())
			return;
		if (travellersItemStacks.size() > 1) {
			ci.cancel();
		}
		ItemStack inputStack = travellersItemStacks.getFirst();
		List<Holder.Reference<TravellersModifier>> modifiers = TravellersModifiersManager.findAllInsertableModifiers(access, inputStack);
		if (modifiers.isEmpty()) {
			ci.cancel();
		}
		ItemStack unmodifiedStack = inputStack.copy();
		modifiers.forEach(modifier -> ((InsertableTravellersModifier) modifier.value()).removeModifier(unmodifiedStack));
		this.resultSlots.setItem(0, unmodifiedStack.copy());
	}
}
