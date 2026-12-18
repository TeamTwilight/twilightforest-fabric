package twilightforest.fabric.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.TFCommon;
import twilightforest.advancements.DrinkFromFlaskTrigger;
import twilightforest.init.TFDataAttachments;

import java.net.URI;

@Mixin(PlayerAdvancements.class)
abstract class PlayerAdvancementsMixin {

	@Shadow
	private ServerPlayer player;

	@Inject(
		method = "lambda$award$0",
		at = @At("TAIL"),
		allow = 1
	)
	private void tf$award(
		AdvancementHolder holder,
		DisplayInfo display,
		CallbackInfo ci
	) {
		if (holder.id().equals(TFCommon.prefix("progression_end"))) {
			player.sendSystemMessage(
				Component.translatable("gui.twilightforest.progression_end.message",
					Component.translatable("gui.twilightforest.progression_end.discord")
						.withStyle(style -> style.withColor(ChatFormatting.BLUE)
							.applyFormat(ChatFormatting.UNDERLINE)
							.withClickEvent(new ClickEvent.OpenUrl(URI.create("https://discord.experiment115.com/")))
					)
				)
			);
		}
		for (var criteria : holder.value().criteria().entrySet()) {
			if (criteria.getValue().trigger() instanceof DrinkFromFlaskTrigger) {
				player.getAttachedOrCreate(TFDataAttachments.FLASK_DOSES).resetDoses();
				break;
			}
		}
	}
}
