package twilightforest.client.model.block.forcefield;

import com.google.gson.*;
import net.fabricmc.fabric.api.client.model.loading.v1.PreparableModelLoadingPlugin;
import net.minecraft.client.renderer.block.model.BlockElement;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.GsonHelper;
import org.jetbrains.annotations.Nullable;
import twilightforest.client.model.block.forcefield.ForceFieldModel.ExtraDirection;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class ForceFieldModelLoader {
	private static final String LOADER_ID = "twilightforest:force_field";

	public static void init() {
		PreparableModelLoadingPlugin.register(
			(resourceManager, executor) -> CompletableFuture.supplyAsync(() -> load(resourceManager), executor),
			(data, pluginContext) -> pluginContext.resolveModel().register(resolver -> data.get(resolver.id()))
		);
	}

	public static Map<ResourceLocation, UnbakedForceFieldModel> load(ResourceManager resourceManager) {
		Map<ResourceLocation, UnbakedForceFieldModel> models = new HashMap<>();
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
					throw new RuntimeException("Failed to load force field model: " + id, e);
				}
			});
		return Map.copyOf(models);
	}

	@SuppressWarnings("ConstantConditions")
	public static UnbakedForceFieldModel read(JsonObject json) throws JsonParseException {
		BlockModel model = BlockModel.fromString(json.toString());
		Map<BlockElement, Condition> elementsAndConditions = new HashMap<>();

		if (json.has("elements")) {
			List<BlockElement> elements = model.getElements();
			int index = 0;
			for (JsonElement jsonElement : GsonHelper.getAsJsonArray(json, "elements")) {
				ExtraDirection direction = null;
				boolean b = false;
				List<ExtraDirection> parents = new ArrayList<>();

				if (jsonElement instanceof JsonObject element) {
					if (element.get("condition") instanceof JsonObject condition) {
						direction = ForceFieldModel.ExtraDirection.byName(GsonHelper.getAsString(condition, "direction", "up"));
						b = GsonHelper.getAsBoolean(condition, "if", true);
						for (JsonElement parentElement : GsonHelper.getAsJsonArray(condition, "parents")) {
							parents.add(ForceFieldModel.ExtraDirection.byName(parentElement.getAsString()));
						}
					}
				}
				elementsAndConditions.put(elements.get(index++), new Condition(direction, b, parents));
			}
		}

		return new UnbakedForceFieldModel(elementsAndConditions, new ArrayList<>(GsonHelper.getAsJsonObject(json, "textures").keySet()), model);
	}

	record Condition(@Nullable ExtraDirection direction, boolean b, List<ExtraDirection> parents) {

	}
}
