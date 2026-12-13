package twilightforest.fabric.interfaces;

import net.minecraft.network.RegistryFriendlyByteBuf;

public interface EntityWithComplexSpawn {

	void writeSpawnData(RegistryFriendlyByteBuf buffer);

	void readSpawnData(RegistryFriendlyByteBuf additionalData);
}
