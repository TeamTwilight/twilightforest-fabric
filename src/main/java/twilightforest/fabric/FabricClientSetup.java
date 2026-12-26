package twilightforest.fabric;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import twilightforest.fabric.common.PartEntity;

public final class FabricClientSetup {

	public static void init() {
		ClientEntityEvents.ENTITY_LOAD.register((entity, world) -> {
			if (entity.twilightforest$isMultipartEntity()) {
				PartEntity<?>[] parts = entity.twilightforest$getParts();
				for (PartEntity<?> part : parts)
					world.twilightforest$getPartEntityMap().put(part.getId(), part);
			}
		});
		ClientEntityEvents.ENTITY_UNLOAD.register((entity, world) -> {
			if (entity.twilightforest$isMultipartEntity()) {
				PartEntity<?>[] parts = entity.twilightforest$getParts();
				for (PartEntity<?> part : parts)
					world.twilightforest$getPartEntityMap().remove(part.getId());
			}
		});
	}
}
