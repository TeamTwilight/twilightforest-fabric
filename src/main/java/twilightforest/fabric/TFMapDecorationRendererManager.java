package twilightforest.fabric;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.Holder;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import twilightforest.fabric.interfaces.MapDecorationRenderer;

import java.util.IdentityHashMap;
import java.util.Map;

@Environment(EnvType.CLIENT)
public final class TFMapDecorationRendererManager {

	public static final RenderStateDataKey<Holder<MapDecorationType>> DECORATION_TYPE_KEY = RenderStateDataKey.create(() -> "map_decoration_type");
	private static final Map<MapDecorationType, MapDecorationRenderer> RENDERERS = new IdentityHashMap<>();

	public static void addRenderer(MapDecorationType type, MapDecorationRenderer renderer) {
		RENDERERS.put(type, renderer);
	}

	public static boolean render(MapRenderState.MapDecorationRenderState decorationRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, MapRenderState mapRenderState, TextureAtlas decorationSprites, int packedLight) {
		MapDecorationRenderer decorationRenderer = RENDERERS.get(decorationRenderState.getData(DECORATION_TYPE_KEY).value());
		if (decorationRenderer != null)
			return decorationRenderer.render(decorationRenderState, poseStack, submitNodeCollector, mapRenderState, decorationSprites, packedLight);
		return false;
	}
}
