package twilightforest.datagen.data.tags;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import twilightforest.init.TFDamageTypes;
import twilightforest.tags.TFDamageTypeTags;

import java.util.concurrent.CompletableFuture;

public class DamageTypeTagGenerator extends TagsProvider<DamageType> {

	public DamageTypeTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> future) {
		super(output, Registries.DAMAGE_TYPE, future);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		this.tag(TFDamageTypes.GHAST_TEAR, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.DAMAGES_HELMET, DamageTypeTags.AVOIDS_GUARDIAN_THORNS, DamageTypeTags.NO_KNOCKBACK);
		this.tag(TFDamageTypes.HYDRA_BITE);
		this.tag(TFDamageTypes.HYDRA_FIRE, DamageTypeTags.IS_FIRE, DamageTypeTags.IGNITES_ARMOR_STANDS, DamageTypeTags.AVOIDS_GUARDIAN_THORNS);
		this.tag(TFDamageTypes.HYDRA_MORTAR, DamageTypeTags.IS_FIRE, DamageTypeTags.IGNITES_ARMOR_STANDS, DamageTypeTags.AVOIDS_GUARDIAN_THORNS);
		this.tag(TFDamageTypes.LICH_BOLT, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.IS_PROJECTILE, DamageTypeTags.WITCH_RESISTANT_TO, TFDamageTypeTags.BREAKS_LICH_SHIELDS, DamageTypeTags.BYPASSES_WOLF_ARMOR);
		this.tag(TFDamageTypes.LICH_BOMB, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.IS_PROJECTILE, DamageTypeTags.WITCH_RESISTANT_TO, DamageTypeTags.BYPASSES_WOLF_ARMOR, DamageTypeTags.IS_EXPLOSION);
		this.tag(TFDamageTypes.CHILLING_BREATH);
		this.tag(TFDamageTypes.SQUISH);
		this.tag(TFDamageTypes.THROWN_AXE, DamageTypeTags.IS_PROJECTILE);
		this.tag(TFDamageTypes.THROWN_PICKAXE, DamageTypeTags.IS_PROJECTILE);
		this.tag(TFDamageTypes.THORNS, DamageTypeTags.NO_KNOCKBACK);
		this.tag(TFDamageTypes.OREBERRY, DamageTypeTags.NO_KNOCKBACK);
		this.tag(TFDamageTypes.KNIGHTMETAL);
		this.tag(TFDamageTypes.FIERY, DamageTypeTags.IS_FIRE, DamageTypeTags.NO_KNOCKBACK);
		this.tag(TFDamageTypes.FIRE_JET, DamageTypeTags.IS_FIRE, DamageTypeTags.IGNITES_ARMOR_STANDS, DamageTypeTags.NO_KNOCKBACK);
		this.tag(TFDamageTypes.REACTOR, DamageTypeTags.NO_KNOCKBACK);
		this.tag(TFDamageTypes.SLIDER);
		this.tag(TFDamageTypes.THROWN_BLOCK, DamageTypeTags.DAMAGES_HELMET, DamageTypeTags.IS_PROJECTILE);
		this.tag(TFDamageTypes.AXING);
		this.tag(TFDamageTypes.SLAM, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.NO_ANGER, DamageTypeTags.AVOIDS_GUARDIAN_THORNS);
		this.tag(TFDamageTypes.YEETED, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.IS_FALL, DamageTypeTags.AVOIDS_GUARDIAN_THORNS);
		this.tag(TFDamageTypes.ANT);
		this.tag(TFDamageTypes.HAUNT);
		this.tag(TFDamageTypes.CLAMPED, DamageTypeTags.NO_KNOCKBACK);
		this.tag(TFDamageTypes.SCORCHED, DamageTypeTags.IS_FIRE, DamageTypeTags.IGNITES_ARMOR_STANDS);
		this.tag(TFDamageTypes.FROZEN, DamageTypeTags.BYPASSES_WOLF_ARMOR);
		this.tag(TFDamageTypes.SPIKED);
		this.tag(TFDamageTypes.LEAF_BRAIN, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.IS_PROJECTILE, DamageTypeTags.WITCH_RESISTANT_TO, DamageTypeTags.BYPASSES_WOLF_ARMOR);
		this.tag(TFDamageTypes.LOST_WORDS, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.IS_PROJECTILE, DamageTypeTags.WITCH_RESISTANT_TO, DamageTypeTags.BYPASSES_WOLF_ARMOR);
		this.tag(TFDamageTypes.SCHOOLED, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.IS_PROJECTILE, DamageTypeTags.WITCH_RESISTANT_TO, DamageTypeTags.BYPASSES_WOLF_ARMOR);
		this.tag(TFDamageTypes.SNOWBALL_FIGHT, DamageTypeTags.IS_PROJECTILE);
		this.tag(TFDamageTypes.TWILIGHT_SCEPTER, DamageTypeTags.IS_PROJECTILE, TFDamageTypeTags.BREAKS_LICH_SHIELDS);
		this.tag(TFDamageTypes.LIFEDRAIN, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.IS_PROJECTILE, DamageTypeTags.BYPASSES_WOLF_ARMOR);
		this.tag(TFDamageTypes.EXPIRED, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.BYPASSES_RESISTANCE, DamageTypeTags.ALWAYS_MOST_SIGNIFICANT_FALL, DamageTypeTags.BYPASSES_INVULNERABILITY, DamageTypeTags.BYPASSES_WOLF_ARMOR);
		this.tag(TFDamageTypes.FALLING_ICE, DamageTypeTags.BYPASSES_ENCHANTMENTS);
		this.tag(TFDamageTypes.MOONWORM, DamageTypeTags.NO_KNOCKBACK);
		this.tag(TFDamageTypes.ACID_RAIN, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.WITCH_RESISTANT_TO, DamageTypeTags.BYPASSES_WOLF_ARMOR, DamageTypeTags.NO_KNOCKBACK);
		this.tag(TFDamageTypes.OMINOUS_FIRE, DamageTypeTags.BYPASSES_ARMOR, DamageTypeTags.WITHER_IMMUNE_TO, DamageTypeTags.NO_KNOCKBACK, DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES);

		this.tag(DamageTypes.MAGIC, TFDamageTypeTags.BREAKS_LICH_SHIELDS);
		this.tag(DamageTypes.INDIRECT_MAGIC, TFDamageTypeTags.BREAKS_LICH_SHIELDS);
		this.tag(DamageTypes.SONIC_BOOM, TFDamageTypeTags.BREAKS_LICH_SHIELDS);
	}

	@SafeVarargs
	private void tag(ResourceKey<DamageType> type, TagKey<DamageType>... tags) {
		for (TagKey<DamageType> key : tags) {
			tag(key).add(type);
		}
	}
}
