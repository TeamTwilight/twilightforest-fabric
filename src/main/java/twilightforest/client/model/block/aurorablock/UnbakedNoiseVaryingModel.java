package twilightforest.client.model.block.aurorablock;

import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.*;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public class UnbakedNoiseVaryingModel implements UnbakedModel {
	private final String[] importVariants;
	private final List<BlockModel> variants;

	public UnbakedNoiseVaryingModel(String[] variants) {
		this.importVariants = variants;
		this.variants = new ArrayList<>(this.importVariants.length);
	}

	@Override
	public Collection<ResourceLocation> getDependencies() {
		return Arrays.stream(this.importVariants).map(ResourceLocation::new).toList();
	}

	@Override
	public void resolveParents(Function<ResourceLocation, UnbakedModel> resolver) {
		for (String variant : this.importVariants) {
			BlockModel checkedParent = resolveParent(resolver, variant);

			this.variants.add(checkedParent);
		}
	}

	@Override
	public @Nullable BakedModel bake(ModelBaker baker, Function<Material, TextureAtlasSprite> spriteGetter, ModelState state, ResourceLocation location) {
		BakedModel[] bakedVariants = new BakedModel[this.importVariants.length];

		for (int i = 0; i < bakedVariants.length; i++) {
			BlockModel variant = this.variants.get(i);
			bakedVariants[i] = variant.bake(baker, variant, spriteGetter, state, location, variant.getGuiLight().lightLikeBlock());
		}

		return new NoiseVaryingModel(bakedVariants);
	}

	@NotNull
	private static BlockModel resolveParent(Function<ResourceLocation, UnbakedModel> modelGetter, String variant) {
		if (modelGetter.apply(new ResourceLocation(variant)) instanceof BlockModel blockModel) {
			blockModel.resolveParents(modelGetter);
			return blockModel;
		}

		return (BlockModel) modelGetter.apply(ModelBakery.MISSING_MODEL_LOCATION);
	}
}
