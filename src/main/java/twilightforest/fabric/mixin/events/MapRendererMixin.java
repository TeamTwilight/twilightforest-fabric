package twilightforest.fabric.mixin.events;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MapRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twilightforest.fabric.TFMapDecorationRendererManager;
import twilightforest.fabric.TFRenderStateExtensions;
import twilightforest.fabric.util.ElementSkippingList;

import java.util.List;

@Mixin(MapRenderer.class)
abstract class MapRendererMixin {

	@Shadow
	@Final
	private TextureAtlas decorationSprites;

	@ModifyExpressionValue(
		method = "render(Lnet/minecraft/client/renderer/state/MapRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ZI)V",
		at = @At(value = "FIELD",
			target = "Lnet/minecraft/client/renderer/state/MapRenderState;decorations:Ljava/util/List;",
			opcode = Opcodes.GETFIELD
		),
		allow = 1
	)
	private List<MapRenderState.MapDecorationRenderState> tf$render$wrapDecorationList(
		List<MapRenderState.MapDecorationRenderState> original,
		@Local(argsOnly = true, name = "mapRenderState") MapRenderState mapRenderState,
		@Local(argsOnly = true, name = "poseStack") PoseStack poseStack,
		@Local(argsOnly = true, name = "submitNodeCollector") SubmitNodeCollector collector,
		@Local(argsOnly = true, name = "showOnlyFrame") boolean showOnlyFrame,
		@Local(argsOnly = true, name = "lightCoords") int lightCoords,
		@Share(namespace = "tf", value = "drawnCount") LocalIntRef drawnCount
	) {
		return new ElementSkippingList<>(original, decoration -> {
			if ((!showOnlyFrame || decoration.renderOnFrame) && TFMapDecorationRendererManager.render(decoration, poseStack, collector, mapRenderState, this.decorationSprites, lightCoords)) {
				drawnCount.set(drawnCount.get() + 1);
				return true;
			}
			return false;
		});
	}

	@ModifyVariable(
		method = "render(Lnet/minecraft/client/renderer/state/MapRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ZI)V",
		at = @At("LOAD"),
		name = "count",
		allow = 1
	)
	private int tf$render$wrapCount(
		int count,
		@Share(namespace = "tf", value = "drawnCount") LocalIntRef drawnCount
	) {
		return count + drawnCount.get();
	}

	@WrapOperation(
		method = "extractRenderState(Lnet/minecraft/world/level/saveddata/maps/MapId;Lnet/minecraft/world/level/saveddata/maps/MapItemSavedData;Lnet/minecraft/client/renderer/state/MapRenderState;)V",
		at = @At(
			value = "INVOKE",
			target = "Ljava/util/List;clear()V"
		),
		allow = 1
	)
	private void tf$extractRenderState$map(
		List<?> instance,
		Operation<Void> original,
		@Local(argsOnly = true, name = "mapData") MapItemSavedData mapData,
		@Local(argsOnly = true, name = "mapRenderState") MapRenderState mapRenderState
	) {
		original.call(instance);
		TFRenderStateExtensions.onUpdateMapRenderState(mapData, mapRenderState);
	}

	@ModifyExpressionValue(
		method = "extractRenderState(Lnet/minecraft/world/level/saveddata/maps/MapId;Lnet/minecraft/world/level/saveddata/maps/MapItemSavedData;Lnet/minecraft/client/renderer/state/MapRenderState;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/MapRenderer;extractDecorationRenderState(Lnet/minecraft/world/level/saveddata/maps/MapDecoration;)Lnet/minecraft/client/renderer/state/MapRenderState$MapDecorationRenderState;"
		),
		allow = 1
	)
	private MapRenderState.MapDecorationRenderState tf$extractRenderState$mapDecoration(
		MapRenderState.MapDecorationRenderState original,
		@Local(argsOnly = true, name = "mapData") MapItemSavedData mapData,
		@Local(argsOnly = true, name = "mapRenderState") MapRenderState mapRenderState,
		@Local(name = "decoration") MapDecoration decoration
	) {
		return TFRenderStateExtensions.onUpdateMapDecorationRenderState(decoration.type(), mapData, mapRenderState, original);
	}

	@Inject(
		method = "extractDecorationRenderState(Lnet/minecraft/world/level/saveddata/maps/MapDecoration;)Lnet/minecraft/client/renderer/state/MapRenderState$MapDecorationRenderState;",
		at = @At("TAIL"),
		allow = 1
	)
	private void tf$extractDecorationRenderState(
		MapDecoration decoration,
		CallbackInfoReturnable<MapRenderState.MapDecorationRenderState> cir
	) {
		cir.getReturnValue().setData(TFMapDecorationRendererManager.DECORATION_TYPE_KEY, decoration.type());
	}
}
