package twilightforest;

import com.google.common.collect.Maps;
import com.google.common.reflect.Reflection;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.registry.LandPathNodeTypesRegistry;
import net.fabricmc.fabric.api.transfer.v1.item.InventoryStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.entity.animal.Parrot;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.pathfinder.PathType;
import net.neoforged.neoforge.common.NeoForge;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import twilightforest.block.FireJetBlock;
import twilightforest.block.entity.TFChestBlockEntity;
import twilightforest.command.TFCommand;
import twilightforest.config.ConfigSetup;
import twilightforest.data.custom.stalactites.entry.Stalactite;
import twilightforest.data.tags.ItemTagGenerator;
import twilightforest.dispenser.TFDispenserBehaviors;
import twilightforest.entity.MagicPaintingVariant;
import twilightforest.entity.passive.DwarfRabbitVariant;
import twilightforest.entity.passive.TinyBirdVariant;
import twilightforest.enums.FireJetVariant;
import twilightforest.fabric.common.PayloadContext;
import twilightforest.init.*;
import twilightforest.init.custom.*;
import twilightforest.loot.modifiers.GiantToolGroupingModifier;
import twilightforest.network.*;
import twilightforest.util.Restriction;
import twilightforest.util.WoodPalette;
import twilightforest.world.components.BiomeGrassColors;
import twilightforest.world.components.biomesources.TFBiomeProvider;
import twilightforest.world.components.layer.BiomeDensitySource;
import twilightforest.world.components.structures.StructureSpeleothemConfig;

import java.util.Locale;

public final class TwilightForestMod {

	public static final String ID = "twilightforest";

	private static final String MODEL_DIR = "textures/entity/";
	private static final String GUI_DIR = "textures/gui/";
	private static final String ENVIRO_DIR = "textures/environment/";
	private static final String ARMOR_DIR = "textures/models/armor";

	public static final GameRules.Key<GameRules.BooleanValue> ENFORCED_PROGRESSION_RULE = GameRuleRegistry.register(
		"tfEnforcedProgression",
		GameRules.Category.UPDATES, // Putting it in UPDATES since other world stuff is here
		GameRuleFactory.createBooleanRule(
			true,
			(server, enforced) -> {
				EnforceProgressionStatusPacket packet = new EnforceProgressionStatusPacket(enforced.get());
				for (ServerPlayer serverPlayer : PlayerLookup.all(server))
					ServerPlayNetworking.send(serverPlayer, packet); //sends a packet to every player online when this changes so weather effects update accordingly
			})
	);

	public static final Logger LOGGER = LogManager.getLogger(ID);

	private static final Rarity rarity = Rarity.create("TWILIGHT", prefix("twilight"), ChatFormatting.DARK_GREEN);
	public static final DamageEffects PINCH = DamageEffects.create("TWILIGHTFOREST_PINCH", "pinch", TFSounds.PINCH_BEETLE_ATTACK);

