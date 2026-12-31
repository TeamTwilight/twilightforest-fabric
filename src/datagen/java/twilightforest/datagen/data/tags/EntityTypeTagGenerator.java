package twilightforest.datagen.data.tags;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalEntityTypeTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityTypes;
import twilightforest.datagen.data.tags.compat.ModdedEntityTypeTagGenerator;
import twilightforest.tags.TFEntityTypeTags;
import twilightforest.init.TFEntities;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class EntityTypeTagGenerator extends ModdedEntityTypeTagGenerator {

	public EntityTypeTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
		super(output, provider);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		super.addTags(provider);
		this.tag(EntityTypeTags.SKELETONS).twilightforest$addAll(List.of(TFEntities.SKELETON_DRUID.unwrapKey().orElseThrow(), TFEntities.LICH.unwrapKey().orElseThrow(), TFEntities.KNIGHT_PHANTOM.unwrapKey().orElseThrow()));
		this.tag(EntityTypeTags.ZOMBIES).twilightforest$addAll(List.of(TFEntities.LICH_MINION.unwrapKey().orElseThrow(), TFEntities.LOYAL_ZOMBIE.unwrapKey().orElseThrow(), TFEntities.RISING_ZOMBIE.unwrapKey().orElseThrow()));
		this.tag(EntityTypeTags.UNDEAD).twilightforest$add(TFEntities.WRAITH.unwrapKey().orElseThrow());
		this.tag(EntityTypeTags.BURN_IN_DAYLIGHT).twilightforest$add(TFEntities.SKELETON_DRUID.unwrapKey().orElseThrow());
		this.tag(EntityTypeTags.ARROWS).twilightforest$addAll(List.of(TFEntities.ICE_ARROW.unwrapKey().orElseThrow(), TFEntities.SEEKER_ARROW.unwrapKey().orElseThrow()));
		this.tag(EntityTypeTags.IMPACT_PROJECTILES).twilightforest$addAll(List.of(
			TFEntities.NATURE_BOLT.unwrapKey().orElseThrow(),
			TFEntities.LICH_BOLT.unwrapKey().orElseThrow(),
			TFEntities.WAND_BOLT.unwrapKey().orElseThrow(),
			TFEntities.LICH_BOMB.unwrapKey().orElseThrow(),
			TFEntities.MOONWORM_SHOT.unwrapKey().orElseThrow(),
			TFEntities.SLIME_BLOB.unwrapKey().orElseThrow(),
			TFEntities.THROWN_WEP.unwrapKey().orElseThrow(),
			TFEntities.THROWN_ICE.unwrapKey().orElseThrow(),
			TFEntities.FALLING_ICE.unwrapKey().orElseThrow(),
			TFEntities.ICE_SNOWBALL.unwrapKey().orElseThrow(),
			TFEntities.CHAIN_BLOCK.unwrapKey().orElseThrow()));

		this.tag(EntityTypeTags.POWDER_SNOW_WALKABLE_MOBS).twilightforest$addAll(List.of(
			TFEntities.PENGUIN.unwrapKey().orElseThrow(),
			TFEntities.STABLE_ICE_CORE.unwrapKey().orElseThrow(),
			TFEntities.UNSTABLE_ICE_CORE.unwrapKey().orElseThrow(),
			TFEntities.SNOW_GUARDIAN.unwrapKey().orElseThrow(),
			TFEntities.ICE_CRYSTAL.unwrapKey().orElseThrow(),
			TFEntities.RAVEN.unwrapKey().orElseThrow(),
			TFEntities.SQUIRREL.unwrapKey().orElseThrow(),
			TFEntities.DWARF_RABBIT.unwrapKey().orElseThrow(),
			TFEntities.TINY_BIRD.unwrapKey().orElseThrow(),
			TFEntities.KOBOLD.unwrapKey().orElseThrow(),
			TFEntities.DEATH_TOME.unwrapKey().orElseThrow(),
			TFEntities.MOSQUITO_SWARM.unwrapKey().orElseThrow(),
			TFEntities.TOWERWOOD_BORER.unwrapKey().orElseThrow()
		));

		this.tag(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES).twilightforest$addAll(List.of(
			TFEntities.PENGUIN.unwrapKey().orElseThrow(),
			TFEntities.STABLE_ICE_CORE.unwrapKey().orElseThrow(),
			TFEntities.UNSTABLE_ICE_CORE.unwrapKey().orElseThrow(),
			TFEntities.SNOW_GUARDIAN.unwrapKey().orElseThrow(),
			TFEntities.ICE_CRYSTAL.unwrapKey().orElseThrow(),
			TFEntities.WRAITH.unwrapKey().orElseThrow(),
			TFEntities.KNIGHT_PHANTOM.unwrapKey().orElseThrow(),
			TFEntities.WINTER_WOLF.unwrapKey().orElseThrow(),
			TFEntities.YETI.unwrapKey().orElseThrow()
		)).addTag(TFEntityTypeTags.BOSSES);

		this.tag(EntityTypeTags.FREEZE_HURTS_EXTRA_TYPES).twilightforest$add(TFEntities.FIRE_BEETLE.unwrapKey().orElseThrow());
		this.tag(EntityTypeTags.CAN_BREATHE_UNDER_WATER).addTag(TFEntityTypeTags.BOSSES);
		this.tag(EntityTypeTags.FROG_FOOD).twilightforest$add(TFEntities.MAZE_SLIME.unwrapKey().orElseThrow());
		this.tag(EntityTypeTags.FALL_DAMAGE_IMMUNE).twilightforest$addAll(List.of(
			TFEntities.NAGA.unwrapKey().orElseThrow(),
			TFEntities.SQUIRREL.unwrapKey().orElseThrow(),
			TFEntities.WRAITH.unwrapKey().orElseThrow(),
			TFEntities.CARMINITE_GOLEM.unwrapKey().orElseThrow(),
			TFEntities.DEATH_TOME.unwrapKey().orElseThrow(),
			TFEntities.UR_GHAST.unwrapKey().orElseThrow(),
			TFEntities.CARMINITE_GHASTLING.unwrapKey().orElseThrow(),
			TFEntities.KNIGHT_PHANTOM.unwrapKey().orElseThrow(),
			TFEntities.SNOW_QUEEN.unwrapKey().orElseThrow(),
			TFEntities.PENGUIN.unwrapKey().orElseThrow(),
			TFEntities.RAVEN.unwrapKey().orElseThrow(),
			TFEntities.SNOW_GUARDIAN.unwrapKey().orElseThrow(),
			TFEntities.STABLE_ICE_CORE.unwrapKey().orElseThrow(),
			TFEntities.MOSQUITO_SWARM.unwrapKey().orElseThrow(),
			TFEntities.UNSTABLE_ICE_CORE.unwrapKey().orElseThrow(),
			TFEntities.ICE_CRYSTAL.unwrapKey().orElseThrow(),
			TFEntities.CARMINITE_GHASTGUARD.unwrapKey().orElseThrow(),
			TFEntities.TINY_BIRD.unwrapKey().orElseThrow()));

		this.tag(EntityTypeTags.NON_CONTROLLING_RIDER).twilightforest$add(TFEntities.MAZE_SLIME.unwrapKey().orElseThrow());
		this.tag(EntityTypeTags.ARTHROPOD).twilightforest$addAll(List.of(
			TFEntities.CARMINITE_BROODLING.unwrapKey().orElseThrow(),
			TFEntities.FIRE_BEETLE.unwrapKey().orElseThrow(),
			TFEntities.HEDGE_SPIDER.unwrapKey().orElseThrow(),
			TFEntities.HELMET_CRAB.unwrapKey().orElseThrow(),
			TFEntities.KING_SPIDER.unwrapKey().orElseThrow(),
			TFEntities.PINCH_BEETLE.unwrapKey().orElseThrow(),
			TFEntities.SLIME_BEETLE.unwrapKey().orElseThrow(),
			TFEntities.SWARM_SPIDER.unwrapKey().orElseThrow(),
			TFEntities.TOWERWOOD_BORER.unwrapKey().orElseThrow(),
			TFEntities.MOSQUITO_SWARM.unwrapKey().orElseThrow()
		));

		this.tag(EntityTypeTags.REDIRECTABLE_PROJECTILE).twilightforest$addAll(List.of(TFEntities.HYDRA_MORTAR.unwrapKey().orElseThrow(), TFEntities.LICH_BOLT.unwrapKey().orElseThrow()));
		this.tag(EntityTypeTags.IMMUNE_TO_INFESTED).twilightforest$add(TFEntities.TOWERWOOD_BORER.unwrapKey().orElseThrow());
		this.tag(EntityTypeTags.IMMUNE_TO_OOZING).twilightforest$add(TFEntities.MAZE_SLIME.unwrapKey().orElseThrow());
		this.tag(EntityTypeTags.BOAT).twilightforest$addAll(List.of(
			TFEntities.TWILIGHT_OAK_BOAT.unwrapKey().orElseThrow(),
			TFEntities.CANOPY_BOAT.unwrapKey().orElseThrow(),
			TFEntities.MANGROVE_BOAT.unwrapKey().orElseThrow(),
			TFEntities.DARK_BOAT.unwrapKey().orElseThrow(),
			TFEntities.TIME_BOAT.unwrapKey().orElseThrow(),
			TFEntities.TRANSFORMATION_BOAT.unwrapKey().orElseThrow(),
			TFEntities.MINING_BOAT.unwrapKey().orElseThrow(),
			TFEntities.SORTING_BOAT.unwrapKey().orElseThrow()));

		this.tag(EntityTypeTags.FOLLOWABLE_FRIENDLY_MOBS).twilightforest$addAll(List.of(
			TFEntities.DEER.unwrapKey().orElseThrow(),
			TFEntities.TINY_BIRD.unwrapKey().orElseThrow(),
			TFEntities.RAVEN.unwrapKey().orElseThrow(),
			TFEntities.BOAR.unwrapKey().orElseThrow(),
			TFEntities.BIGHORN_SHEEP.unwrapKey().orElseThrow(),
			TFEntities.DWARF_RABBIT.unwrapKey().orElseThrow(),
			TFEntities.PENGUIN.unwrapKey().orElseThrow(),
			TFEntities.SQUIRREL.unwrapKey().orElseThrow()
		));

		this.tag(EntityTypeTags.CANNOT_BE_PUSHED_ONTO_BOATS).twilightforest$addAll(List.of(
			TFEntities.ADHERENT.unwrapKey().orElseThrow(),
			TFEntities.CARMINITE_GHASTLING.unwrapKey().orElseThrow(),
			TFEntities.CARMINITE_GHASTGUARD.unwrapKey().orElseThrow(),
			TFEntities.DEATH_TOME.unwrapKey().orElseThrow(),
			TFEntities.MOSQUITO_SWARM.unwrapKey().orElseThrow(),
			TFEntities.QUEST_RAM.unwrapKey().orElseThrow(),
			TFEntities.RISING_ZOMBIE.unwrapKey().orElseThrow(),
			TFEntities.SNOW_GUARDIAN.unwrapKey().orElseThrow(),
			TFEntities.WRAITH.unwrapKey().orElseThrow()
		)).addTag(TFEntityTypeTags.BOSSES);

		this.tag(TFEntityTypeTags.BOSSES).twilightforest$addAll(List.of(
			TFEntities.NAGA.unwrapKey().orElseThrow(),
			TFEntities.LICH.unwrapKey().orElseThrow(),
			TFEntities.MINOSHROOM.unwrapKey().orElseThrow(),
			TFEntities.HYDRA.unwrapKey().orElseThrow(),
			TFEntities.KNIGHT_PHANTOM.unwrapKey().orElseThrow(),
			TFEntities.UR_GHAST.unwrapKey().orElseThrow(),
			TFEntities.ALPHA_YETI.unwrapKey().orElseThrow(),
			TFEntities.SNOW_QUEEN.unwrapKey().orElseThrow(),
			TFEntities.PLATEAU_BOSS.unwrapKey().orElseThrow()
		));

		this.tag(TFEntityTypeTags.LICH_POPPABLES)
			.addTag(EntityTypeTags.SKELETONS)
			.twilightforest$addAll(List.of(EntityTypes.ZOMBIE.builtInRegistryHolder().unwrapKey().orElseThrow(), EntityTypes.ENDERMAN.builtInRegistryHolder().unwrapKey().orElseThrow(), EntityTypes.SPIDER.builtInRegistryHolder().unwrapKey().orElseThrow(), EntityTypes.CREEPER.builtInRegistryHolder().unwrapKey().orElseThrow(), TFEntities.SWARM_SPIDER.unwrapKey().orElseThrow()))
			.removeTag(ConventionalEntityTypeTags.BOSSES);

		this.tag(TFEntityTypeTags.LIFEDRAIN_DROPS_NO_FLESH).addTag(EntityTypeTags.SKELETONS).addTag(EntityTypeTags.FROG_FOOD).twilightforest$addAll(List.of(
			EntityTypes.BLAZE.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.BREEZE.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.IRON_GOLEM.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.PHANTOM.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.SHULKER.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.SKELETON_HORSE.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.SNOW_GOLEM.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.VEX.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.WITHER.builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFEntities.CARMINITE_GOLEM.unwrapKey().orElseThrow(),
			TFEntities.DEATH_TOME.unwrapKey().orElseThrow(),
			TFEntities.ICE_CRYSTAL.unwrapKey().orElseThrow(),
			TFEntities.KNIGHT_PHANTOM.unwrapKey().orElseThrow(),
			TFEntities.LICH.unwrapKey().orElseThrow(),
			TFEntities.MOSQUITO_SWARM.unwrapKey().orElseThrow(),
			TFEntities.SNOW_GUARDIAN.unwrapKey().orElseThrow(),
			TFEntities.STABLE_ICE_CORE.unwrapKey().orElseThrow(),
			TFEntities.UNSTABLE_ICE_CORE.unwrapKey().orElseThrow(),
			TFEntities.WRAITH.unwrapKey().orElseThrow()));

		// These entities forcefully take players from the entity they're riding
		this.tag(TFEntityTypeTags.RIDES_OBSTRUCT_SNATCHING).twilightforest$addAll(List.of(TFEntities.PINCH_BEETLE.unwrapKey().orElseThrow(), TFEntities.YETI.unwrapKey().orElseThrow(), TFEntities.ALPHA_YETI.unwrapKey().orElseThrow()));
		this.tag(TFEntityTypeTags.DONT_KILL_BUGS).twilightforest$add(TFEntities.MOONWORM_SHOT.unwrapKey().orElseThrow());
		this.tag(TFEntityTypeTags.SORTABLE_ENTITIES).addAll(List.of(
			EntityTypes.CHEST_MINECART.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.HOPPER_MINECART.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.LLAMA.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.TRADER_LLAMA.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.DONKEY.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.MULE.builtInRegistryHolder().unwrapKey().orElseThrow()));

		this.tag(TFEntityTypeTags.MULTIPLAYER_INCLUSIVE_ENTITIES).twilightforest$addAll(List.of(
			TFEntities.NAGA.unwrapKey().orElseThrow(),
			TFEntities.LICH.unwrapKey().orElseThrow(),
			TFEntities.MINOSHROOM.unwrapKey().orElseThrow(),
			TFEntities.HYDRA.unwrapKey().orElseThrow(),
			TFEntities.UR_GHAST.unwrapKey().orElseThrow(),
			TFEntities.ALPHA_YETI.unwrapKey().orElseThrow(),
			TFEntities.SNOW_QUEEN.unwrapKey().orElseThrow(),
			TFEntities.PLATEAU_BOSS.unwrapKey().orElseThrow()
		));

		this.tag(ConventionalEntityTypeTags.BOSSES).addTag(TFEntityTypeTags.BOSSES);
		this.tag(TFEntityTypeTags.LICH_DEFLECTS_PHASE_2).twilightforest$addAll(List.of(TFEntities.WAND_BOLT.unwrapKey().orElseThrow(), TFEntities.LICH_BOLT.unwrapKey().orElseThrow(), TFEntities.LICH_BOMB.unwrapKey().orElseThrow()));

		this.tag(TFEntityTypeTags.HEDGE_DAMAGE_IMMUNE).twilightforest$addAll(List.of(
			EntityTypes.SPIDER.builtInRegistryHolder().unwrapKey().orElseThrow(),
			EntityTypes.CAVE_SPIDER.builtInRegistryHolder().unwrapKey().orElseThrow(),
			TFEntities.HEDGE_SPIDER.unwrapKey().orElseThrow(),
			TFEntities.SWARM_SPIDER.unwrapKey().orElseThrow(),
			TFEntities.KING_SPIDER.unwrapKey().orElseThrow(),
			TFEntities.CARMINITE_BROODLING.unwrapKey().orElseThrow(),
			EntityTypes.ITEM.builtInRegistryHolder().unwrapKey().orElseThrow()
		));

		this.tag(TFEntityTypeTags.PROGRESSION_LOCK_VULNERABLE).twilightforest$add(TFEntities.KOBOLD.unwrapKey().orElseThrow());
	}


	@Override
	public String getName() {
		return "Twilight Forest Entity Tags";
	}
}
