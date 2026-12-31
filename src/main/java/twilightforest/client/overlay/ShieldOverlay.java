package twilightforest.client.overlay;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudStatusBarHeightRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;
import twilightforest.TFCommon;
import twilightforest.client.event.OverlayHandler;
import twilightforest.config.ConfigProxy;
import twilightforest.init.TFDataAttachments;

public class ShieldOverlay {

	private static final Identifier FORTIFICATION_SHIELD_SPRITE = TFCommon.prefix("fortification_shield");

	public static void render(GuiGraphicsExtractor graphics, Minecraft minecraft, Gui gui, @Nullable Player player) {
		if (player != null && !minecraft.gui.hud.isHidden() && (minecraft.gameMode.canHurtPlayer() || ConfigProxy.CONFIG.getShowFortificationShieldIndicatorInCreative()) && player.hasAttached(TFDataAttachments.FORTIFICATION_SHIELDS) && player.getAttachedOrCreate(TFDataAttachments.FORTIFICATION_SHIELDS).shieldsLeft() > 0 && ConfigProxy.CONFIG.getShowFortificationShieldIndicator()) {
			int shieldCount = player.getAttachedOrCreate(TFDataAttachments.FORTIFICATION_SHIELDS).shieldsLeft();
			for (int i = 0; i < Math.min(shieldCount, 10); i++) {
				graphics.blitSprite(RenderPipelines.GUI_TEXTURED, FORTIFICATION_SHIELD_SPRITE, graphics.guiWidth() / 2 - 91 + (i * 8), graphics.guiHeight() - HudStatusBarHeightRegistry.getHeight(OverlayHandler.FORTIFICATION_SHIELD_COUNT), 9, 9);
			}
		}
	}
}
