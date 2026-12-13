package twilightforest.fabric.interfaces.extensions;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.jspecify.annotations.Nullable;
import twilightforest.fabric.interfaces.EntityWithComplexSpawn;
import twilightforest.fabric.util.AdvancedAddEntityPayload;
import twilightforest.fabric.util.PartEntity;

import java.util.function.Consumer;

public interface TwilightForestEntityExtension {

	default boolean twilightforest$isMultipartEntity() {
		return false;
	}

	default PartEntity<?> @Nullable [] twilightforest$getParts() {
		return null;
	}

	default boolean twilightforest$canRiderInteract() {
		return false;
	}

	default void twilightforest$sendPairingData(ServerPlayer serverPlayer, Consumer<CustomPacketPayload> bundleBuilder) {
		if (this instanceof EntityWithComplexSpawn) {
			bundleBuilder.accept(new AdvancedAddEntityPayload(self()));
		}
	}

	private Entity self() {
		return (Entity) this;
	}
}
