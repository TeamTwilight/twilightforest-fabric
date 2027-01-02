package twilightforest.client.model.block.aurorablock;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import net.fabricmc.fabric.api.client.model.loading.v1.PreparableModelLoadingPlugin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class NoiseVaryingModelLoader {
	private static final String LOADER_ID = "twilightforest:noise_varying";

	public static void init() {
		PreparableModelLoadingPlugin.register(
			(resourceManager, executor) -> CompletableFuture.supplyAsync(() -> load(resourceManager), executor),
			(data, pluginContext) -> pluginContext.resolveModel().register(resolver -> data.get(resolver.id()))
		);
	}

	private NoiseVaryingModelLoader() {
	}

	public static Map<ResourceLocation, UnbakedNoiseVaryingModel> load(ResourceManager resourceManager) {
		Map<ResourceLocation, UnbakedNoiseVaryingModel> models = new HashMap<>();
		resourceManager.listResources("models", id -> id.getPath().endsWith(".json"))
			.forEach((id, resource) -> {
				try (Reader reader = resource.openAsReader()) {
					JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
					if (json.has("loader") && LOADER_ID.equals(json.get("loader").getAsString())) {
						String path = id.getPath().substring("models/".length());
						path = path.substring(0, path.length() - ".json".length());
						ResourceLocation modelId = new ResourceLocation(id.getNamespace(), path);
						models.put(modelId, read(json));
					}
				} catch (IOException | JsonParseException e) {
					throw new RuntimeException("Failed to load noise varying model: " + id, e);
				}
			});
		return Map.copyOf(models);
	}

	public static UnbakedNoiseVaryingModel read(JsonObject json) throws JsonParseException {
		List<String> builder = new ArrayList<>();

		for (JsonElement entry : json.getAsJsonArray("variants")) {
			builder.add(entry.getAsString());
		}

		return new UnbakedNoiseVaryingModel(builder.toArray(String[]::new));
	}
}
