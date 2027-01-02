package twilightforest.client.model.block.forcefield;

import net.minecraft.client.renderer.block.model.BlockElement;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.*;
import net.minecraft.resources.ResourceLocation;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public record UnbakedForceFieldModel(Map<BlockElement, ForceFieldModelLoader.Condition> elementsAndConditions, List<String> textureKeys, BlockModel model) implements UnbakedModel {

	@Override
	public BakedModel bake(ModelBaker baker, Function<Material, TextureAtlasSprite> spriteGetter, ModelState state, ResourceLocation location) {
		BlockModel parent = this.model.getRootModel();
		Map<String, Material> materials = new HashMap<>();
		for (String texture : this.textureKeys)
			materials.put(texture, this.model.getMaterial(texture));
		return new ForceFieldModel(this.elementsAndConditions, materials, spriteGetter, true, parent.getGuiLight() == BlockModel.GuiLight.SIDE, parent.getTransforms(), ItemOverrides.EMPTY);
	}

	@Override
	public Collection<ResourceLocation> getDependencies() {
		return this.model.getDependencies();
	}

	@Override
	public void resolveParents(Function<ResourceLocation, UnbakedModel> resolver) {
		this.model.resolveParents(resolver);
	}
}
