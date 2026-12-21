package twilightforest;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.fabricmc.fabric.api.registry.LandPathTypeRegistry;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.parrot.Parrot;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.pathfinder.PathType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tamaized.beanification.connector.fabric.FabricBeanContextConnector;
import twilightforest.block.ChiseledCanopyShelfBlock;
import twilightforest.block.FireJetBlock;
import twilightforest.block.OminousCandleBlock;
import twilightforest.block.SortLogCoreBlock;
import twilightforest.block.entity.JarBlockEntity;
import twilightforest.block.entity.TFChestBlockEntity;
import twilightforest.compat.config.FCAPCompat;
import twilightforest.config.DefaultConfig;
import twilightforest.config.TFConfigAccess;
import twilightforest.dispenser.TFDispenserBehaviors;
import twilightforest.entity.MagicPaintingVariant;
import twilightforest.entity.RovingCube;
import twilightforest.entity.boss.*;
import twilightforest.entity.monster.*;
import twilightforest.entity.passive.*;
import twilightforest.entity.passive.quest.QuestReloadListener;
import twilightforest.enums.FireJetVariant;
import twilightforest.events.LootEvents;
import twilightforest.fabric.util.AdvancedAddEntityPayload;
import twilightforest.fabric.util.BeanAccess;
import twilightforest.fabric.util.PartEntity;
import twilightforest.fabric.interfaces.PayloadContext;
import twilightforest.fabric.util.ServerAccess;
import twilightforest.init.*;
import twilightforest.init.custom.*;
import twilightforest.item.travellers_gear.modifiers.TravellersModifier;
import twilightforest.network.*;
import twilightforest.util.Restriction;
import twilightforest.util.woods.WoodPalette;
import twilightforest.world.components.biomesources.TFBiomeProvider;
import twilightforest.world.components.layer.BiomeDensitySource;
import twilightforest.world.components.speleothem.StalactiteReloadListener;
import twilightforest.world.components.structures.StructureSpeleothemConfig;
import twilightforest.world.components.structures.util.TemplateMarkerHandlerList;

import java.util.Locale;

public final class TFCommon implements ModInitializer {

	private static final String MODEL_DIR = "textures/entity/";
	private static final String GUI_DIR = "textures/gui/";
	private static final String ENVIRO_DIR = "textures/environment/";

	public static final String ID = "twilightforest";
	public static final String CONFIG_ID = "config." + ID + ".";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	private static TFConfigAccess config = new DefaultConfig();

