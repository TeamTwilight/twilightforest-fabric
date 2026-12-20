package twilightforest.events;

import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import tamaized.beanification.Component;
import tamaized.beanification.PostConstruct;
import twilightforest.init.*;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.inventory.InventoryUtil;
import twilightforest.item.travellers_gear.modifiers.TravellersModifier;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

@Component
public class TravellersGearEvents {
	private static final List<? extends AttachmentType<?>> ATTACHMENTS_TO_PRESERVE_ON_DEATH = List.of(
		TFDataAttachments.TRAVELLERS_GOGGLES_RED_THREAD_VISION
	);

	@PostConstruct
	private void setup() {
		ServerPlayerEvents.COPY_FROM.register(this::keepAttachmentsOnDeath);
	}

	// [VanillaCopy]
	public static double calculateFallDamage(LivingEntity entity, double distance, float damageMultiplier) {
		double safeFallDistance = entity.getAttributeValue(Attributes.SAFE_FALL_DISTANCE);
		double unsafeFallDistance = distance - safeFallDistance;
		return Mth.ceil(unsafeFallDistance * damageMultiplier * entity.getAttributeValue(Attributes.FALL_DAMAGE_MULTIPLIER));
	}

	public static <T> void returnModifierItems(Player player, ItemStack top, ItemStack bottom, ResourceKey<TravellersModifier> modifierKey, DataComponentType<T> componentType, Function<T, Stream<ItemStack>> itemStreamExtractor) {
		getUniqueTravellersGear(top, bottom, stack ->
			TravellersModifiersManager.hasTravellersModifier(player.registryAccess(), stack, modifierKey)
		).map(stack -> stack.get(componentType))
			.ifPresent(component ->
				itemStreamExtractor.apply(component)
					.forEach(itemStack -> InventoryUtil.giveItemToPlayerAndPlaySound(player, itemStack, Prediction.PREDICTED))
			);
	}

	public static Optional<ItemStack> getUniqueTravellersGear(ItemStack top, ItemStack bottom, Predicate<ItemStack> predicate) {
		List<ItemStack> travellersItemStacks = Stream.of(top, bottom)
			.filter(stack -> stack.has(TFDataComponents.IS_TRAVELLERS_GEAR.value()))
			.filter(predicate)
			.toList();
		return travellersItemStacks.size() == 1 ? Optional.of(travellersItemStacks.getFirst()) : Optional.empty();
	}

	public void keepAttachmentsOnDeath(ServerPlayer oldPlayer, ServerPlayer newPlayer, boolean alive) {
		if (!alive) {
			for (AttachmentType<?> attachmentHolder : ATTACHMENTS_TO_PRESERVE_ON_DEATH) {
				copyAttachmentData(oldPlayer, newPlayer, attachmentHolder);
			}
		}
	}

	private <T> void copyAttachmentData(Player source, Player target, AttachmentType<T> type) {
		if (source.hasAttached(type)) {
			target.setAttached(type, source.getAttachedOrCreate(type));
		}
	}
}
