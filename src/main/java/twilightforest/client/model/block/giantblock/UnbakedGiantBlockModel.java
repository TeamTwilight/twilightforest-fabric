package twilightforest.client.model.block.giantblock;

import net.fabricmc.fabric.api.renderer.v1.material.BlendMode;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.*;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.function.Function;

public record UnbakedGiantBlockModel(BlockModel model, ResourceLocation parent, BlendMode renderType) implements UnbakedModel {

	@Override
	public BakedModel bake(ModelBaker baker, Function<Material, TextureAtlasSprite> spriteGetter, ModelState state, ResourceLocation location) {
		TextureAtlasSprite[] sprites;
		if (this.model.hasTexture("all")) {
			sprites = new TextureAtlasSprite[]{spriteGetter.apply(this.model.getMaterial("all"))};
		} else {
			ArrayList<TextureAtlasSprite> materials = new ArrayList<>();
			for (Direction dir : Direction.values()) {
				materials.add(spriteGetter.apply(this.model.getMaterial(dir.getName().toLowerCase(Locale.ROOT))));
			}
			sprites = materials.toArray(new TextureAtlasSprite[]{});
		}

		return new GiantBlockModel(sprites, spriteGetter.apply(this.model.getMaterial("particle")), ItemOverrides.EMPTY, this.model.getTransforms(), renderType);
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
