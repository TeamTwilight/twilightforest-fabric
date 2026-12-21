package twilightforest.fabric;

import com.google.common.collect.ImmutableList;
import com.google.common.reflect.TypeToken;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import twilightforest.fabric.interfaces.MapDecorationRenderStateModifier;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

@Environment(EnvType.CLIENT)
public final class TFRenderStateExtensions {

	private static final List<BiConsumer<MapItemSavedData, MapRenderState>> MAP = new ObjectArrayList<>();
	private static final Map<ResourceKey<MapDecorationType>, Collection<MapDecorationRenderStateModifier>> MAP_DECORATION = new Reference2ObjectArrayMap<>();
	private static final Map<Class<?>, Collection<BiConsumer<?, ?>>> ENTITY = new Reference2ObjectArrayMap<>();
	private static final Map<Class<?>, Collection<BiConsumer<?, ?>>> ENTITY_CACHE = new Reference2ObjectOpenHashMap<>();

	public static void addMap(BiConsumer<MapItemSavedData, MapRenderState> modifier) {
		MAP.add(modifier);
	}

	public static void addDecoration(ResourceKey<MapDecorationType> mapDecorationTypeKey, MapDecorationRenderStateModifier modifier) {
		MAP_DECORATION.computeIfAbsent(mapDecorationTypeKey, _ -> new ObjectArrayList<>()).add(modifier);
	}

	public static <E extends Entity, S extends EntityRenderState> void addEntity(TypeToken<? extends EntityRenderer<? extends E, ? extends S>> baseRenderer, BiConsumer<E, S> modifier) {
		ENTITY.computeIfAbsent(baseRenderer.getRawType(), _ -> new ObjectArrayList<>()).add(modifier);
	}

	public static void onUpdateMapRenderState(MapItemSavedData mapItemSavedData, MapRenderState renderState) {
		renderState.clearExtraData();
		for (BiConsumer<MapItemSavedData, MapRenderState> modifier : MAP)
			modifier.accept(mapItemSavedData, renderState);
	}

	public static MapRenderState.MapDecorationRenderState onUpdateMapDecorationRenderState(Holder<MapDecorationType> mapDecorationTypeHolder, MapItemSavedData mapItemSavedData, MapRenderState mapRenderState, MapRenderState.MapDecorationRenderState mapDecorationRenderState) {
		mapDecorationRenderState.clearExtraData();
		mapDecorationRenderState.setData(TFMapDecorationRendererManager.DECORATION_TYPE_KEY, mapDecorationTypeHolder);
		Collection<MapDecorationRenderStateModifier> modifiers = MAP_DECORATION.getOrDefault(mapDecorationTypeHolder.unwrapKey().orElseThrow(), List.of());
		for (MapDecorationRenderStateModifier modifier : modifiers)
			modifier.accept(mapItemSavedData, mapRenderState, mapDecorationRenderState);
		return mapDecorationRenderState;
	}

	@SuppressWarnings("unchecked")
	public static <E extends Entity, S extends EntityRenderState> void onUpdateEntityRenderState(EntityRenderer<E, S> renderer, E entity, S renderState) {
		renderState.clearExtraData();
		Collection<BiConsumer<E, S>> modifiers = (Collection<BiConsumer<E, S>>) (Object) ENTITY_CACHE.computeIfAbsent(renderer.getClass(), aClass -> {
			ImmutableList.Builder<BiConsumer<?, ?>> builder = ImmutableList.builder();
			for (Map.Entry<Class<?>, Collection<BiConsumer<?, ?>>> entry : ENTITY.entrySet())
				if (entry.getKey().isAssignableFrom(aClass))
					builder.addAll(entry.getValue());
			return builder.build();
		});
		for (BiConsumer<E, S> modifier : modifiers)
			modifier.accept(entity, renderState);
	}
}
