package twilightforest.fabric.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import twilightforest.client.event.TravellersClientEvents;
import twilightforest.init.TFDataComponents;

@Mixin(MouseHandler.class)
abstract class MouseHandlerMixin {

	@Shadow
	@Final
	private Minecraft minecraft;

	@ModifyVariable(
		method = "turnPlayer(D)V",
		at = @At(
			value = "STORE",
			ordinal = 1
		),
		name = "ss",
		allow = 1
	)
	private double tf$turnPlayer(double ss) {
		Player player = this.minecraft.player;
		if (!this.minecraft.options.smoothCamera && player != null) {
			ItemStack headStack = player.getItemBySlot(EquipmentSlot.HEAD);
			Float zoomModifier = headStack.get(TFDataComponents.ZOOM_ABILITY_MODIFIER.value());
			if (zoomModifier == null || !TravellersClientEvents.isZoomKeyHeld(player))
				return ss;

			double mod = 0.5D - 1 / (6 * ss);
			double fovMod = zoomModifier + 0.05F;
			return mod * ss / fovMod;
		}
		return ss;
	}
}
