package twilightforest.fabric;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import twilightforest.fabric.common.PartEntity;

public final class FabricCommonSetup {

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
	}
}
