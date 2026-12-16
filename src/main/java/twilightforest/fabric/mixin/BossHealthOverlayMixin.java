package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.BossEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.entity.boss.bar.ClientTFBossBar;

@Mixin(BossHealthOverlay.class)
abstract class BossHealthOverlayMixin {

	@WrapWithCondition(
		method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/gui/components/BossHealthOverlay;extractBar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IILnet/minecraft/world/BossEvent;)V"
		),
		allow = 1
	)
	private boolean tf$extractRenderState$extractBar(
		BossHealthOverlay instance,
		GuiGraphicsExtractor graphics,
		int x,
		int y,
		BossEvent event
	) {
		return !(event instanceof ClientTFBossBar);
	}

	@WrapWithCondition(
		method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V"
		),
		allow = 1
	)
	private boolean tf$extractRenderState$text(
		GuiGraphicsExtractor instance,
		Font font,
		Component str,
		int x,
		int y,
		int color,
		@Local(name = "event") LerpingBossEvent event
	) {
		if (event instanceof ClientTFBossBar bossEvent) {
			bossEvent.renderBossBar(instance, x, y);
			return false;
		}
		return true;
	}
}