	public TwilightForestMod() {
		Reflection.initialize(ConfigSetup.class);

		registerCommands();
		Stalactite.reloadStalactites();

		TFItems.ITEMS.register();
		TFStats.STATS.register();
		TFLoot.NUMBERS.register();
		TFBlocks.BLOCKS.register();
		TFPOITypes.register();
		TFSounds.SOUNDS.register();
		TFLoot.FUNCTIONS.register();
		TFLoot.CONDITIONS.register();
		TFEntities.ENTITIES.register();
		TFFeatures.FEATURES.register();
		TFCreativeTabs.TABS.register();
		TFLoot.register();
		TFEntities.SPAWN_EGGS.register();
		TFMenuTypes.CONTAINERS.register();
		TFRecipes.RECIPE_TYPES.register();
		TFAdvancements.TRIGGERS.register();
		TFMobEffects.MOB_EFFECTS.register();
		Enforcements.ENFORCEMENTS.register();
		TFCaveCarvers.CARVER_TYPES.register();
		TFEnchantments.ENCHANTMENTS.register();
		TFDataComponents.COMPONENTS.register();
		TFRecipes.RECIPE_SERIALIZERS.register();
		TFParticleType.PARTICLE_TYPES.register();
		TFBlockEntities.BLOCK_ENTITIES.register();
		TFLootModifiers.LOOT_MODIFIERS.register(bus);
		TFArmorMaterials.ARMOR_MATERIALS.register();
		TFStructureTypes.STRUCTURE_TYPES.register();
		TFFeatureModifiers.TRUNK_PLACERS.register();
		BiomeLayerTypes.BIOME_LAYER_TYPES.register();
		TFDataAttachments.register();
		TFDataSerializers.register();
		TFFeatureModifiers.FOLIAGE_PLACERS.register();
		TFFeatureModifiers.TREE_DECORATORS.register();
		TFFeatureModifiers.PLACEMENT_MODIFIERS.register();
		TFDensityFunctions.DENSITY_FUNCTION_TYPES.register();
		TFStructureProcessors.STRUCTURE_PROCESSORS.register();
		TFStructurePieceTypes.STRUCTURE_PIECE_TYPES.register();
		ChunkBlanketProcessors.CHUNK_BLANKETING_TYPES.register();
		TFStructurePlacementTypes.STRUCTURE_PLACEMENT_TYPES.register();

		init();
		setupPackets();
		Registry.register(BuiltInRegistries.BIOME_SOURCE, TwilightForestMod.prefix("twilight_biomes"), TFBiomeProvider.TF_CODEC);
		TFRegistries.init();
		setRegistriesForDatapack();
		registerGenericItemHandlers();

		NeoForge.EVENT_BUS.addListener(ConfigSetup::syncUncraftingConfig);

		BiomeGrassColors.init();
	}

