package twilightforest.fabric;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.lookup.v1.entity.EntityApiLookup;
import net.fabricmc.fabric.api.transfer.v1.item.InventoryStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.base.CombinedStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;
import net.minecraft.core.Direction;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.horse.AbstractChestedHorse;
import org.jetbrains.annotations.Nullable;
import twilightforest.TwilightForestMod;
import twilightforest.fabric.asm.mixin.AbstractHorseAccessor;
import twilightforest.fabric.common.PartEntity;

import java.util.ArrayList;
import java.util.List;

public final class FabricCommonSetup {

	public static EntityApiLookup<Storage<ItemVariant>, Direction> ENTITY_ITEM_STORAGE = EntityApiLookup.get(TwilightForestMod.prefix("entity_item_storage"), Storage.asClass(), Direction.class);

	private static @Nullable MinecraftServer currentServer;

	public static void init() {
		ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
			if (entity.twilightforest$isMultipartEntity()) {
				PartEntity<?>[] parts = entity.twilightforest$getParts();
				for (PartEntity<?> part : parts)
					world.twilightforest$getPartEntityMap().put(part.getId(), part);
			}
		});
		ServerEntityEvents.ENTITY_UNLOAD.register((entity, world) -> {
			if (entity.twilightforest$isMultipartEntity()) {
				PartEntity<?>[] parts = entity.twilightforest$getParts();
				for (PartEntity<?> part : parts)
					world.twilightforest$getPartEntityMap().remove(part.getId());
			}
		});

		ServerLifecycleEvents.SERVER_STARTING.register(server -> currentServer = server);
		ServerLifecycleEvents.SERVER_STOPPED.register(server -> currentServer = null);

		ENTITY_ITEM_STORAGE.registerForTypes(
			(entity, side) -> entity instanceof Container container ? InventoryStorage.of(container, side) : null,
			EntityType.CHEST_MINECART,
			EntityType.HOPPER_MINECART
		);

		ENTITY_ITEM_STORAGE.registerForTypes(
			(entity, side) -> {
				if (entity instanceof AbstractChestedHorse abstractChestedHorse && abstractChestedHorse.hasChest()) {
					InventoryStorage inventoryStorage = InventoryStorage.of(((AbstractHorseAccessor) abstractChestedHorse).tf$getInventory(), side);
					List<SingleSlotStorage<ItemVariant>> cargoSlots = new ArrayList<>();
					for (int slot = 1; slot < inventoryStorage.getSlotCount(); slot++)
						cargoSlots.add(inventoryStorage.getSlot(slot));
					return new CombinedStorage<>(cargoSlots);
				}
				return null;
			},
			EntityType.LLAMA,
			EntityType.TRADER_LLAMA,
			EntityType.DONKEY,
			EntityType.MULE
		);
	}

	public static @Nullable MinecraftServer getCurrentServer() {
		return currentServer;
	}
}
