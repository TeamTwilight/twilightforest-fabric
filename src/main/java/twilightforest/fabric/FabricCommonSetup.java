package twilightforest.fabric;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.server.MinecraftServer;
import org.jetbrains.annotations.Nullable;
import twilightforest.fabric.common.PartEntity;

public final class FabricCommonSetup {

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
	}

	public static @Nullable MinecraftServer getCurrentServer() {
		return currentServer;
	}
}