	private void registerLandPathNodeTypes() {
		LandPathNodeTypesRegistry.register(TFBlocks.BROWN_THORNS.get(), (state, neighbor) -> PathType.DAMAGE_OTHER);
		LandPathNodeTypesRegistry.register(TFBlocks.GREEN_THORNS.get(), (state, neighbor) -> PathType.DAMAGE_OTHER);
		LandPathNodeTypesRegistry.register(TFBlocks.BURNT_THORNS.get(), (state, neighbor) -> null);
		LandPathNodeTypesRegistry.register(TFBlocks.HEDGE.get(), (state, neighbor) -> null);
		LandPathNodeTypesRegistry.register(TFBlocks.KNIGHTMETAL_BLOCK.get(), (state, neighbor) -> PathType.DAMAGE_OTHER);
		LandPathNodeTypesRegistry.register(TFBlocks.FIRE_JET.get(), (state, neighbor) -> state.getValue(FireJetBlock.STATE) == FireJetVariant.IDLE ? null : PathType.DAMAGE_FIRE);
		LandPathNodeTypesRegistry.register(TFBlocks.ENCASED_FIRE_JET.get(), (state, neighbor) -> state.getValue(FireJetBlock.STATE) == FireJetVariant.IDLE ? null : PathType.DAMAGE_FIRE);
		LandPathNodeTypesRegistry.register(TFBlocks.OAK_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.SPRUCE_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.BIRCH_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.JUNGLE_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.ACACIA_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.DARK_OAK_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.CRIMSON_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.WARPED_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.VANGROVE_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.BAMBOO_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.CHERRY_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.TWILIGHT_OAK_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.CANOPY_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.MANGROVE_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.DARK_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.TIME_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.TRANSFORMATION_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.MINING_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
		LandPathNodeTypesRegistry.register(TFBlocks.SORTING_BANISTER.get(), (state, neighbor) -> PathType.BLOCKED);
	}

	private void registerFlammableBlocks() {
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TOWERWOOD.get(), 0, 1);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.ENCASED_TOWERWOOD.get(), 0, 1);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CRACKED_TOWERWOOD.get(), 0, 1);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MOSSY_TOWERWOOD.get(), 0, 1);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.INFESTED_TOWERWOOD.get(), 0, 1);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TWILIGHT_OAK_LEAVES.get(), 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CANOPY_LEAVES.get(), 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MANGROVE_LEAVES.get(), 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.RAINBOW_OAK_LEAVES.get(), 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TIME_LEAVES.get(), 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TRANSFORMATION_LEAVES.get(), 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MINING_LEAVES.get(), 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.SORTING_LEAVES.get(), 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.THORN_LEAVES.get(), 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.BEANSTALK_LEAVES.get(), 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.FALLEN_LEAVES.get(), 60, 100);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.FIDDLEHEAD.get(), 60, 100);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MAYAPPLE.get(), 60, 100);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MOSS_PATCH.get(), 60, 100);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CLOVER_PATCH.get(), 60, 100);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.ROOT_STRAND.get(), 60, 100);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TORCHBERRY_PLANT.get(), 60, 100);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HEDGE.get(), 0, 0);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HARDENED_DARK_LEAVES.get(), 0, 1);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.DARK_LEAVES.get(), 0, 1);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CHISELED_CANOPY_BOOKSHELF.get(), 30, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CANOPY_BOOKSHELF.get(), 30, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CINDER_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TWILIGHT_OAK_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CANOPY_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MANGROVE_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.DARK_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TIME_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TRANSFORMATION_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MINING_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.SORTING_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_CANOPY_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_MANGROVE_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_DARK_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_TIME_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_TRANSFORMATION_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_MINING_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_SORTING_LOG.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TWILIGHT_OAK_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CANOPY_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MANGROVE_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.DARK_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TIME_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TRANSFORMATION_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MINING_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.SORTING_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_TWILIGHT_OAK_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_CANOPY_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_MANGROVE_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_DARK_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_TIME_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_TRANSFORMATION_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_MINING_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.STRIPPED_SORTING_WOOD.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_CANOPY_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_MANGROVE_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_DARK_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_TIME_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_TRANSFORMATION_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_MINING_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_SORTING_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_OAK_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_SPRUCE_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_BIRCH_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_JUNGLE_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_ACACIA_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_DARK_OAK_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_CRIMSON_STEM_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_WARPED_STEM_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_VANGROVE_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_CHERRY_LOG_HORIZONTAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_CANOPY_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_MANGROVE_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_DARK_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_TIME_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_TRANSFORMATION_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_MINING_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_SORTING_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_OAK_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_SPRUCE_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_BIRCH_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_JUNGLE_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_ACACIA_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_DARK_OAK_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_CRIMSON_STEM_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_WARPED_STEM_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_VANGROVE_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_CHERRY_LOG_VERTICAL.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_CANOPY_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_MANGROVE_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_DARK_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_TIME_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_TRANSFORMATION_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_MINING_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_SORTING_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_OAK_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_SPRUCE_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_BIRCH_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_JUNGLE_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_ACACIA_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_DARK_OAK_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_CRIMSON_STEM_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_WARPED_STEM_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_VANGROVE_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.HOLLOW_CHERRY_LOG_CLIMBABLE.get(), 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.OAK_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.SPRUCE_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.BIRCH_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.JUNGLE_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.ACACIA_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.DARK_OAK_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CRIMSON_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.WARPED_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.VANGROVE_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.BAMBOO_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CHERRY_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TWILIGHT_OAK_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.CANOPY_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MANGROVE_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.DARK_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TIME_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.TRANSFORMATION_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.MINING_BANISTER.get(), 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(TFBlocks.SORTING_BANISTER.get(), 5, 20);
	}

	private void registerCompostables() {
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.FALLEN_LEAVES.asItem(), 0.0F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.CANOPY_LEAVES.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.CLOVER_PATCH.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.DARK_LEAVES.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.FIDDLEHEAD.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.HEDGE.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.MANGROVE_LEAVES.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.MAYAPPLE.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.MINING_LEAVES.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.TWILIGHT_OAK_LEAVES.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.RAINBOW_OAK_LEAVES.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.ROOT_STRAND.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.SORTING_LEAVES.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.THORN_LEAVES.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.TIME_LEAVES.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.TRANSFORMATION_LEAVES.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.TWILIGHT_OAK_SAPLING.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.CANOPY_SAPLING.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.MANGROVE_SAPLING.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.DARKWOOD_SAPLING.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.RAINBOW_OAK_SAPLING.asItem(), 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFItems.TORCHBERRIES, 0.3F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.BEANSTALK_LEAVES.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.MOSS_PATCH.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.ROOT_BLOCK.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.THORN_ROSE.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.TROLLVIDR.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.HOLLOW_OAK_SAPLING.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.TIME_SAPLING.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.TRANSFORMATION_SAPLING.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.MINING_SAPLING.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.SORTING_SAPLING.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.TORCHBERRY_PLANT.asItem(), 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFItems.LIVEROOT, 0.5F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.HUGE_MUSHGLOOM_STEM.asItem(), 0.65F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.HUGE_WATER_LILY.asItem(), 0.65F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.LIVEROOT_BLOCK.asItem(), 0.65F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.MUSHGLOOM.asItem(), 0.65F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.UBEROUS_SOIL.asItem(), 0.65F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.HUGE_STALK.asItem(), 0.65F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.UNRIPE_TROLLBER.asItem(), 0.65F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.TROLLBER.asItem(), 0.65F);
		CompostingChanceRegistry.INSTANCE.add(TFItems.MAZE_WAFER, 0.65F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.HUGE_LILY_PAD.asItem(), 0.85F);
		CompostingChanceRegistry.INSTANCE.add(TFBlocks.HUGE_MUSHGLOOM.asItem(), 0.85F);
		CompostingChanceRegistry.INSTANCE.add(TFItems.EXPERIMENT_115, 0.85F);
		CompostingChanceRegistry.INSTANCE.add(TFItems.MAGIC_BEANS, 0.85F);
	}

	private void registerFuels() {
		FuelRegistry.INSTANCE.add(ItemTagGenerator.BANISTERS, 300);
	}

	private void registerParrotImitations() {
		Parrot.MOB_SOUND_MAP.put(TFEntities.ALPHA_YETI.get(), TFSounds.ALPHA_YETI_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.BLOCKCHAIN_GOBLIN.get(), TFSounds.REDCAP_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.CARMINITE_BROODLING.get(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.CARMINITE_GOLEM.get(), TFSounds.CARMINITE_GOLEM_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.FIRE_BEETLE.get(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.CARMINITE_GHASTLING.get(), SoundEvents.PARROT_IMITATE_GHAST);
		Parrot.MOB_SOUND_MAP.put(TFEntities.CARMINITE_GHASTGUARD.get(), SoundEvents.PARROT_IMITATE_GHAST);
		Parrot.MOB_SOUND_MAP.put(TFEntities.HEDGE_SPIDER.get(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.HELMET_CRAB.get(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.HOSTILE_WOLF.get(), TFSounds.HOSTILE_WOLF_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.HYDRA.get(), TFSounds.HYDRA_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.STABLE_ICE_CORE.get(), TFSounds.ICE_CORE_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.KING_SPIDER.get(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.KOBOLD.get(), TFSounds.KOBOLD_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.LICH.get(), SoundEvents.PARROT_IMITATE_BLAZE);
		Parrot.MOB_SOUND_MAP.put(TFEntities.MAZE_SLIME.get(), SoundEvents.PARROT_IMITATE_SLIME);
		Parrot.MOB_SOUND_MAP.put(TFEntities.LICH_MINION.get(), SoundEvents.PARROT_IMITATE_ZOMBIE);
		Parrot.MOB_SOUND_MAP.put(TFEntities.MINOSHROOM.get(), TFSounds.MINOTAUR_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.MINOTAUR.get(), TFSounds.MINOTAUR_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.MIST_WOLF.get(), TFSounds.HOSTILE_WOLF_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.MOSQUITO_SWARM.get(), TFSounds.MOSQUITO_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.NAGA.get(), TFSounds.NAGA_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.KNIGHT_PHANTOM.get(), TFSounds.WRAITH_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.PINCH_BEETLE.get(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.REDCAP.get(), TFSounds.REDCAP_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.REDCAP_SAPPER.get(), TFSounds.REDCAP_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.SKELETON_DRUID.get(), SoundEvents.PARROT_IMITATE_SKELETON);
		Parrot.MOB_SOUND_MAP.put(TFEntities.SLIME_BEETLE.get(), SoundEvents.PARROT_IMITATE_SLIME);
		Parrot.MOB_SOUND_MAP.put(TFEntities.SNOW_GUARDIAN.get(), TFSounds.ICE_CORE_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.SNOW_QUEEN.get(), TFSounds.ICE_CORE_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.SWARM_SPIDER.get(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.TOWERWOOD_BORER.get(), SoundEvents.PARROT_IMITATE_SILVERFISH);
		Parrot.MOB_SOUND_MAP.put(TFEntities.DEATH_TOME.get(), TFSounds.DEATH_TOME_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.UR_GHAST.get(), SoundEvents.PARROT_IMITATE_GHAST);
		Parrot.MOB_SOUND_MAP.put(TFEntities.WINTER_WOLF.get(), TFSounds.HOSTILE_WOLF_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.WRAITH.get(), TFSounds.WRAITH_PARROT.get());
		Parrot.MOB_SOUND_MAP.put(TFEntities.YETI.get(), TFSounds.ALPHA_YETI_PARROT.get());
	}

	private void registerGenericItemHandlers() {
		ItemStorage.SIDED.registerForBlocks(
			(world, pos, state, blockEntity, context) -> world.getBlockEntity(pos) instanceof TFChestBlockEntity tfChestBlock ? InventoryStorage.of(tfChestBlock, null) : null,
			TFBlocks.TWILIGHT_OAK_CHEST.get(),
			TFBlocks.TWILIGHT_OAK_TRAPPED_CHEST.get(),
			TFBlocks.CANOPY_CHEST.get(),
			TFBlocks.CANOPY_TRAPPED_CHEST.get(),
			TFBlocks.MANGROVE_CHEST.get(),
			TFBlocks.MANGROVE_TRAPPED_CHEST.get(),
			TFBlocks.DARK_CHEST.get(),
			TFBlocks.DARK_TRAPPED_CHEST.get(),
			TFBlocks.TIME_CHEST.get(),
			TFBlocks.TIME_TRAPPED_CHEST.get(),
			TFBlocks.TRANSFORMATION_CHEST.get(),
			TFBlocks.TRANSFORMATION_TRAPPED_CHEST.get(),
			TFBlocks.MINING_CHEST.get(),
			TFBlocks.MINING_TRAPPED_CHEST.get(),
			TFBlocks.SORTING_CHEST.get(),
			TFBlocks.SORTING_TRAPPED_CHEST.get()
		);
	}

	public void setRegistriesForDatapack() {
		DynamicRegistries.register(TFRegistries.Keys.WOOD_PALETTES, WoodPalette.CODEC);
		DynamicRegistries.register(TFRegistries.Keys.BIOME_STACK, BiomeLayerStack.DISPATCH_CODEC);
		DynamicRegistries.register(TFRegistries.Keys.BIOME_TERRAIN_DATA, BiomeDensitySource.CODEC);
		DynamicRegistries.registerSynced(TFRegistries.Keys.RESTRICTIONS, Restriction.CODEC, Restriction.CODEC);
		DynamicRegistries.registerSynced(TFRegistries.Keys.MAGIC_PAINTINGS, MagicPaintingVariant.CODEC, MagicPaintingVariant.CODEC);
		DynamicRegistries.register(TFRegistries.Keys.STRUCTURE_SPELEOTHEM_SETTINGS, StructureSpeleothemConfig.CODEC);
		DynamicRegistries.register(TFRegistries.Keys.CHUNK_BLANKET_PROCESSORS, ChunkBlanketProcessors.DISPATCH_CODEC);
		DynamicRegistries.registerSynced(TFRegistries.Keys.DWARF_RABBIT_VARIANT, DwarfRabbitVariant.DIRECT_CODEC, DwarfRabbitVariant.DIRECT_CODEC);
		DynamicRegistries.registerSynced(TFRegistries.Keys.TINY_BIRD_VARIANT, TinyBirdVariant.DIRECT_CODEC, TinyBirdVariant.DIRECT_CODEC);
	}

	public void setupPackets() {
		PayloadTypeRegistry.playS2C().register(AreaProtectionPacket.TYPE, AreaProtectionPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(CreateMovingCicadaSoundPacket.TYPE, CreateMovingCicadaSoundPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(EnforceProgressionStatusPacket.TYPE, EnforceProgressionStatusPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(MagicMapPacket.TYPE, MagicMapPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(MazeMapPacket.TYPE, MazeMapPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(MissingAdvancementToastPacket.TYPE, MissingAdvancementToastPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(MovePlayerPacket.TYPE, MovePlayerPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(ParticlePacket.TYPE, ParticlePacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(SpawnCharmPacket.TYPE, SpawnCharmPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(SpawnFallenLeafFromPacket.TYPE, SpawnFallenLeafFromPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(StructureProtectionPacket.TYPE, StructureProtectionPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(SyncUncraftingTableConfigPacket.TYPE, SyncUncraftingTableConfigPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(UpdateFeatherFanFallPacket.TYPE, UpdateFeatherFanFallPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(UpdateShieldPacket.TYPE, UpdateShieldPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(UpdateTFMultipartPacket.TYPE, UpdateTFMultipartPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(UpdateThrownPacket.TYPE, UpdateThrownPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(LifedrainParticlePacket.TYPE, LifedrainParticlePacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(UpdateDeathTimePacket.TYPE, UpdateDeathTimePacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(TFBossBarPacket.AddTFBossBarPacket.TYPE, TFBossBarPacket.AddTFBossBarPacket.STREAM_CODEC);
		PayloadTypeRegistry.playS2C().register(TFBossBarPacket.UpdateTFBossBarStylePacket.TYPE, TFBossBarPacket.UpdateTFBossBarStylePacket.STREAM_CODEC);
		PayloadTypeRegistry.playC2S().register(UncraftingGuiPacket.TYPE, UncraftingGuiPacket.STREAM_CODEC);
		PayloadTypeRegistry.playC2S().register(WipeOreMeterPacket.TYPE, WipeOreMeterPacket.STREAM_CODEC);
		ServerPlayNetworking.registerGlobalReceiver(UncraftingGuiPacket.TYPE, (payload, context) -> UncraftingGuiPacket.handle(payload, PayloadContext.ofServer(context)));
		ServerPlayNetworking.registerGlobalReceiver(WipeOreMeterPacket.TYPE, (payload, context) -> WipeOreMeterPacket.handle(payload, PayloadContext.ofServer(context)));
	}

	public void init() {
		TFDispenserBehaviors.init();
		TFStats.init();

		CauldronInteraction.WATER.map().put(TFItems.ARCTIC_HELMET.get(), CauldronInteraction.DYED_ITEM);
		CauldronInteraction.WATER.map().put(TFItems.ARCTIC_CHESTPLATE.get(), CauldronInteraction.DYED_ITEM);
		CauldronInteraction.WATER.map().put(TFItems.ARCTIC_LEGGINGS.get(), CauldronInteraction.DYED_ITEM);
		CauldronInteraction.WATER.map().put(TFItems.ARCTIC_BOOTS.get(), CauldronInteraction.DYED_ITEM);

		AxeItem.STRIPPABLES = Maps.newHashMap(AxeItem.STRIPPABLES);
		AxeItem.STRIPPABLES.put(TFBlocks.TWILIGHT_OAK_LOG.get(), TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.get());
		AxeItem.STRIPPABLES.put(TFBlocks.CANOPY_LOG.get(), TFBlocks.STRIPPED_CANOPY_LOG.get());
		AxeItem.STRIPPABLES.put(TFBlocks.MANGROVE_LOG.get(), TFBlocks.STRIPPED_MANGROVE_LOG.get());
		AxeItem.STRIPPABLES.put(TFBlocks.DARK_LOG.get(), TFBlocks.STRIPPED_DARK_LOG.get());
		AxeItem.STRIPPABLES.put(TFBlocks.TIME_LOG.get(), TFBlocks.STRIPPED_TIME_LOG.get());
		AxeItem.STRIPPABLES.put(TFBlocks.TRANSFORMATION_LOG.get(), TFBlocks.STRIPPED_TRANSFORMATION_LOG.get());
		AxeItem.STRIPPABLES.put(TFBlocks.MINING_LOG.get(), TFBlocks.STRIPPED_MINING_LOG.get());
		AxeItem.STRIPPABLES.put(TFBlocks.SORTING_LOG.get(), TFBlocks.STRIPPED_SORTING_LOG.get());

		AxeItem.STRIPPABLES.put(TFBlocks.TWILIGHT_OAK_WOOD.get(), TFBlocks.STRIPPED_TWILIGHT_OAK_WOOD.get());
		AxeItem.STRIPPABLES.put(TFBlocks.CANOPY_WOOD.get(), TFBlocks.STRIPPED_CANOPY_WOOD.get());
		AxeItem.STRIPPABLES.put(TFBlocks.MANGROVE_WOOD.get(), TFBlocks.STRIPPED_MANGROVE_WOOD.get());
		AxeItem.STRIPPABLES.put(TFBlocks.DARK_WOOD.get(), TFBlocks.STRIPPED_DARK_WOOD.get());
		AxeItem.STRIPPABLES.put(TFBlocks.TIME_WOOD.get(), TFBlocks.STRIPPED_TIME_WOOD.get());
		AxeItem.STRIPPABLES.put(TFBlocks.TRANSFORMATION_WOOD.get(), TFBlocks.STRIPPED_TRANSFORMATION_WOOD.get());
		AxeItem.STRIPPABLES.put(TFBlocks.MINING_WOOD.get(), TFBlocks.STRIPPED_MINING_WOOD.get());
		AxeItem.STRIPPABLES.put(TFBlocks.SORTING_WOOD.get(), TFBlocks.STRIPPED_SORTING_WOOD.get());

		FireBlock fireblock = (FireBlock) Blocks.FIRE;
		fireblock.setFlammable(TFBlocks.ROOT_BLOCK.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.ARCTIC_FUR_BLOCK.get(), 20, 20);
		fireblock.setFlammable(TFBlocks.LIVEROOT_BLOCK.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.CHISELED_CANOPY_BOOKSHELF.get(), 30, 20);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_WOOD.get(), 5, 5);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_PLANKS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_SLAB.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_STAIRS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_FENCE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_GATE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_WOOD.get(), 5, 5);
		fireblock.setFlammable(TFBlocks.CANOPY_PLANKS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_SLAB.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_STAIRS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_FENCE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_GATE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_BOOKSHELF.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_WOOD.get(), 5, 5);
		fireblock.setFlammable(TFBlocks.MANGROVE_PLANKS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_SLAB.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_STAIRS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_FENCE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_GATE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_ROOT.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.DARK_WOOD.get(), 5, 5);
		fireblock.setFlammable(TFBlocks.DARK_PLANKS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.DARK_SLAB.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.DARK_STAIRS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.DARK_FENCE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.DARK_GATE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TIME_WOOD.get(), 5, 5);
		fireblock.setFlammable(TFBlocks.TIME_PLANKS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TIME_SLAB.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TIME_STAIRS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TIME_FENCE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TIME_GATE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_WOOD.get(), 5, 5);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_PLANKS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_SLAB.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_STAIRS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_FENCE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_GATE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MINING_WOOD.get(), 5, 5);
		fireblock.setFlammable(TFBlocks.MINING_PLANKS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MINING_SLAB.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MINING_STAIRS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MINING_FENCE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.MINING_GATE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.SORTING_WOOD.get(), 5, 5);
		fireblock.setFlammable(TFBlocks.SORTING_PLANKS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.SORTING_SLAB.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.SORTING_STAIRS.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.SORTING_FENCE.get(), 5, 20);
		fireblock.setFlammable(TFBlocks.SORTING_GATE.get(), 5, 20);

		GiantToolGroupingModifier.CONVERSIONS.put(Blocks.COBBLESTONE, TFBlocks.GIANT_COBBLESTONE.get().asItem());
		GiantToolGroupingModifier.CONVERSIONS.put(Blocks.OAK_LOG, TFBlocks.GIANT_LOG.get().asItem());
		GiantToolGroupingModifier.CONVERSIONS.put(Blocks.OAK_LEAVES, TFBlocks.GIANT_LEAVES.get().asItem());
		GiantToolGroupingModifier.CONVERSIONS.put(Blocks.OBSIDIAN, TFBlocks.GIANT_OBSIDIAN.get().asItem());
	}

	public void registerCommands() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> TFCommand.register(dispatcher));
	}

	public static ResourceLocation prefix(String name) {
		return new ResourceLocation(ID, name.toLowerCase(Locale.ROOT));
	}

	public static ResourceLocation getModelTexture(String name) {
		return new ResourceLocation(ID, MODEL_DIR + name);
	}

	public static ResourceLocation getGuiTexture(String name) {
		return new ResourceLocation(ID, GUI_DIR + name);
	}

	public static ResourceLocation getEnvTexture(String name) {
		return new ResourceLocation(ID, ENVIRO_DIR + name);
	}

	public static ResourceLocation getArmorTexture(String name) {
		return new ResourceLocation(ID, ARMOR_DIR + name);
	}

	public static Rarity getRarity() {
		return rarity;
	}
}
