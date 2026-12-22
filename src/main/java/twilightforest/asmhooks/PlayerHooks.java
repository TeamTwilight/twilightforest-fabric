package twilightforest.asmhooks;

import net.minecraft.ChatFormatting;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import twilightforest.TFCommon;
import twilightforest.advancements.DrinkFromFlaskTrigger;
import twilightforest.init.TFAdvancements;
import twilightforest.init.TFDataAttachments;
import twilightforest.init.TFDataComponents;
import twilightforest.init.TFItems;
import twilightforest.init.custom.TravellersModifiersManager;

import java.net.URI;

public final class PlayerHooks {

	public static float getFoodExhaustion(float f, Player player) {
		ItemStack chestStack = player.getItemBySlot(EquipmentSlot.CHEST);
		Float divisor = chestStack.get(TFDataComponents.EFFICIENT_EATER.value());
		if (!TravellersModifiersManager.isModifierActive(player, chestStack, TravellersModifiersManager.EFFICIENT_EATER_MODIFIER) || divisor == null)
			return f;
		return f * (1 / divisor);
	}

	public static void omPlayerCrafted(ItemStack itemStack, Player player, CraftingContainer inventory) {
		if (itemStack.is(TFItems.MOONWORM_QUEEN))
			player.level().playLocalSound(player.blockPosition(), SoundEvents.CAMEL_EAT, SoundSource.PLAYERS, 0.75F, 1.5F + (player.getRandom().nextFloat() * 0.25F), false);
		if (player instanceof ServerPlayer serverPlayer && itemStack.has(TFDataComponents.IS_TRAVELLERS_GEAR.value())) {
			ItemStack compareStack = ItemStack.EMPTY;
			for (int i = 0; i < inventory.getContainerSize(); i++)
				if (inventory.getItem(i).is(itemStack.getItem()))
					compareStack = inventory.getItem(i);
			if (!compareStack.isEmpty()) {
				var oldMods = TravellersModifiersManager.findAllInsertableModifiers(serverPlayer, compareStack);
				TravellersModifiersManager.findAllInsertableModifiers(serverPlayer, itemStack).stream()
					.filter(modifier -> !oldMods.contains(modifier)).toList()
					.forEach(modifier -> TFAdvancements.ADD_MODIFIER.value().trigger(serverPlayer, modifier.key().identifier()));
			}
		}
	}

	public static void onAdvancementEarned(AdvancementHolder holder, ServerPlayer player) {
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
