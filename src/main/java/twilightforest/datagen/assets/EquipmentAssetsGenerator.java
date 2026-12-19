package twilightforest.datagen.assets;

import com.mojang.serialization.Codec;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;
import twilightforest.init.TFEquipmentAssets;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class EquipmentAssetsGenerator implements DataProvider {

	private final PackOutput.PathProvider pathProvider;

	public EquipmentAssetsGenerator(PackOutput output) {
		this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "equipment");
	}

	private static void bootstrap(BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> consumer) {
		TFEquipmentAssets.bootstrap(consumer);
	}

	public CompletableFuture<?> run(CachedOutput cache) {
		Map<ResourceKey<EquipmentAsset>, EquipmentClientInfo> equipmentAssets = new HashMap<>();
		bootstrap((id, asset) -> {
			if (equipmentAssets.putIfAbsent(id, asset) != null)
				throw new IllegalStateException("Tried to register equipment asset twice for id: " + id);
		});
		Codec<EquipmentClientInfo> codec = EquipmentClientInfo.CODEC;
		PackOutput.PathProvider provider = this.pathProvider;
		Objects.requireNonNull(provider);
		return DataProvider.saveAll(cache, codec, provider::json, equipmentAssets);
	}

	@Override
	public String getName() {
		return "TF Equipment Asset Provider";
	}
}
