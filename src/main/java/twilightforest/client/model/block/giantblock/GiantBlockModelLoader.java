package twilightforest.client.model.block.giantblock;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import net.fabricmc.fabric.api.client.model.loading.v1.PreparableModelLoadingPlugin;
import net.fabricmc.fabric.api.renderer.v1.material.BlendMode;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class GiantBlockModelLoader {

	private static final String LOADER_ID = "twilightforest:giant_block";

	public static void init() {
		PreparableModelLoadingPlugin.register(
			(resourceManager, executor) -> CompletableFuture.supplyAsync(() -> load(resourceManager), executor),
			(data, pluginContext) -> pluginContext.resolveModel().register(resolver -> data.get(resolver.id()))
		);
	}

	public static Map<ResourceLocation, UnbakedGiantBlockModel> load(ResourceManager resourceManager) {
		Map<ResourceLocation, UnbakedGiantBlockModel> models = new HashMap<>();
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
					throw new RuntimeException("Failed to load giant block model: " + id, e);
				}
			});
		return Map.copyOf(models);
	}

	public static UnbakedGiantBlockModel read(JsonObject object) throws JsonParseException {
		ResourceLocation parent = ResourceLocation.tryParse(object.get("parent_block").getAsString());
		BlockModel model = BlockModel.fromString(object.toString());

		assert parent != null;
		return new UnbakedGiantBlockModel(model, parent, getRenderType(object));
	}

	private static BlendMode getRenderType(JsonObject object) {
		if (!object.has("render_type"))
			return BlendMode.SOLID;
		ResourceLocation id = ResourceLocation.tryParse(object.get("render_type").getAsString());
		if (id == null || !id.getNamespace().equals("minecraft"))
			throw new JsonParseException("Invalid render_type in giant block model");
		return switch (id.getPath()) {
			case "solid" -> BlendMode.SOLID;
			case "cutout" -> BlendMode.CUTOUT;
			case "cutout_mipped" -> BlendMode.CUTOUT_MIPPED;
			case "translucent" -> BlendMode.TRANSLUCENT;
			default -> throw new JsonParseException("Unsupported render_type " + id);
		};
	}
}