	@Override
	public void onInitialize() {
		FabricBeanContextConnector.init(TFCommon.ID);

		if (FabricLoader.getInstance().isModLoaded("forgeconfigapiport"))
			FCAPCompat.setup();

		ServerAccess.init();

		TFItems.register();
		TFStats.register();
		TFLoot.register();
		TFBlocks.register();
		TFPOITypes.register();
		TFSounds.register();
		TFGameRules.register();
		TFFeatureTypes.register();
		TFCreativeTabs.register();
		ItemDisplays.register();
		TFMenuTypes.register();
		TFRecipes.register();
		TFEntities.register();
		TFAttributes.register();
		TFAdvancements.register();
		TFMobEffects.register();
		TFItemSubPredicates.register();
		Enforcements.register();
		TFCaveCarvers.register();
		TFDataComponents.register();
		TFMapDecorations.register();
		TFParticleType.register();
		TravellersModifierTypes.register();
		TFBlockEntities.register();
		TFConsumeEffects.register();
		TFStructureTypes.register();
		TFFeatureModifiers.register();
		BiomeLayerTypes.register();
		TFDataAttachments.register();
		TFDataSerializers.register();
		TFEnchantmentEffects.register();
		TFDensityFunctions.register();
		TFStructureProcessors.register();
		TFStructurePieceTypes.register();
		ChunkBlanketProcessors.register();
		TFStructurePlacementTypes.register();
		TemplateMarkerHandlers.register();

		Registry.register(BuiltInRegistries.BIOME_SOURCE, prefix("twilight_biomes"), TFBiomeProvider.TF_CODEC);

		TFRegistries.init();

		DynamicRegistries.register(TFRegistries.Keys.WOOD_PALETTES, WoodPalette.CODEC);
		DynamicRegistries.register(TFRegistries.Keys.BIOME_STACK, BiomeLayerStack.DISPATCH_CODEC);
		DynamicRegistries.register(TFRegistries.Keys.BIOME_TERRAIN_DATA, BiomeDensitySource.CODEC);
		DynamicRegistries.registerSynced(TFRegistries.Keys.RESTRICTIONS, Restriction.CODEC, Restriction.CODEC);
		DynamicRegistries.registerSynced(TFRegistries.Keys.MAGIC_PAINTINGS, MagicPaintingVariant.CODEC, MagicPaintingVariant.CODEC);
		DynamicRegistries.register(TFRegistries.Keys.STRUCTURE_SPELEOTHEM_SETTINGS, StructureSpeleothemConfig.CODEC);
		DynamicRegistries.register(TFRegistries.Keys.CHUNK_BLANKET_PROCESSORS, ChunkBlanketProcessors.DISPATCH_CODEC);
		DynamicRegistries.register(TFRegistries.Keys.TEMPLATE_MARKER_HANDLER, TemplateMarkerHandlers.DISPATCH_CODEC);
		DynamicRegistries.register(TFRegistries.Keys.TEMPLATE_MARKER_HANDLER_LIST, TemplateMarkerHandlerList.CODEC);
		DynamicRegistries.registerSynced(TFRegistries.Keys.DWARF_RABBIT_VARIANT, DwarfRabbitVariant.DIRECT_CODEC, DwarfRabbitVariant.DIRECT_CODEC);
		DynamicRegistries.registerSynced(TFRegistries.Keys.TINY_BIRD_VARIANT, TinyBirdVariant.DIRECT_CODEC, TinyBirdVariant.DIRECT_CODEC);
		DynamicRegistries.registerSynced(TFRegistries.Keys.TRAVELLERS_MODIFIERS, TravellersModifier.CODEC, TravellersModifier.CODEC);

		// FIXME TFRemapper.addRegistryAliases(); This always seems to cause issues on Fabric

		RecipeSynchronization.synchronizeRecipeSerializer(TFRecipes.UNCRAFTING_SERIALIZER.value());
		RecipeSynchronization.synchronizeRecipeSerializer(TFRecipes.DRYING_SERIALIZER.value());

		ResourceLoader.get(PackType.SERVER_DATA).registerReloadListener(prefix("quest"), new QuestReloadListener());
		StalactiteReloadListener.INSTANCE.registerListener();
		BeanAccess.structureTemplateDefinitions.registerListener();

		PayloadTypeRegistry.clientboundPlay().register(AdvancedAddEntityPayload.TYPE, AdvancedAddEntityPayload.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(AreaProtectionPacket.TYPE, AreaProtectionPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(CreateMovingCicadaSoundPacket.TYPE, CreateMovingCicadaSoundPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(EnforceProgressionStatusPacket.TYPE, EnforceProgressionStatusPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(MagicMapPacket.TYPE, MagicMapPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(MazeMapPacket.TYPE, MazeMapPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(MissingAdvancementToastPacket.TYPE, MissingAdvancementToastPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(MovePlayerPacket.TYPE, MovePlayerPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(ParticlePacket.TYPE, ParticlePacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(SpawnCharmPacket.TYPE, SpawnCharmPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(SpawnFallenLeafFromPacket.TYPE, SpawnFallenLeafFromPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(StructureProtectionPacket.TYPE, StructureProtectionPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(UpdateTFMultipartPacket.TYPE, UpdateTFMultipartPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(UpdateThrownPacket.TYPE, UpdateThrownPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(LifedrainParticlePacket.TYPE, LifedrainParticlePacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(UpdateDeathTimePacket.TYPE, UpdateDeathTimePacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(TFBossBarPacket.AddTFBossBarPacket.TYPE, TFBossBarPacket.AddTFBossBarPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(TFBossBarPacket.UpdateTFBossBarStylePacket.TYPE, TFBossBarPacket.UpdateTFBossBarStylePacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(SetMasonJarItemPacket.TYPE, SetMasonJarItemPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(SyncQuestsPacket.TYPE, SyncQuestsPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(TravellersWingsStatePacket.TYPE, TravellersWingsStatePacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(CreatePortalItemEmitterPacket.TYPE, CreatePortalItemEmitterPacket.STREAM_CODEC);

		PayloadTypeRegistry.serverboundPlay().register(PerformDoubleJumpPacket.TYPE, PerformDoubleJumpPacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(SwapHotbarPacket.TYPE, SwapHotbarPacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(PerformSidestepPacket.TYPE, PerformSidestepPacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(CycleMapSlotPacket.TYPE, CycleMapSlotPacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(UncraftingGuiPacket.TYPE, UncraftingGuiPacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(WipeOreMeterPacket.TYPE, WipeOreMeterPacket.STREAM_CODEC);

		PayloadTypeRegistry.clientboundPlay().register(GogglesZoomPacket.TYPE, GogglesZoomPacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(GogglesZoomPacket.TYPE, GogglesZoomPacket.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(GradualGlidePacket.TYPE, GradualGlidePacket.STREAM_CODEC);
		PayloadTypeRegistry.serverboundPlay().register(GradualGlidePacket.TYPE, GradualGlidePacket.STREAM_CODEC);

		ServerPlayNetworking.registerGlobalReceiver(PerformDoubleJumpPacket.TYPE, (payload, context) -> PerformDoubleJumpPacket.handle(payload, PayloadContext.ofServer(context)));
		ServerPlayNetworking.registerGlobalReceiver(SwapHotbarPacket.TYPE, (payload, context) -> SwapHotbarPacket.handle(payload, PayloadContext.ofServer(context)));
		ServerPlayNetworking.registerGlobalReceiver(PerformSidestepPacket.TYPE, (payload, context) -> PerformSidestepPacket.handle(payload, PayloadContext.ofServer(context)));
		ServerPlayNetworking.registerGlobalReceiver(CycleMapSlotPacket.TYPE, (payload, context) -> CycleMapSlotPacket.handle(payload, PayloadContext.ofServer(context)));
		ServerPlayNetworking.registerGlobalReceiver(UncraftingGuiPacket.TYPE, (payload, context) -> UncraftingGuiPacket.handle(payload, PayloadContext.ofServer(context)));
		ServerPlayNetworking.registerGlobalReceiver(WipeOreMeterPacket.TYPE, (payload, context) -> WipeOreMeterPacket.handle(payload, PayloadContext.ofServer(context)));
		ServerPlayNetworking.registerGlobalReceiver(GogglesZoomPacket.TYPE, (payload, context) -> GogglesZoomPacket.handle(payload, PayloadContext.ofServer(context)));
		ServerPlayNetworking.registerGlobalReceiver(GradualGlidePacket.TYPE, (payload, context) -> GradualGlidePacket.handle(payload, PayloadContext.ofServer(context)));

		CommandRegistrationCallback.EVENT.register((dispatcher, buildContext, _) -> BeanAccess.tfCommand.register(dispatcher, buildContext));

		SortLogCoreBlock.init();

		ItemStorage.SIDED.registerForBlocks(
			(world, pos, state, _, _) -> state.getBlock() instanceof ChestBlock chest ? chest.combine(state, world, pos, true).apply(new TFChestBlockEntity.ItemHandlerProvider()).orElse(null) : null,
			TFBlocks.TWILIGHT_OAK_CHEST.value(),
			TFBlocks.TWILIGHT_OAK_TRAPPED_CHEST.value(),
			TFBlocks.CANOPY_CHEST.value(),
			TFBlocks.CANOPY_TRAPPED_CHEST.value(),
			TFBlocks.MANGROVE_CHEST.value(),
			TFBlocks.MANGROVE_TRAPPED_CHEST.value(),
			TFBlocks.DARK_CHEST.value(),
			TFBlocks.DARK_TRAPPED_CHEST.value(),
			TFBlocks.TIME_CHEST.value(),
			TFBlocks.TIME_TRAPPED_CHEST.value(),
			TFBlocks.TRANSFORMATION_CHEST.value(),
			TFBlocks.TRANSFORMATION_TRAPPED_CHEST.value(),
			TFBlocks.MINING_CHEST.value(),
			TFBlocks.MINING_TRAPPED_CHEST.value(),
			TFBlocks.SORTING_CHEST.value(),
			TFBlocks.SORTING_TRAPPED_CHEST.value()
		);
		ItemStorage.SIDED.registerForBlockEntity(
			(entity, side) -> side == Direction.UP ? entity.getItemHandler() : null,
			TFBlockEntities.MASON_JAR.value()
		);
		ItemStorage.SIDED.registerForBlockEntity(
			(entity, _) -> entity.getBlockState().getValue(ChiseledCanopyShelfBlock.SPAWNER) ? null : entity.getItemHandler(),
			TFBlockEntities.CHISELED_CANOPY_BOOKSHELF.value()
		);

		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.TWILIGHT_OAK_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.TWILIGHT_OAK_WALL_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.CANOPY_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.CANOPY_WALL_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.MANGROVE_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.MANGROVE_WALL_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.DARK_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.DARK_WALL_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.TIME_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.TIME_WALL_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.TRANSFORMATION_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.TRANSFORMATION_WALL_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.MINING_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.MINING_WALL_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.SORTING_HANGING_SIGN.value());
		BlockEntityTypes.HANGING_SIGN.addValidBlock(TFBlocks.SORTING_WALL_HANGING_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.TWILIGHT_OAK_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.TWILIGHT_WALL_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.CANOPY_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.CANOPY_WALL_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.MANGROVE_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.MANGROVE_WALL_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.DARK_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.DARK_WALL_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.TIME_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.TIME_WALL_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.TRANSFORMATION_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.TRANSFORMATION_WALL_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.MINING_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.MINING_WALL_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.SORTING_SIGN.value());
		BlockEntityTypes.SIGN.addValidBlock(TFBlocks.SORTING_WALL_SIGN.value());

		TFDispenserBehaviors.init();

		LandPathTypeRegistry.register(TFBlocks.IRON_OREBERRY_BUSH.value(), (_, _) -> PathType.DAMAGING);
		LandPathTypeRegistry.register(TFBlocks.GOLD_OREBERRY_BUSH.value(), (_, _) -> PathType.DAMAGING);
		LandPathTypeRegistry.register(TFBlocks.COPPER_OREBERRY_BUSH.value(), (_, _) -> PathType.DAMAGING);
		LandPathTypeRegistry.register(TFBlocks.ESSENCE_OREBERRY_BUSH.value(), (_, _) -> PathType.DAMAGING);
		LandPathTypeRegistry.register(TFBlocks.FIRE_JET.value(), (state, _) -> state.getValue(FireJetBlock.STATE) == FireJetVariant.IDLE ? null : PathType.FIRE);
		LandPathTypeRegistry.register(TFBlocks.ENCASED_FIRE_JET.value(), (state, _) -> state.getValue(FireJetBlock.STATE) == FireJetVariant.IDLE ? null : PathType.FIRE);
		LandPathTypeRegistry.register(TFBlocks.HEDGE.value(), (_, _) -> null);
		LandPathTypeRegistry.register(TFBlocks.KNIGHTMETAL_BLOCK.value(), (_, _) -> PathType.DAMAGING);
		LandPathTypeRegistry.register(TFBlocks.OAK_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.SPRUCE_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.BIRCH_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.JUNGLE_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.ACACIA_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.DARK_OAK_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.CRIMSON_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.WARPED_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.VANGROVE_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.BAMBOO_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.CHERRY_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.PALE_OAK_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.TWILIGHT_OAK_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.CANOPY_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.MANGROVE_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.DARK_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.TIME_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.TRANSFORMATION_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.MINING_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.SORTING_BANISTER.value(), (_, _) -> PathType.FENCE);
		LandPathTypeRegistry.register(TFBlocks.BURNT_THORNS.value(), (_, _) -> null);
		LandPathTypeRegistry.register(TFBlocks.GREEN_THORNS.value(), (_, _) -> PathType.DAMAGING);
		LandPathTypeRegistry.register(TFBlocks.BROWN_THORNS.value(), (_, _) -> PathType.DAMAGING);

		FireBlock fireblock = (FireBlock) Blocks.FIRE;
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_TWILIGHT_OAK_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_PLANKS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_SLAB.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_STAIRS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_FENCE.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_GATE.value(), 5, 20);

		fireblock.setFlammable(TFBlocks.CANOPY_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.CANOPY_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_CANOPY_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_CANOPY_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_CANOPY_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_CANOPY_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_CANOPY_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.CANOPY_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_PLANKS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_SLAB.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_STAIRS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_FENCE.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_GATE.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.CANOPY_BOOKSHELF.value(), 5, 20);

		fireblock.setFlammable(TFBlocks.MANGROVE_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.MANGROVE_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_MANGROVE_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_MANGROVE_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_MANGROVE_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_MANGROVE_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_MANGROVE_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.MANGROVE_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_PLANKS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_SLAB.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_STAIRS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_FENCE.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_GATE.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MANGROVE_ROOT.value(), 5, 20);

		fireblock.setFlammable(TFBlocks.DARK_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.DARK_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_DARK_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_DARK_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_DARK_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_DARK_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_DARK_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.DARK_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.DARK_PLANKS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.DARK_SLAB.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.DARK_STAIRS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.DARK_FENCE.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.DARK_GATE.value(), 5, 20);

		fireblock.setFlammable(TFBlocks.TIME_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.TIME_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_TIME_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_TIME_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_TIME_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_TIME_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_TIME_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.TIME_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TIME_PLANKS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TIME_SLAB.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TIME_STAIRS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TIME_FENCE.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TIME_GATE.value(), 5, 20);

		fireblock.setFlammable(TFBlocks.TRANSFORMATION_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_TRANSFORMATION_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_TRANSFORMATION_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_TRANSFORMATION_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_TRANSFORMATION_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_TRANSFORMATION_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_PLANKS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_SLAB.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_STAIRS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_FENCE.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_GATE.value(), 5, 20);

		fireblock.setFlammable(TFBlocks.MINING_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.MINING_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_MINING_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_MINING_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_MINING_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_MINING_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_MINING_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.MINING_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MINING_PLANKS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MINING_SLAB.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MINING_STAIRS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MINING_FENCE.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.MINING_GATE.value(), 5, 20);

		fireblock.setFlammable(TFBlocks.SORTING_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.SORTING_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_SORTING_LOG.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.STRIPPED_SORTING_WOOD.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_SORTING_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_SORTING_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_SORTING_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.SORTING_BANISTER.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.SORTING_PLANKS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.SORTING_SLAB.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.SORTING_STAIRS.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.SORTING_FENCE.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.SORTING_GATE.value(), 5, 20);

		fireblock.setFlammable(TFBlocks.RASPBERRY_BUSH.value(), 4, 25);
		fireblock.setFlammable(TFBlocks.BLUEBERRY_BUSH.value(), 4, 25);
		fireblock.setFlammable(TFBlocks.BLACKBERRY_BUSH.value(), 4, 25);
		fireblock.setFlammable(TFBlocks.MALOBERRY_BUSH.value(), 4, 25);
		fireblock.setFlammable(TFBlocks.CLOVER_PATCH.value(), 60, 100);
		fireblock.setFlammable(TFBlocks.FALLEN_LEAVES.value(), 60, 100);
		fireblock.setFlammable(TFBlocks.FIDDLEHEAD.value(), 60, 100);
		fireblock.setFlammable(TFBlocks.MAYAPPLE.value(), 60, 100);
		fireblock.setFlammable(TFBlocks.MOSS_PATCH.value(), 60, 100);
		fireblock.setFlammable(TFBlocks.ROOT_STRAND.value(), 60, 100);
		fireblock.setFlammable(TFBlocks.TORCHBERRY_PLANT.value(), 60, 100);
		fireblock.setFlammable(TFBlocks.ROOT_BLOCK.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.ARCTIC_FUR_BLOCK.value(), 20, 20);
		fireblock.setFlammable(TFBlocks.LIVEROOT_BLOCK.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.CHISELED_CANOPY_BOOKSHELF.value(), 30, 20);
		fireblock.setFlammable(TFBlocks.HUGE_STALK.value(), 5, 5);

		fireblock.setFlammable(TFBlocks.TOWERWOOD.value(), 0, 1);
		fireblock.setFlammable(TFBlocks.CRACKED_TOWERWOOD.value(), 0, 1);
		fireblock.setFlammable(TFBlocks.MOSSY_TOWERWOOD.value(), 0, 1);
		fireblock.setFlammable(TFBlocks.ENCASED_TOWERWOOD.value(), 0, 1);
		fireblock.setFlammable(TFBlocks.INFESTED_TOWERWOOD.value(), 0, 1);

		fireblock.setFlammable(TFBlocks.TWILIGHT_OAK_LEAVES.value(), 30, 60);
		fireblock.setFlammable(TFBlocks.CANOPY_LEAVES.value(), 30, 60);
		fireblock.setFlammable(TFBlocks.MANGROVE_LEAVES.value(), 30, 60);
		fireblock.setFlammable(TFBlocks.DARK_LEAVES.value(), 0, 1);
		fireblock.setFlammable(TFBlocks.HARDENED_DARK_LEAVES.value(), 0, 1);
		fireblock.setFlammable(TFBlocks.TIME_LEAVES.value(), 30, 60);
		fireblock.setFlammable(TFBlocks.TRANSFORMATION_LEAVES.value(), 30, 60);
		fireblock.setFlammable(TFBlocks.MINING_LEAVES.value(), 30, 60);
		fireblock.setFlammable(TFBlocks.SORTING_LEAVES.value(), 30, 60);
		fireblock.setFlammable(TFBlocks.BEANSTALK_LEAVES.value(), 30, 60);
		fireblock.setFlammable(TFBlocks.THORN_LEAVES.value(), 30, 60);
		fireblock.setFlammable(TFBlocks.RAINBOW_OAK_LEAVES.value(), 30, 60);
		fireblock.setFlammable(TFBlocks.HARDENED_DARK_LEAVES.value(), 0, 1);

		fireblock.setFlammable(TFBlocks.HOLLOW_OAK_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_OAK_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_OAK_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.OAK_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_SPRUCE_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_SPRUCE_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_SPRUCE_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.SPRUCE_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_BIRCH_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_BIRCH_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_BIRCH_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.BIRCH_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_JUNGLE_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_JUNGLE_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_JUNGLE_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.JUNGLE_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_ACACIA_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_ACACIA_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_ACACIA_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.ACACIA_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_DARK_OAK_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_DARK_OAK_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_DARK_OAK_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.DARK_OAK_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_CRIMSON_STEM_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_CRIMSON_STEM_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_CRIMSON_STEM_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.CRIMSON_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_WARPED_STEM_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_WARPED_STEM_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_WARPED_STEM_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.WARPED_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_VANGROVE_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_VANGROVE_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_VANGROVE_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.VANGROVE_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_CHERRY_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_CHERRY_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_CHERRY_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.CHERRY_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.BAMBOO_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.PALE_OAK_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_PALE_OAK_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_PALE_OAK_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_PALE_OAK_LOG_CLIMBABLE.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.POPLAR_BANISTER.value(), 5, 20);
		fireblock.setFlammable(TFBlocks.HOLLOW_POPLAR_LOG_HORIZONTAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_POPLAR_LOG_VERTICAL.value(), 5, 5);
		fireblock.setFlammable(TFBlocks.HOLLOW_POPLAR_LOG_CLIMBABLE.value(), 5, 5);

		LootEvents.GIANT_BLOCK_CONVERSIONS.put(Blocks.COBBLESTONE, TFBlocks.GIANT_COBBLESTONE.value().asItem());
		LootEvents.GIANT_BLOCK_CONVERSIONS.put(Blocks.OAK_LOG, TFBlocks.GIANT_LOG.value().asItem());
		LootEvents.GIANT_BLOCK_CONVERSIONS.put(Blocks.OAK_LEAVES, TFBlocks.GIANT_LEAVES.value().asItem());
		LootEvents.GIANT_BLOCK_CONVERSIONS.put(Blocks.OBSIDIAN, TFBlocks.GIANT_OBSIDIAN.value().asItem());

		JarBlockEntity.addLid(TFBlocks.MANGROVE_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.CANOPY_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.DARK_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.MINING_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.SORTING_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.TIME_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.TRANSFORMATION_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.TWILIGHT_OAK_LOG.value().asItem());
		JarBlockEntity.addLid(Items.ACACIA_LOG);
		JarBlockEntity.addLid(Items.BIRCH_LOG);
		JarBlockEntity.addLid(Items.CHERRY_LOG);
		JarBlockEntity.addLid(Items.DARK_OAK_LOG);
		JarBlockEntity.addLid(Items.JUNGLE_LOG);
		JarBlockEntity.addLid(Items.MANGROVE_LOG);
		JarBlockEntity.addLid(Items.OAK_LOG);
		JarBlockEntity.addLid(Items.SPRUCE_LOG);
		JarBlockEntity.addLid(Items.CRIMSON_STEM);
		JarBlockEntity.addLid(Items.WARPED_STEM);
		JarBlockEntity.addLid(Items.PALE_OAK_LOG);
		JarBlockEntity.addLid(Items.POPLAR_LOG);
		JarBlockEntity.addLid(TFBlocks.STRIPPED_MANGROVE_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.STRIPPED_CANOPY_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.STRIPPED_DARK_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.STRIPPED_MINING_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.STRIPPED_SORTING_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.STRIPPED_TIME_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.STRIPPED_TRANSFORMATION_LOG.value().asItem());
		JarBlockEntity.addLid(TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.value().asItem());
		JarBlockEntity.addLid(Items.STRIPPED_ACACIA_LOG);
		JarBlockEntity.addLid(Items.STRIPPED_BIRCH_LOG);
		JarBlockEntity.addLid(Items.STRIPPED_CHERRY_LOG);
		JarBlockEntity.addLid(Items.STRIPPED_DARK_OAK_LOG);
		JarBlockEntity.addLid(Items.STRIPPED_JUNGLE_LOG);
		JarBlockEntity.addLid(Items.STRIPPED_MANGROVE_LOG);
		JarBlockEntity.addLid(Items.STRIPPED_OAK_LOG);
		JarBlockEntity.addLid(Items.STRIPPED_SPRUCE_LOG);
		JarBlockEntity.addLid(Items.STRIPPED_CRIMSON_STEM);
		JarBlockEntity.addLid(Items.STRIPPED_WARPED_STEM);
		JarBlockEntity.addLid(Items.STRIPPED_PALE_OAK_LOG);
		JarBlockEntity.addLid(Items.STRIPPED_POPLAR_LOG);
		JarBlockEntity.addLid(TFBlocks.CINDER_LOG.value().asItem());
		JarBlockEntity.addLid(Items.BAMBOO_BLOCK);
		JarBlockEntity.addLid(Items.STRIPPED_BAMBOO_BLOCK);
		JarBlockEntity.addLid(Items.PUMPKIN, () -> BeanAccess.holidayEvent.isHalloweenWeek());

		SpawnPlacements.register(TFEntities.BOAR.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		SpawnPlacements.register(TFEntities.BIGHORN_SHEEP.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		SpawnPlacements.register(TFEntities.DEER.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		SpawnPlacements.register(TFEntities.REDCAP.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.SKELETON_DRUID.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, SkeletonDruid::checkDruidSpawnRules);
		SpawnPlacements.register(TFEntities.WRAITH.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Wraith::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.HOSTILE_WOLF.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, HostileWolf::checkWolfSpawnRules);
		SpawnPlacements.register(TFEntities.HYDRA.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
		SpawnPlacements.register(TFEntities.LICH.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.PENGUIN.value(), SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Penguin::canSpawn);
		SpawnPlacements.register(TFEntities.LICH_MINION.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.LOYAL_ZOMBIE.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
		SpawnPlacements.register(TFEntities.TINY_BIRD.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		SpawnPlacements.register(TFEntities.SQUIRREL.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		SpawnPlacements.register(TFEntities.DWARF_RABBIT.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		SpawnPlacements.register(TFEntities.RAVEN.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		SpawnPlacements.register(TFEntities.QUEST_RAM.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		SpawnPlacements.register(TFEntities.KOBOLD.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.MOSQUITO_SWARM.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.DEATH_TOME.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.MINOTAUR.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.MINOSHROOM.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.FIRE_BEETLE.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.SLIME_BEETLE.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.PINCH_BEETLE.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.MIST_WOLF.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.CARMINITE_GHASTLING.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, CarminiteGhastling::canSpawnHere);
		SpawnPlacements.register(TFEntities.CARMINITE_GOLEM.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.TOWERWOOD_BORER.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.CARMINITE_GHASTGUARD.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, CarminiteGhastguard::ghastSpawnHandler);
		SpawnPlacements.register(TFEntities.UR_GHAST.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.BLOCKCHAIN_GOBLIN.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.UPPER_GOBLIN_KNIGHT.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.LOWER_GOBLIN_KNIGHT.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.HELMET_CRAB.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.KNIGHT_PHANTOM.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
		SpawnPlacements.register(TFEntities.NAGA.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.SWARM_SPIDER.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, SwarmSpider::getCanSpawnHere);
		SpawnPlacements.register(TFEntities.KING_SPIDER.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.CARMINITE_BROODLING.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.HEDGE_SPIDER.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, HedgeSpider::canSpawn);
		SpawnPlacements.register(TFEntities.REDCAP_SAPPER.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.MAZE_SLIME.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MazeSlime::getCanSpawnHere);
		SpawnPlacements.register(TFEntities.YETI.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Yeti::yetiSnowyForestSpawnHandler);
		SpawnPlacements.register(TFEntities.ALPHA_YETI.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.WINTER_WOLF.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WinterWolf::canSpawnHere);
		SpawnPlacements.register(TFEntities.SNOW_GUARDIAN.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.STABLE_ICE_CORE.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.UNSTABLE_ICE_CORE.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.SNOW_QUEEN.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.TROLL.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.GIANT_MINER.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, GiantMiner::canSpawn);
		SpawnPlacements.register(TFEntities.ARMORED_GIANT.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, GiantMiner::canSpawn);
		SpawnPlacements.register(TFEntities.ICE_CRYSTAL.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.HARBINGER_CUBE.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.ADHERENT.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.ROVING_CUBE.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
		SpawnPlacements.register(TFEntities.RISING_ZOMBIE.value(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);

		FabricDefaultAttributeRegistry.register(TFEntities.BOAR.value(), Boar.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.BIGHORN_SHEEP.value(), Sheep.createAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.DEER.value(), Deer.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.REDCAP.value(), Redcap.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.SWARM_SPIDER.value(), SwarmSpider.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.NAGA.value(), Naga.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.SKELETON_DRUID.value(), AbstractSkeleton.createAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.HOSTILE_WOLF.value(), HostileWolf.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.WRAITH.value(), Wraith.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.HEDGE_SPIDER.value(), Spider.createAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.HYDRA.value(), Hydra.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.LICH.value(), Lich.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.PENGUIN.value(), Penguin.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.LICH_MINION.value(), Zombie.createAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.LOYAL_ZOMBIE.value(), LoyalZombie.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.TINY_BIRD.value(), TinyBird.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.SQUIRREL.value(), Squirrel.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.DWARF_RABBIT.value(), DwarfRabbit.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.RAVEN.value(), Raven.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.QUEST_RAM.value(), QuestRam.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.KOBOLD.value(), Kobold.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.MOSQUITO_SWARM.value(), MosquitoSwarm.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.DEATH_TOME.value(), DeathTome.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.MINOTAUR.value(), Minotaur.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.MINOSHROOM.value(), Minoshroom.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.FIRE_BEETLE.value(), FireBeetle.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.SLIME_BEETLE.value(), SlimeBeetle.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.PINCH_BEETLE.value(), PinchBeetle.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.MAZE_SLIME.value(), Monster.createMonsterAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.REDCAP_SAPPER.value(), RedcapSapper.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.MIST_WOLF.value(), MistWolf.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.KING_SPIDER.value(), KingSpider.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.CARMINITE_GHASTLING.value(), CarminiteGhastling.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.CARMINITE_GHASTGUARD.value(), CarminiteGhastguard.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.CARMINITE_GOLEM.value(), CarminiteGolem.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.TOWERWOOD_BORER.value(), TowerwoodBorer.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.CARMINITE_BROODLING.value(), TowerBroodling.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.UR_GHAST.value(), UrGhast.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.BLOCKCHAIN_GOBLIN.value(), BlockChainGoblin.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.UPPER_GOBLIN_KNIGHT.value(), UpperGoblinKnight.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.LOWER_GOBLIN_KNIGHT.value(), LowerGoblinKnight.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.HELMET_CRAB.value(), HelmetCrab.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.KNIGHT_PHANTOM.value(), KnightPhantom.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.YETI.value(), Yeti.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.ALPHA_YETI.value(), AlphaYeti.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.WINTER_WOLF.value(), WinterWolf.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.SNOW_GUARDIAN.value(), SnowGuardian.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.STABLE_ICE_CORE.value(), StableIceCore.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.UNSTABLE_ICE_CORE.value(), UnstableIceCore.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.SNOW_QUEEN.value(), SnowQueen.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.TROLL.value(), Troll.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.GIANT_MINER.value(), GiantMiner.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.ARMORED_GIANT.value(), GiantMiner.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.ICE_CRYSTAL.value(), IceCrystal.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.HARBINGER_CUBE.value(), HarbingerCube.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.ADHERENT.value(), Adherent.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.ROVING_CUBE.value(), RovingCube.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.PLATEAU_BOSS.value(), PlateauBoss.registerAttributes());
		FabricDefaultAttributeRegistry.register(TFEntities.RISING_ZOMBIE.value(), Zombie.createAttributes());

		BlockTransformerHelper.registerStripping(TFBlocks.TWILIGHT_OAK_LOG.value(), TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.value());
		BlockTransformerHelper.registerStripping(TFBlocks.CANOPY_LOG.value(), TFBlocks.STRIPPED_CANOPY_LOG.value());
		BlockTransformerHelper.registerStripping(TFBlocks.MANGROVE_LOG.value(), TFBlocks.STRIPPED_MANGROVE_LOG.value());
		BlockTransformerHelper.registerStripping(TFBlocks.DARK_LOG.value(), TFBlocks.STRIPPED_DARK_LOG.value());
		BlockTransformerHelper.registerStripping(TFBlocks.TIME_LOG.value(), TFBlocks.STRIPPED_TIME_LOG.value());
		BlockTransformerHelper.registerStripping(TFBlocks.TRANSFORMATION_LOG.value(), TFBlocks.STRIPPED_TRANSFORMATION_LOG.value());
		BlockTransformerHelper.registerStripping(TFBlocks.MINING_LOG.value(), TFBlocks.STRIPPED_MINING_LOG.value());
		BlockTransformerHelper.registerStripping(TFBlocks.SORTING_LOG.value(), TFBlocks.STRIPPED_SORTING_LOG.value());
		BlockTransformerHelper.registerStripping(TFBlocks.TWILIGHT_OAK_WOOD.value(), TFBlocks.STRIPPED_TWILIGHT_OAK_WOOD.value());
		BlockTransformerHelper.registerStripping(TFBlocks.CANOPY_WOOD.value(), TFBlocks.STRIPPED_CANOPY_WOOD.value());
		BlockTransformerHelper.registerStripping(TFBlocks.MANGROVE_WOOD.value(), TFBlocks.STRIPPED_MANGROVE_WOOD.value());
		BlockTransformerHelper.registerStripping(TFBlocks.DARK_WOOD.value(), TFBlocks.STRIPPED_DARK_WOOD.value());
		BlockTransformerHelper.registerStripping(TFBlocks.TIME_WOOD.value(), TFBlocks.STRIPPED_TIME_WOOD.value());
		BlockTransformerHelper.registerStripping(TFBlocks.TRANSFORMATION_WOOD.value(), TFBlocks.STRIPPED_TRANSFORMATION_WOOD.value());
		BlockTransformerHelper.registerStripping(TFBlocks.MINING_WOOD.value(), TFBlocks.STRIPPED_MINING_WOOD.value());
		BlockTransformerHelper.registerStripping(TFBlocks.SORTING_WOOD.value(), TFBlocks.STRIPPED_SORTING_WOOD.value());

		Parrot.MOB_SOUND_MAP.put(TFEntities.ALPHA_YETI.value(), TFSounds.ALPHA_YETI_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.BLOCKCHAIN_GOBLIN.value(), TFSounds.REDCAP_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.CARMINITE_BROODLING.value(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.CARMINITE_GOLEM.value(), TFSounds.CARMINITE_GOLEM_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.FIRE_BEETLE.value(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.CARMINITE_GHASTLING.value(), SoundEvents.PARROT_IMITATE_GHAST);
		Parrot.MOB_SOUND_MAP.put(TFEntities.CARMINITE_GHASTGUARD.value(), SoundEvents.PARROT_IMITATE_GHAST);
		Parrot.MOB_SOUND_MAP.put(TFEntities.HEDGE_SPIDER.value(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.HELMET_CRAB.value(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.HOSTILE_WOLF.value(), TFSounds.HOSTILE_WOLF_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.HYDRA.value(), TFSounds.HYDRA_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.STABLE_ICE_CORE.value(), TFSounds.ICE_CORE_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.KING_SPIDER.value(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.KOBOLD.value(), TFSounds.KOBOLD_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.LICH.value(), SoundEvents.PARROT_IMITATE_BLAZE);
		Parrot.MOB_SOUND_MAP.put(TFEntities.MAZE_SLIME.value(), SoundEvents.PARROT_IMITATE_SLIME);
		Parrot.MOB_SOUND_MAP.put(TFEntities.LICH_MINION.value(), SoundEvents.PARROT_IMITATE_ZOMBIE);
		Parrot.MOB_SOUND_MAP.put(TFEntities.MINOSHROOM.value(), TFSounds.MINOTAUR_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.MINOTAUR.value(), TFSounds.MINOTAUR_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.MIST_WOLF.value(), TFSounds.HOSTILE_WOLF_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.MOSQUITO_SWARM.value(), TFSounds.MOSQUITO_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.NAGA.value(), TFSounds.NAGA_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.KNIGHT_PHANTOM.value(), TFSounds.WRAITH_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.PINCH_BEETLE.value(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.REDCAP.value(), TFSounds.REDCAP_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.REDCAP_SAPPER.value(), TFSounds.REDCAP_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.SKELETON_DRUID.value(), SoundEvents.PARROT_IMITATE_SKELETON);
		Parrot.MOB_SOUND_MAP.put(TFEntities.SLIME_BEETLE.value(), SoundEvents.PARROT_IMITATE_SLIME);
		Parrot.MOB_SOUND_MAP.put(TFEntities.SNOW_GUARDIAN.value(), TFSounds.ICE_CORE_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.SNOW_QUEEN.value(), TFSounds.ICE_CORE_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.SWARM_SPIDER.value(), SoundEvents.PARROT_IMITATE_SPIDER);
		Parrot.MOB_SOUND_MAP.put(TFEntities.TOWERWOOD_BORER.value(), SoundEvents.PARROT_IMITATE_SILVERFISH);
		Parrot.MOB_SOUND_MAP.put(TFEntities.DEATH_TOME.value(), TFSounds.DEATH_TOME_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.UR_GHAST.value(), SoundEvents.PARROT_IMITATE_GHAST);
		Parrot.MOB_SOUND_MAP.put(TFEntities.WINTER_WOLF.value(), TFSounds.HOSTILE_WOLF_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.WRAITH.value(), TFSounds.WRAITH_PARROT.value());
		Parrot.MOB_SOUND_MAP.put(TFEntities.YETI.value(), TFSounds.ALPHA_YETI_PARROT.value());

		OminousCandleBlock.CANDLE_MAP.put(Blocks.CANDLE, TFBlocks.OMINOUS_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.white(), TFBlocks.OMINOUS_WHITE_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.orange(), TFBlocks.OMINOUS_ORANGE_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.magenta(), TFBlocks.OMINOUS_MAGENTA_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.lightBlue(), TFBlocks.OMINOUS_LIGHT_BLUE_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.yellow(), TFBlocks.OMINOUS_YELLOW_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.lime(), TFBlocks.OMINOUS_LIME_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.pink(), TFBlocks.OMINOUS_PINK_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.gray(), TFBlocks.OMINOUS_GRAY_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.lightGray(), TFBlocks.OMINOUS_LIGHT_GRAY_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.cyan(), TFBlocks.OMINOUS_CYAN_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.purple(), TFBlocks.OMINOUS_PURPLE_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.blue(), TFBlocks.OMINOUS_BLUE_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.brown(), TFBlocks.OMINOUS_BROWN_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.green(), TFBlocks.OMINOUS_GREEN_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.red(), TFBlocks.OMINOUS_RED_CANDLE);
		OminousCandleBlock.CANDLE_MAP.put(Blocks.DYED_CANDLE.black(), TFBlocks.OMINOUS_BLACK_CANDLE);

		ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
			if (entity.twilightforest$isMultipartEntity()) {
				PartEntity<?>[] parts = entity.twilightforest$getParts();
				if (parts != null) {
					for (PartEntity<?> part : parts) {
						world.twilightforest$getPartEntityMap().put(part.getId(), part);
					}
				}
			}
		});
		ServerEntityEvents.ENTITY_UNLOAD.register((entity, world) -> {
			if (entity.twilightforest$isMultipartEntity()) {
				PartEntity<?>[] parts = entity.twilightforest$getParts();
				if (parts != null) {
					for (PartEntity<?> part : parts) {
						world.twilightforest$getPartEntityMap().remove(part.getId());
					}
				}
			}
		});
	}

	public static Identifier prefix(String name) {
		return Identifier.fromNamespaceAndPath(ID, name.toLowerCase(Locale.ROOT));
	}

	public static Identifier getModelTexture(String name) {
		return Identifier.fromNamespaceAndPath(ID, MODEL_DIR + name);
	}

	public static Identifier getGuiTexture(String name) {
		return Identifier.fromNamespaceAndPath(ID, GUI_DIR + name);
	}

	public static Identifier getEnvTexture(String name) {
		return Identifier.fromNamespaceAndPath(ID, ENVIRO_DIR + name);
	}

	public static TFConfigAccess config() {
		return config;
	}

	public static void setConfig(TFConfigAccess config) {
		TFCommon.config = config;
	}
}
