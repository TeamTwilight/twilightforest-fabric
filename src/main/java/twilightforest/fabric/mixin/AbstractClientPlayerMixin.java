package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.item.EnderBowItem;
import twilightforest.item.IceBowItem;
import twilightforest.item.SeekerBowItem;
import twilightforest.item.TripleBowItem;

@Mixin(AbstractClientPlayer.class)
abstract class AbstractClientPlayerMixin {

	@ModifyReturnValue(
		method = "getFieldOfViewModifier(ZF)F",
		at = @At(
			value = "RETURN",
			ordinal = 1
		),
		allow = 1
	)
	private float tf$getFieldOfViewModifier(
		float original,
		@Local(name = "modifier") float modifier
	) {
		Player player = (AbstractClientPlayer) (Object) this;
		if (player.isUsingItem()) {
			Item useItem = player.getUseItem().getItem();
			if (useItem instanceof TripleBowItem || useItem instanceof EnderBowItem || useItem instanceof IceBowItem || useItem instanceof SeekerBowItem) {
				float f = player.getTicksUsingItem() / 20.0F;
				f = f > 1.0F ? 1.0F : f * f;
				return (float) Mth.lerp(Minecraft.getInstance().options.fovEffectScale().get(), 1.0F, (modifier * (1.0F - f * 0.15F)));
			}
		}
		return original;
	}
}
