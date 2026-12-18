package twilightforest.datagen.data.tags.compat;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import twilightforest.init.TFEntities;
import twilightforest.tags.TFEntityTypeTags;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModdedEntityTypeTagGenerator extends EntityTypeTagsProvider {

	public ModdedEntityTypeTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
		super(output, provider);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		this.tag(TFEntityTypeTags.AC_RESISTS_ACID).twilightforest$addAll(List.of(TFEntities.HYDRA.unwrapKey().orElseThrow(), TFEntities.NAGA.unwrapKey().orElseThrow()));
		this.tag(TFEntityTypeTags.AC_RESISTS_MAGNETS).addTag(TFEntityTypeTags.BOSSES);
		this.tag(TFEntityTypeTags.AC_RESISTS_TREMORSAURUS_ROAR).twilightforest$addAll(List.of(TFEntities.HYDRA.unwrapKey().orElseThrow(), TFEntities.UR_GHAST.unwrapKey().orElseThrow()));

		this.tag(TFEntityTypeTags.AETHER_DEFLECTABLE_PROJECTILES).twilightforest$addAll(List.of(
			TFEntities.NATURE_BOLT.unwrapKey().orElseThrow(),
			TFEntities.LICH_BOLT.unwrapKey().orElseThrow(),
			TFEntities.WAND_BOLT.unwrapKey().orElseThrow(),
			TFEntities.SLIME_BLOB.unwrapKey().orElseThrow(),
			TFEntities.ICE_SNOWBALL.unwrapKey().orElseThrow()));

		this.tag(TFEntityTypeTags.AETHER_FIRE_MOB).twilightforest$add(TFEntities.FIRE_BEETLE.unwrapKey().orElseThrow());
		this.tag(TFEntityTypeTags.AETHER_PIGS).twilightforest$add(TFEntities.BOAR.unwrapKey().orElseThrow());

		this.tag(TFEntityTypeTags.AN_JAR_BLACKLIST).addTag(TFEntityTypeTags.BOSSES);
		this.tag(TFEntityTypeTags.AN_JAR_RELEASE_BLACKLIST).addTag(TFEntityTypeTags.BOSSES);

		this.tag(TFEntityTypeTags.IE_SHADER_BLACKLIST).addTag(TFEntityTypeTags.BOSSES);
	}
}
