package twilightforest;

import com.google.common.reflect.TypeToken;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.model.loading.v1.CustomUnbakedBlockStateModel;
import net.fabricmc.fabric.api.client.model.loading.v1.ExtraModelKey;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.model.loading.v1.SimpleUnbakedExtraModel;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.FabricSpriteSet;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.animal.pig.PigModel;
import net.minecraft.client.model.animal.sheep.SheepFurModel;
import net.minecraft.client.model.animal.wolf.AdultWolfModel;
import net.minecraft.client.model.geom.LayerDefinitions;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.monster.silverfish.SilverfishModel;
import net.minecraft.client.model.monster.slime.SlimeModel;
import net.minecraft.client.model.monster.spider.SpiderModel;
import net.minecraft.client.model.monster.zombie.BabyZombieModel;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.block.dispatch.BlockModelRotation;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.item.ItemModels;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperties;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperties;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.client.resources.model.SimpleModelWrapper;
import net.minecraft.client.resources.model.sprite.AtlasManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import twilightforest.client.BakedMultiPartRenderers;
import twilightforest.client.MagicPaintingAtlasInfo;
import twilightforest.client.TextureGeneratorReloadListener;
import twilightforest.client.UncraftingScreen;
import twilightforest.client.event.ColorHandler;
import twilightforest.client.event.OverlayHandler;
import twilightforest.client.model.TFModelLayers;
import twilightforest.client.model.armor.*;
import twilightforest.client.model.block.BrazierModel;
import twilightforest.client.model.block.aurorablock.UnbakedNoiseVaryingBlockStateModel;
import twilightforest.client.model.block.connected.UnbakedConnectedTextureModel;
import twilightforest.client.model.block.forcefield.UnbakedForceFieldBlockStateModel;
import twilightforest.client.model.block.giantblock.UnbakedGiantBlockStateModel;
import twilightforest.client.model.block.patch.UnbakedPlantPatchBlockStateModel;
import twilightforest.client.model.entity.*;
import twilightforest.client.model.item.AnimatedItemModel;
import twilightforest.client.model.item.EmissiveItemModel;
import twilightforest.client.model.item.TravellersGearItemModel;
import twilightforest.client.model.item.TrollsteinnItemModel;
import twilightforest.client.particle.*;
import twilightforest.client.properties.*;
import twilightforest.client.renderer.TFRenderPipelines;
import twilightforest.client.renderer.armor.TFArmorRenderer;
import twilightforest.client.renderer.armor.TFSimpleArmorRenderer;
import twilightforest.client.renderer.armor.TravellersArmorRenderer;
import twilightforest.client.renderer.block.*;
import twilightforest.client.renderer.entity.*;
import twilightforest.client.renderer.entity.layers.IceLayer;
import twilightforest.client.renderer.entity.layers.ShieldLayer;
import twilightforest.client.renderer.gui.GuiBlockRenderer;
import twilightforest.client.renderer.gui.GuiMapRenderer;
import twilightforest.client.renderer.map.ConqueredMapIconRenderer;
import twilightforest.client.renderer.map.MagicMapPlayerIconRenderer;
import twilightforest.client.renderer.special.*;
import twilightforest.client.renderer.tooltip.ItemDisplayTooltipComponent;
import twilightforest.client.renderer.tooltip.PotionFlaskTooltipComponent;
import twilightforest.client.renderer.tooltip.TravellersBeltTooltipComponent;
import twilightforest.fabric.TFMapDecorationRendererManager;
import twilightforest.fabric.TFRenderStateExtensions;
import twilightforest.fabric.interfaces.PayloadContext;
import twilightforest.fabric.util.AdvancedAddEntityPayload;
import twilightforest.fabric.util.PartEntity;
import twilightforest.init.*;
import twilightforest.item.PotionFlaskItem;
import twilightforest.item.travellers_gear.TravellersArmorBeltItem;
import twilightforest.item.travellers_gear.TravellersGogglesItem;
import twilightforest.network.*;
import twilightforest.potions.FrostedEffect;

@Environment(EnvType.CLIENT)
public final class TFClient implements ClientModInitializer {

	private static boolean bakedMultiPartRenderers = false;

	@Override
	@SuppressWarnings({"rawtypes", "unchecked"})
	public void onInitializeClient() {
		TFKeyBinds.register();
		ColorHandler.registerBlockColors();
		ColorHandler.registerItemColors();
		OverlayHandler.registerOverlays();

		ClientPlayNetworking.registerGlobalReceiver(AdvancedAddEntityPayload.TYPE, (payload, context) -> AdvancedAddEntityPayload.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(AreaProtectionPacket.TYPE, (payload, context) -> AreaProtectionPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(CreateMovingCicadaSoundPacket.TYPE, (payload, context) -> CreateMovingCicadaSoundPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(EnforceProgressionStatusPacket.TYPE, (payload, context) -> EnforceProgressionStatusPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(MagicMapPacket.TYPE, (payload, context) -> MagicMapPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(MazeMapPacket.TYPE, (payload, context) -> MazeMapPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(MissingAdvancementToastPacket.TYPE, (payload, context) -> MissingAdvancementToastPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(MovePlayerPacket.TYPE, (payload, context) -> MovePlayerPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(ParticlePacket.TYPE, (payload, context) -> ParticlePacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(SpawnCharmPacket.TYPE, (payload, context) -> SpawnCharmPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(SpawnFallenLeafFromPacket.TYPE, (payload, context) -> SpawnFallenLeafFromPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(StructureProtectionPacket.TYPE, (payload, context) -> StructureProtectionPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(UpdateTFMultipartPacket.TYPE, (payload, context) -> UpdateTFMultipartPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(UpdateThrownPacket.TYPE, (payload, context) -> UpdateThrownPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(LifedrainParticlePacket.TYPE, (payload, context) -> LifedrainParticlePacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(UpdateDeathTimePacket.TYPE, (payload, context) -> UpdateDeathTimePacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(TFBossBarPacket.AddTFBossBarPacket.TYPE, (payload, context) -> TFBossBarPacket.AddTFBossBarPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(TFBossBarPacket.UpdateTFBossBarStylePacket.TYPE, (payload, context) -> TFBossBarPacket.UpdateTFBossBarStylePacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(SetMasonJarItemPacket.TYPE, (payload, context) -> SetMasonJarItemPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(SyncQuestsPacket.TYPE, (payload, context) -> SyncQuestsPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(TravellersWingsStatePacket.TYPE, (payload, context) -> TravellersWingsStatePacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(CreatePortalItemEmitterPacket.TYPE, (payload, context) -> CreatePortalItemEmitterPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(GogglesZoomPacket.TYPE, (payload, context) -> GogglesZoomPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(GradualGlidePacket.TYPE, (payload, context) -> GradualGlidePacket.handle(payload, PayloadContext.ofClient(context)));

		CustomUnbakedBlockStateModel.register(TFCommon.prefix("connected_texture_block"), UnbakedConnectedTextureModel.MAP_CODEC);
		CustomUnbakedBlockStateModel.register(TFCommon.prefix("force_field"), UnbakedForceFieldBlockStateModel.MAP_CODEC);
		CustomUnbakedBlockStateModel.register(TFCommon.prefix("giant_block"), UnbakedGiantBlockStateModel.MAP_CODEC);
		CustomUnbakedBlockStateModel.register(TFCommon.prefix("noise_varying"), UnbakedNoiseVaryingBlockStateModel.MAP_CODEC);
		CustomUnbakedBlockStateModel.register(TFCommon.prefix("plant_patch"), UnbakedPlantPatchBlockStateModel.MAP_CODEC);

		ItemModels.ID_MAPPER.put(TFCommon.prefix("travellers_gear"), TravellersGearItemModel.Unbaked.MAP_CODEC);
		ItemModels.ID_MAPPER.put(TFCommon.prefix("trollsteinn"), TrollsteinnItemModel.Unbaked.MAP_CODEC);
		ItemModels.ID_MAPPER.put(TFCommon.prefix("animated_item_model"), AnimatedItemModel.Unbaked.MAP_CODEC);
		ItemModels.ID_MAPPER.put(TFCommon.prefix("emissive_item_model"), EmissiveItemModel.Unbaked.MAP_CODEC);

		ConditionalItemModelProperties.ID_MAPPER.put(TFCommon.prefix("moonworm_queen_pulse"), MoonwormQueenPulse.TYPE);
		ConditionalItemModelProperties.ID_MAPPER.put(TFCommon.prefix("ore_meter_flash"), OreMeterFlash.TYPE);

		RangeSelectItemModelProperties.ID_MAPPER.put(TFCommon.prefix("potion_flask_dosage"), PotionFlaskDosage.TYPE);
		RangeSelectItemModelProperties.ID_MAPPER.put(TFCommon.prefix("potion_flask_damage"), PotionFlaskDamage.TYPE);
		RangeSelectItemModelProperties.ID_MAPPER.put(TFCommon.prefix("moon_dial_phase"), MoonDialPhaseProperty.MAP_CODEC);

		SelectItemModelProperties.ID_MAPPER.put(TFCommon.prefix("experiment_115_variant"), Experiment115Type.TYPE);

		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("candelabra"), CandelabraSpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("cicada"), CicadaSpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("firefly"), FireflySpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("keepsake_casket"), KeepsakeCasketSpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("knightmetal_shield"), KnightmetalShieldSpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("mason_jar"), MasonJarSpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("moonworm"), MoonwormSpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("mystic_crown"), MysticCrownSpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("skull_candle"), SkullCandleSpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("skull_chest"), SkullChestSpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("trophy"), TrophySpecialRenderer.Unbaked.MAP_CODEC);
		SpecialModelRenderers.ID_MAPPER.put(TFCommon.prefix("brazier"), BrazierSpecialRenderer.Unbaked.MAP_CODEC);

		AtlasRegistry.register(new AtlasManager.AtlasConfig(MagicPaintingAtlasInfo.ATLAS_LOCATION, MagicPaintingAtlasInfo.ATLAS_INFO_LOCATION, false));

		ResourceLoader.get(PackType.CLIENT_RESOURCES).registerReloadListener(TFCommon.prefix("texture_generator"), TextureGeneratorReloadListener.INSTANCE);
		ResourceLoader.get(PackType.CLIENT_RESOURCES).registerReloadListener(TFCommon.prefix("armor_cache"), new TFArmorRenderer.ResourceReloadListener());

		MenuScreens.register(TFMenuTypes.UNCRAFTING.value(), UncraftingScreen::new);

		EntityRenderers.register(TFEntities.BOAR.value(), BoarRenderer::new);
		EntityRenderers.register(TFEntities.BIGHORN_SHEEP.value(), BighornRenderer::new);
		EntityRenderers.register(TFEntities.DEER.value(), DeerRenderer::new);
		EntityRenderers.register(TFEntities.REDCAP.value(), RedcapRenderer::new);
		EntityRenderers.register(TFEntities.SKELETON_DRUID.value(), SkeletonDruidRenderer::new);
		EntityRenderers.register(TFEntities.HOSTILE_WOLF.value(), HostileWolfRenderer::new);
		EntityRenderers.register(TFEntities.WRAITH.value(), WraithRenderer::new);
		EntityRenderers.register(TFEntities.HYDRA.value(), HydraRenderer::new);
		EntityRenderers.register(TFEntities.LICH.value(), LichRenderer::new);
		EntityRenderers.register(TFEntities.PENGUIN.value(), m -> new BirdRenderer<>(m, new PenguinModel(m.bakeLayer(TFModelLayers.PENGUIN)), new PenguinModel(m.bakeLayer(TFModelLayers.PENGUIN_BABY)), 0.375F, "penguin.png"));
		EntityRenderers.register(TFEntities.LICH_MINION.value(), LichMinionRenderer::new);
		EntityRenderers.register(TFEntities.LOYAL_ZOMBIE.value(), LoyalZombieRenderer::new);
		EntityRenderers.register(TFEntities.TINY_BIRD.value(), TinyBirdRenderer::new);
		EntityRenderers.register(TFEntities.SQUIRREL.value(), SquirrelRenderer::new);
		EntityRenderers.register(TFEntities.DWARF_RABBIT.value(), BunnyRenderer::new);
		EntityRenderers.register(TFEntities.RAVEN.value(), m -> new BirdRenderer<>(m, new RavenModel(m.bakeLayer(TFModelLayers.RAVEN)), 0.3F, "raven.png"));
		EntityRenderers.register(TFEntities.QUEST_RAM.value(), QuestRamRenderer::new);
		EntityRenderers.register(TFEntities.KOBOLD.value(), KoboldRenderer::new);
		EntityRenderers.register(TFEntities.MOSQUITO_SWARM.value(), MosquitoSwarmRenderer::new);
		EntityRenderers.register(TFEntities.DEATH_TOME.value(), DeathTomeRenderer::new);
		EntityRenderers.register(TFEntities.MINOTAUR.value(), MinotaurRenderer::new);
		EntityRenderers.register(TFEntities.MINOSHROOM.value(), MinoshroomRenderer::new);
		EntityRenderers.register(TFEntities.FIRE_BEETLE.value(), FireBeetleRenderer::new);
		EntityRenderers.register(TFEntities.SLIME_BEETLE.value(), SlimeBeetleRenderer::new);
		EntityRenderers.register(TFEntities.PINCH_BEETLE.value(), PinchBeetleRenderer::new);
		EntityRenderers.register(TFEntities.MIST_WOLF.value(), MistWolfRenderer::new);
		EntityRenderers.register(TFEntities.CARMINITE_GHASTLING.value(), m -> new TFGhastRenderer<>(m, new TFGhastModel<>(m.bakeLayer(TFModelLayers.CARMINITE_GHASTLING)), 0.625F));
		EntityRenderers.register(TFEntities.CARMINITE_GOLEM.value(), CarminiteGolemRenderer::new);
		EntityRenderers.register(TFEntities.TOWERWOOD_BORER.value(), TowerwoodBorerRenderer::new);
		EntityRenderers.register(TFEntities.CARMINITE_GHASTGUARD.value(), CarminiteGhastRenderer::new);
		EntityRenderers.register(TFEntities.UR_GHAST.value(), UrGhastRenderer::new);
		EntityRenderers.register(TFEntities.BLOCKCHAIN_GOBLIN.value(), BlockChainGoblinRenderer::new);
		EntityRenderers.register(TFEntities.UPPER_GOBLIN_KNIGHT.value(), UpperGoblinKnightRenderer::new);
		EntityRenderers.register(TFEntities.LOWER_GOBLIN_KNIGHT.value(), LowerGoblinKnightRenderer::new);
		EntityRenderers.register(TFEntities.HELMET_CRAB.value(), HelmetCrabRenderer::new);
		EntityRenderers.register(TFEntities.KNIGHT_PHANTOM.value(), KnightPhantomRenderer::new);
		EntityRenderers.register(TFEntities.NAGA.value(), NagaRenderer::new);
		EntityRenderers.register(TFEntities.SWARM_SPIDER.value(), m -> new TFSpiderRenderer<>(m, 0.25F, "swarmspider.png", 0.5F));
		EntityRenderers.register(TFEntities.KING_SPIDER.value(), m -> new TFSpiderRenderer<>(m, 1.25F, "kingspider.png", 1.9F));
		EntityRenderers.register(TFEntities.CARMINITE_BROODLING.value(), m -> new TFSpiderRenderer<>(m, 0.6F, "towerbroodling.png", 0.7F));
		EntityRenderers.register(TFEntities.HEDGE_SPIDER.value(), m -> new TFSpiderRenderer<>(m, 0.8F, "hedgespider.png", 1.0F));
		EntityRenderers.register(TFEntities.REDCAP_SAPPER.value(), RedcapSapperRenderer::new);
		EntityRenderers.register(TFEntities.MAZE_SLIME.value(), MazeSlimeRenderer::new);
		EntityRenderers.register(TFEntities.YETI.value(), YetiRenderer::new);
		EntityRenderers.register(TFEntities.PROTECTION_BOX.value(), ProtectionBoxRenderer::new);
		EntityRenderers.register(TFEntities.MAGIC_PAINTING.value(), MagicPaintingRenderer::new);
		EntityRenderers.register(TFEntities.ALPHA_YETI.value(), AlphaYetiRenderer::new);
		EntityRenderers.register(TFEntities.WINTER_WOLF.value(), WinterWolfRenderer::new);
		EntityRenderers.register(TFEntities.SNOW_GUARDIAN.value(), SnowGuardianRenderer::new);
		EntityRenderers.register(TFEntities.STABLE_ICE_CORE.value(), StableIceCoreRenderer::new);
		EntityRenderers.register(TFEntities.UNSTABLE_ICE_CORE.value(), UnstableIceCoreRenderer::new);
		EntityRenderers.register(TFEntities.SNOW_QUEEN.value(), SnowQueenRenderer::new);
		EntityRenderers.register(TFEntities.TROLL.value(), TrollRenderer::new);
		EntityRenderers.register(TFEntities.GIANT_MINER.value(), TFGiantRenderer::new);
		EntityRenderers.register(TFEntities.ARMORED_GIANT.value(), TFGiantRenderer::new);
		EntityRenderers.register(TFEntities.ICE_CRYSTAL.value(), IceCrystalRenderer::new);
		EntityRenderers.register(TFEntities.CHAIN_BLOCK.value(), BlockChainRenderer::new);
		EntityRenderers.register(TFEntities.CUBE_OF_ANNIHILATION.value(), CubeOfAnnihilationRenderer::new);
		EntityRenderers.register(TFEntities.HARBINGER_CUBE.value(), HarbingerCubeRenderer::new);
		EntityRenderers.register(TFEntities.ADHERENT.value(), AdherentRenderer::new);
		EntityRenderers.register(TFEntities.ROVING_CUBE.value(), RovingCubeRenderer::new);
		EntityRenderers.register(TFEntities.RISING_ZOMBIE.value(), RisingZombieRenderer::new);
		EntityRenderers.register(TFEntities.PLATEAU_BOSS.value(), NoopRenderer::new);
		EntityRenderers.register(TFEntities.NATURE_BOLT.value(), ThrownItemRenderer::new);
		EntityRenderers.register(TFEntities.LICH_BOLT.value(), c -> new CustomProjectileTextureRenderer(c, TFCommon.prefix("textures/particle/twilight_orb.png"), 1.0F, true, false));
		EntityRenderers.register(TFEntities.WAND_BOLT.value(), c -> new CustomProjectileTextureRenderer(c, TFCommon.prefix("textures/particle/twilight_orb.png"), 1.0F, true, false));
		EntityRenderers.register(TFEntities.LICH_BOMB.value(), c -> new CustomProjectileTextureRenderer(c, Identifier.withDefaultNamespace("textures/item/magma_cream.png"), 1.0F, true, true));
		EntityRenderers.register(TFEntities.TOME_BOLT.value(), ThrownItemRenderer::new);
		EntityRenderers.register(TFEntities.HYDRA_MORTAR.value(), HydraMortarRenderer::new);
		EntityRenderers.register(TFEntities.SLIME_BLOB.value(), ThrownItemRenderer::new);
		EntityRenderers.register(TFEntities.MOONWORM_SHOT.value(), MoonwormShotRenderer::new);
		EntityRenderers.register(TFEntities.CHARM_EFFECT.value(), ThrownItemRenderer::new);
		EntityRenderers.register(TFEntities.THROWN_WEP.value(), ThrownWepRenderer::new);
		EntityRenderers.register(TFEntities.FALLING_ICE.value(), FallingIceRenderer::new);
		EntityRenderers.register(TFEntities.THROWN_ICE.value(), ThrownIceRenderer::new);
		EntityRenderers.register(TFEntities.THROWN_BLOCK.value(), ThrownBlockRenderer::new);
		EntityRenderers.register(TFEntities.ICE_SNOWBALL.value(), ThrownItemRenderer::new);
		EntityRenderers.register(TFEntities.SLIDER.value(), SlideBlockRenderer::new);
		EntityRenderers.register(TFEntities.SEEKER_ARROW.value(), DefaultArrowRenderer::new);
		EntityRenderers.register(TFEntities.ICE_ARROW.value(), DefaultArrowRenderer::new);
		EntityRenderers.register(TFEntities.TWILIGHT_OAK_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.TWILIGHT_OAK_BOAT));
		EntityRenderers.register(TFEntities.TWILIGHT_OAK_CHEST_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.TWILIGHT_OAK_CHEST_BOAT));
		EntityRenderers.register(TFEntities.CANOPY_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.CANOPY_BOAT));
		EntityRenderers.register(TFEntities.CANOPY_CHEST_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.CANOPY_CHEST_BOAT));
		EntityRenderers.register(TFEntities.MANGROVE_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.MANGROVE_BOAT));
		EntityRenderers.register(TFEntities.MANGROVE_CHEST_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.MANGROVE_CHEST_BOAT));
		EntityRenderers.register(TFEntities.DARK_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.DARK_BOAT));
		EntityRenderers.register(TFEntities.DARK_CHEST_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.DARK_CHEST_BOAT));
		EntityRenderers.register(TFEntities.TIME_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.TIME_BOAT));
		EntityRenderers.register(TFEntities.TIME_CHEST_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.TIME_CHEST_BOAT));
		EntityRenderers.register(TFEntities.TRANSFORMATION_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.TRANSFORMATION_BOAT));
		EntityRenderers.register(TFEntities.TRANSFORMATION_CHEST_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.TRANSFORMATION_CHEST_BOAT));
		EntityRenderers.register(TFEntities.MINING_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.MINING_BOAT));
		EntityRenderers.register(TFEntities.MINING_CHEST_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.MINING_CHEST_BOAT));
		EntityRenderers.register(TFEntities.SORTING_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.SORTING_BOAT));
		EntityRenderers.register(TFEntities.SORTING_CHEST_BOAT.value(), context -> new BoatRenderer(context, TFModelLayers.SORTING_CHEST_BOAT));

		BlockEntityRenderers.register(TFBlockEntities.FIREFLY.value(), FireflyRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.CICADA.value(), CicadaRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.MOONWORM.value(), MoonwormRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.TROPHY.value(), TrophyRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.TF_CHEST.value(), TFChestRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.TF_TRAPPED_CHEST.value(), TFChestRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.SKULL_CHEST.value(), SkullChestRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.KEEPSAKE_CASKET.value(), KeepsakeCasketRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.SKULL_CANDLE.value(), SkullCandleRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.REACTOR_DEBRIS.value(), ReactorDebrisRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.RED_THREAD.value(), RedThreadRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.CANDELABRA.value(), CandelabraRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.JAR.value(), JarRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.MASON_JAR.value(), JarRenderer.MasonJarRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.OMINOUS_CANDLE.value(), OminousCandleRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.SINISTER_SPAWNER.value(), SinisterSpawnerRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.BRAZIER.value(), BrazierRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.DRYING_RACK.value(), DryingRackRenderer::new);

		ModelLayerRegistry.registerModelLayer(TFModelLayers.ARCTIC_ARMOR_INNER, () -> LayerDefinition.create(ArcticArmorModel.addPieces(LayerDefinitions.INNER_ARMOR_DEFORMATION), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.ARCTIC_ARMOR_OUTER, () -> LayerDefinition.create(ArcticArmorModel.addPieces(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.FIERY_ARMOR_INNER, () -> LayerDefinition.create(FieryArmorModel.createMesh(LayerDefinitions.INNER_ARMOR_DEFORMATION, 0.0F), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.FIERY_ARMOR_OUTER, () -> LayerDefinition.create(FieryArmorModel.createMesh(LayerDefinitions.OUTER_ARMOR_DEFORMATION, 0.0F), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TRAVELLERS_ARMOR_HELMET, () -> LayerDefinition.create(TravellersGearModels.addGogglePieces(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TRAVELLERS_ARMOR_CHEST_GLOVES, () -> LayerDefinition.create(TravellersGearModels.addGlovePieces(new CubeDeformation(0.295F), false), 64, 32)); // TODO: reduce to 0.25F (+ dx?) without z-fighting in the player's inventory view
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TRAVELLERS_ARMOR_CHEST_GLOVES_SLIM, () -> LayerDefinition.create(TravellersGearModels.addGlovePieces(new CubeDeformation(0.295F), true), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TRAVELLERS_ARMOR_LEGGINGS, () -> TravellersWingsModel.createLayer(0.25F));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TRAVELLERS_ARMOR_BOOTS, () -> LayerDefinition.create(TravellersGearModels.addBootPieces(new CubeDeformation(0.5F)), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.KNIGHTMETAL_ARMOR_INNER, () -> LayerDefinition.create(KnightmetalArmorModel.addPieces(LayerDefinitions.INNER_ARMOR_DEFORMATION), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.KNIGHTMETAL_ARMOR_OUTER, () -> LayerDefinition.create(KnightmetalArmorModel.addPieces(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.PHANTOM_ARMOR_INNER, () -> LayerDefinition.create(PhantomArmorModel.addPieces(LayerDefinitions.INNER_ARMOR_DEFORMATION), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.PHANTOM_ARMOR_OUTER, () -> LayerDefinition.create(PhantomArmorModel.addPieces(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.YETI_ARMOR_INNER, () -> LayerDefinition.create(YetiArmorModel.addPieces(LayerDefinitions.INNER_ARMOR_DEFORMATION), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.YETI_ARMOR_OUTER, () -> LayerDefinition.create(YetiArmorModel.addPieces(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.ALPHA_YETI_TROPHY, AlphaYetiModel::createTrophy);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.HYDRA_TROPHY, HydraHeadModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.KNIGHT_PHANTOM_TROPHY, KnightPhantomModel::createTrophy);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.LICH_TROPHY, LichModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MINOSHROOM_TROPHY, MinoshroomModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.NAGA_TROPHY, NagaModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.QUEST_RAM_TROPHY, QuestRamModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SNOW_QUEEN_TROPHY, SnowQueenModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.UR_GHAST_TROPHY, UrGhastModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.ADHERENT, AdherentModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.ALPHA_YETI, AlphaYetiModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.ARMORED_GIANT, () -> LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.BIGHORN_SHEEP, BighornModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.BIGHORN_SHEEP_BABY, () -> BighornModel.create().apply(BighornModel.BABY_TRANSFORMER));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.BIGHORN_SHEEP_BABY_WOOL, () -> SheepFurModel.createFurLayer().apply(BighornModel.BABY_TRANSFORMER));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.BLOCKCHAIN_GOBLIN, BlockChainGoblinModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.BOAR, BoarModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.BOAR_BABY, () -> BoarModel.create().apply(PigModel.BABY_TRANSFORMER));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.BUNNY, BunnyModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.BUNNY_BABY, () -> BunnyModel.create().apply(BunnyModel.BABY_TRANSFORMER));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.CARMINITE_BROODLING, SpiderModel::createSpiderBodyLayer);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.CARMINITE_GOLEM, CarminiteGolemModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.CARMINITE_GHASTGUARD, TFGhastModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.CARMINITE_GHASTLING, TFGhastModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.CHAIN, ChainModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.CUBE_OF_ANNIHILATION, CubeOfAnnihilationModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.DEATH_TOME, DeathTomeModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.DEER, DeerModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.DEER_BABY, () -> DeerModel.create().apply(DeerModel.BABY_TRANSFORMER));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.FIRE_BEETLE, FireBeetleModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.GIANT_MINER, () -> LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.HARBINGER_CUBE, HarbingerCubeModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.HEDGE_SPIDER, SpiderModel::createSpiderBodyLayer);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.HELMET_CRAB, HelmetCrabModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.HOSTILE_WOLF, () -> LayerDefinition.create(AdultWolfModel.createBodyLayer(CubeDeformation.NONE), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.HYDRA_HEAD, HydraHeadModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.HYDRA, HydraModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.HYDRA_MORTAR, HydraMortarModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.HYDRA_NECK, HydraNeckModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.ICE_CRYSTAL, IceCrystalModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.KING_SPIDER, SpiderModel::createSpiderBodyLayer);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.KNIGHT_PHANTOM, KnightPhantomModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.KOBOLD, KoboldModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.LICH_MINION, () -> LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 64, 64));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.LICH, LichModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.LOWER_GOBLIN_KNIGHT, LowerGoblinKnightModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.LOYAL_ZOMBIE, () -> LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 64, 64));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.LOYAL_ZOMBIE_BABY, () -> BabyZombieModel.createBodyLayer(CubeDeformation.NONE));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MAZE_SLIME, SlimeModel::createInnerBodyLayer);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MAZE_SLIME_OUTER, SlimeModel::createOuterBodyLayer);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MINOSHROOM, MinoshroomModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MINOTAUR, MinotaurModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MIST_WOLF, () -> LayerDefinition.create(AdultWolfModel.createBodyLayer(CubeDeformation.NONE), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MOSQUITO_SWARM, MosquitoSwarmModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.NAGA, NagaModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.NAGA_BODY, NagaModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.NOOP, () -> LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 0, 0));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.PENGUIN, PenguinModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.PENGUIN_BABY, () -> PenguinModel.create().apply(PenguinModel.BABY_TRANSFORMER));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.PINCH_BEETLE, PinchBeetleModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.PROTECTION_BOX, () -> LayerDefinition.create(ProtectionBoxModel.createMesh(), 16, 16));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.QUEST_RAM, QuestRamModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.RAVEN, RavenModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.REDCAP, RedcapModel::create);
		ArmorModelSet<LayerDefinition> redcapArmor = RedcapModel.createArmorLayerSet();
		ModelLayerRegistry.registerModelLayer(TFModelLayers.REDCAP_ARMOR.head(), redcapArmor::head);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.REDCAP_ARMOR.chest(), redcapArmor::chest);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.REDCAP_ARMOR.legs(), redcapArmor::legs);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.REDCAP_ARMOR.feet(), redcapArmor::feet);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.RISING_ZOMBIE, () -> LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 64, 64));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.ROVING_CUBE, CubeOfAnnihilationModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SKELETON_DRUID, SkeletonDruidModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SKELETON_DRUID_BABY, () -> SkeletonDruidModel.create().apply(HumanoidModel.BABY_TRANSFORMER));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SLIME_BEETLE, SlimeBeetleModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SLIME_BEETLE_TAIL, SlimeBeetleModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SNOW_QUEEN, SnowQueenModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.CHAIN_BLOCK, SpikeBlockModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SQUIRREL, SquirrelModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.STABLE_ICE_CORE, StableIceCoreModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SWARM_SPIDER, SpiderModel::createSpiderBodyLayer);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TINY_BIRD, TinyBirdModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TOWERWOOD_BORER, SilverfishModel::createBodyLayer);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TROLL, TrollModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.UNSTABLE_ICE_CORE, UnstableIceCoreModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.UPPER_GOBLIN_KNIGHT, UpperGoblinKnightModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.UR_GHAST, UrGhastModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.WINTER_WOLF, () -> LayerDefinition.create(AdultWolfModel.createBodyLayer(CubeDeformation.NONE), 64, 32));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.WRAITH, WraithModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.YETI, YetiModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.CICADA, CicadaModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.FIREFLY, FireflyModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.KEEPSAKE_CASKET, () -> KeepsakeCasketModel.create(true));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SKULL_CHEST, () -> KeepsakeCasketModel.create(false));
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MOONWORM, MoonwormModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.BRAZIER, BrazierModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.RED_THREAD, RedThreadModel::create);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.KNIGHTMETAL_SHIELD, KnightmetalShieldModel::create);
		LayerDefinition boatModel = BoatModel.createBoatModel();
		LayerDefinition chestBoatModel = BoatModel.createChestBoatModel();
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TWILIGHT_OAK_BOAT, () -> boatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TWILIGHT_OAK_CHEST_BOAT, () -> chestBoatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.CANOPY_BOAT, () -> boatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.CANOPY_CHEST_BOAT, () -> chestBoatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MANGROVE_BOAT, () -> boatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MANGROVE_CHEST_BOAT, () -> chestBoatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.DARK_BOAT, () -> boatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.DARK_CHEST_BOAT, () -> chestBoatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TIME_BOAT, () -> boatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TIME_CHEST_BOAT, () -> chestBoatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TRANSFORMATION_BOAT, () -> boatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.TRANSFORMATION_CHEST_BOAT, () -> chestBoatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MINING_BOAT, () -> boatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.MINING_CHEST_BOAT, () -> chestBoatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SORTING_BOAT, () -> boatModel);
		ModelLayerRegistry.registerModelLayer(TFModelLayers.SORTING_CHEST_BOAT, () -> chestBoatModel);

		ParticleProviderRegistry.getInstance().register(TFParticleType.LARGE_FLAME.value(), LargeFlameParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.LEAF_RUNE.value(), LeafRuneParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.BOSS_TEAR.value(), new GhastTearParticle.Factory());
		ParticleProviderRegistry.getInstance().register(TFParticleType.GHAST_TRAP.value(), GhastTrapParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.PROTECTION.value(), ProtectionParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.SNOW.value(), SnowParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.SNOW_GUARDIAN.value(), SnowGuardianParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.SNOW_WARNING.value(), SnowWarningParticle.SimpleFactory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.EXTENDED_SNOW_WARNING.value(), SnowWarningParticle.ExtendedFactory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.ICE_BEAM.value(), IceBeamParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.ANNIHILATE.value(), AnnihilateParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.PERFECT_DODGE.value(), PerfectDodgeParticle.Provider::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.DOUBLE_JUMP.value(), DoubleJumpParticle.Provider::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.HUGE_SMOKE.value(), SmokeScaleParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.FIREFLY.value(), FireflyParticle.StationaryProvider::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.WANDERING_FIREFLY.value(), FireflyParticle.WanderingProvider::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.PARTICLE_SPAWNER_FIREFLY.value(), FireflyParticle.ParticleSpawnerProvider::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.FALLEN_LEAF.value(), LeafParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.DIM_FLAME.value(), FlameParticle.SmallFlameProvider::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.OMINOUS_FLAME.value(), FlameParticle.SmallFlameProvider::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.SORTING_PARTICLE.value(), SortingParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.TRANSFORMATION_PARTICLE.value(), TransformationParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.LOG_CORE_PARTICLE.value(), LogCoreParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.CLOUD_PUFF.value(), CloudPuffParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.DRYING_RACK.value(), DryingRackParticle.Provider::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.MAGIC_EFFECT.value(), MagicEffectParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.ANGRY_LICH.value(), AngryLichParticle.Factory::new);
		ParticleProviderRegistry.getInstance().register(TFParticleType.TWILIGHT_ORB.value(), (FabricSpriteSet sprite) -> new CustomTextureParticle.Factory(sprite, true));
		ParticleProviderRegistry.getInstance().register(TFParticleType.SHIELD_BREAK.value(), CustomTextureParticle.ShieldBreak::new);

		PictureInPictureRendererRegistry.register(_ -> new GuiBlockRenderer());
		PictureInPictureRendererRegistry.register(_ -> new GuiMapRenderer());

		RenderPipelines.register(TFRenderPipelines.AURORA);

		LivingEntityRenderLayerRegistrationCallback.EVENT.register((_, renderer, registrationHelper, context) -> {
			if (!bakedMultiPartRenderers) {
				BakedMultiPartRenderers.bakeMultiPartRenderers(context);
				bakedMultiPartRenderers = true;
			}
			registrationHelper.register(new ShieldLayer(renderer));
			registrationHelper.register(new IceLayer(renderer));
		});

		ItemComponentTooltipProviderRegistry.addLast(TFDataComponents.SKULL_CANDLES.value());

		ClientTooltipComponentCallback.EVENT.register(component -> switch (component) {
			case PotionFlaskItem.Tooltip tooltip -> new PotionFlaskTooltipComponent(tooltip);
			case TravellersArmorBeltItem.Tooltip tooltip -> new TravellersBeltTooltipComponent(tooltip);
			case TravellersGogglesItem.Tooltip tooltip -> new ItemDisplayTooltipComponent(tooltip);
			default -> null;
		});

		ArmorRenderer.register(
			context -> new TFSimpleArmorRenderer(context, FieryArmorModel::new, TFModelLayers.ARCTIC_ARMOR_INNER, TFModelLayers.ARCTIC_ARMOR_OUTER),
			TFItems.ARCTIC_HELMET.value(), TFItems.ARCTIC_CHESTPLATE.value(), TFItems.ARCTIC_LEGGINGS.value(), TFItems.ARCTIC_BOOTS.value()
		);
		ArmorRenderer.register(
			context -> new TFSimpleArmorRenderer(context, FieryArmorModel::new, TFModelLayers.FIERY_ARMOR_INNER, TFModelLayers.FIERY_ARMOR_OUTER),
			TFItems.FIERY_HELMET.value(), TFItems.FIERY_CHESTPLATE.value(), TFItems.FIERY_LEGGINGS.value(), TFItems.FIERY_BOOTS.value()
		);
		ArmorRenderer.register(
			TravellersArmorRenderer::new,
			TFItems.TRAVELLERS_GOGGLES.value(), TFItems.TRAVELLERS_VEST.value(), TFItems.TRAVELLERS_GLOVES.value(), TFItems.TRAVELLERS_WINGS.value(), TFItems.TRAVELLERS_BELT.value(), TFItems.TRAVELLERS_BOOTS.value()
		);
		ArmorRenderer.register(
			context -> new TFSimpleArmorRenderer(context, TFArmorModel::new, TFModelLayers.KNIGHTMETAL_ARMOR_INNER, TFModelLayers.KNIGHTMETAL_ARMOR_OUTER),
			TFItems.KNIGHTMETAL_HELMET.value(), TFItems.KNIGHTMETAL_CHESTPLATE.value(), TFItems.KNIGHTMETAL_LEGGINGS.value(), TFItems.KNIGHTMETAL_BOOTS.value()
		);
		ArmorRenderer.register(
			context -> new TFSimpleArmorRenderer(context, TFArmorModel::new, TFModelLayers.PHANTOM_ARMOR_INNER, TFModelLayers.PHANTOM_ARMOR_OUTER),
			TFItems.PHANTOM_HELMET.value(), TFItems.PHANTOM_CHESTPLATE.value()
		);
		ArmorRenderer.register(
			context -> new TFSimpleArmorRenderer(context, YetiArmorModel::new, TFModelLayers.YETI_ARMOR_INNER, TFModelLayers.YETI_ARMOR_OUTER),
			TFItems.YETI_HELMET.value(), TFItems.YETI_CHESTPLATE.value(), TFItems.YETI_LEGGINGS.value(), TFItems.YETI_BOOTS.value()
		);

		ModelLoadingPlugin.register(pluginContext -> {
			pluginContext.addModel(
				ShieldLayer.SHIELD_MODEL,
				new SimpleUnbakedExtraModel<>(
					ShieldLayer.LOC,
					(resolvedModel, modelBaker) -> resolvedModel.bakeTopGeometry(resolvedModel.getTopTextureSlots(), modelBaker, BlockModelRotation.IDENTITY)
				)
			);

			pluginContext.addModel(
				JarRenderer.JAR_MODEL,
				new SimpleUnbakedExtraModel<>(
					JarRenderer.JAR_MODEL_LOCATION,
					(_, modelBaker) -> SimpleModelWrapper.bake(modelBaker, JarRenderer.JAR_MODEL_LOCATION, BlockModelRotation.IDENTITY)
				)
			);

			for (JarRenderer.LidResource lid : JarRenderer.LID_LOCATION_LIST.get()) {
				ExtraModelKey<BlockStateModelPart> key = JarRenderer.LIDS.get().get(lid.lid());
				if (key != null) {
					pluginContext.addModel(
						key,
						new SimpleUnbakedExtraModel<>(
							lid.modelLocation(),
							(_, modelBaker) -> SimpleModelWrapper.bake(modelBaker, lid.modelLocation(), BlockModelRotation.IDENTITY)
						)
					);
				}
			}
		});

		TFMapDecorationRendererManager.addRenderer(MapDecorationTypes.PLAYER.value(), new MagicMapPlayerIconRenderer());
		TFMapDecorationRendererManager.addRenderer(TFMapDecorations.QUEST_GROVE.value(), new ConqueredMapIconRenderer());
		TFMapDecorationRendererManager.addRenderer(TFMapDecorations.NAGA_COURTYARD.value(), new ConqueredMapIconRenderer());
		TFMapDecorationRendererManager.addRenderer(TFMapDecorations.LICH_TOWER.value(), new ConqueredMapIconRenderer());
		TFMapDecorationRendererManager.addRenderer(TFMapDecorations.LABYRINTH.value(), new ConqueredMapIconRenderer());
		TFMapDecorationRendererManager.addRenderer(TFMapDecorations.HYDRA_LAIR.value(), new ConqueredMapIconRenderer());
		TFMapDecorationRendererManager.addRenderer(TFMapDecorations.KNIGHT_STRONGHOLD.value(), new ConqueredMapIconRenderer());
		TFMapDecorationRendererManager.addRenderer(TFMapDecorations.DARK_TOWER.value(), new ConqueredMapIconRenderer());
		TFMapDecorationRendererManager.addRenderer(TFMapDecorations.YETI_LAIR.value(), new ConqueredMapIconRenderer());
		TFMapDecorationRendererManager.addRenderer(TFMapDecorations.AURORA_PALACE.value(), new ConqueredMapIconRenderer());
		TFMapDecorationRendererManager.addRenderer(TFMapDecorations.FINAL_CASTLE.value(), new ConqueredMapIconRenderer());

		TFRenderStateExtensions.addMap(new MagicMapPlayerIconRenderer());
		ConqueredMapIconRenderer conquered = new ConqueredMapIconRenderer();
		TFRenderStateExtensions.addDecoration(TFMapDecorations.QUEST_GROVE.unwrapKey().orElseThrow(), conquered);
		TFRenderStateExtensions.addDecoration(TFMapDecorations.NAGA_COURTYARD.unwrapKey().orElseThrow(), conquered);
		TFRenderStateExtensions.addDecoration(TFMapDecorations.LICH_TOWER.unwrapKey().orElseThrow(), conquered);
		TFRenderStateExtensions.addDecoration(TFMapDecorations.LABYRINTH.unwrapKey().orElseThrow(), conquered);
		TFRenderStateExtensions.addDecoration(TFMapDecorations.HYDRA_LAIR.unwrapKey().orElseThrow(), conquered);
		TFRenderStateExtensions.addDecoration(TFMapDecorations.KNIGHT_STRONGHOLD.unwrapKey().orElseThrow(), conquered);
		TFRenderStateExtensions.addDecoration(TFMapDecorations.DARK_TOWER.unwrapKey().orElseThrow(), conquered);
		TFRenderStateExtensions.addDecoration(TFMapDecorations.YETI_LAIR.unwrapKey().orElseThrow(), conquered);
		TFRenderStateExtensions.addDecoration(TFMapDecorations.AURORA_PALACE.unwrapKey().orElseThrow(), conquered);
		TFRenderStateExtensions.addDecoration(TFMapDecorations.FINAL_CASTLE.unwrapKey().orElseThrow(), conquered);

		TFRenderStateExtensions.addEntity(new TypeToken<LivingEntityRenderer<LivingEntity, LivingEntityRenderState, ?>>() {}, (LivingEntity living, LivingEntityRenderState state) -> {
			state.setData(ShieldLayer.SHIELD_COUNT_KEY, ShieldLayer.getShieldCount(living));

			if (living.getItemBySlot(EquipmentSlot.LEGS).has(TFDataComponents.TRAVELLERS_HAS_WINGS.value())) {
				TravellersWingsModel.WingsPose wingsPose = TravellersWingsModel.advanceAnimation(
					living.getAttachedOrCreate(TFDataAttachments.TRAVELLERS_WINGS_ANIM),
					living.getAttachedOrCreate(TFDataAttachments.TRAVELLERS_WINGS),
					state.ageInTicks,
					state.walkAnimationSpeed
				);
				state.setData(TravellersWingsModel.WINGS_POSE_KEY, wingsPose);
			}

			AttributeInstance speed = living.getAttribute(Attributes.MOVEMENT_SPEED);
			if (speed == null)
				return;

			AttributeModifier frost = speed.getModifier(FrostedEffect.MOVEMENT_SPEED_MODIFIER);
			if (frost == null)
				return;

			state.setData(IceLayer.FROST_COUNT_KEY, frost.amount());
			state.setData(IceLayer.FROST_ID_KEY, living.getId());
		});

		ClientEntityEvents.ENTITY_LOAD.register((entity, world) -> {
			if (entity.twilightforest$isMultipartEntity()) {
				PartEntity<?>[] parts = entity.twilightforest$getParts();
				if (parts != null) {
					for (PartEntity<?> part : parts) {
						world.twilightforest$getPartEntityMap().put(part.getId(), part);
					}
				}
			}
		});
		ClientEntityEvents.ENTITY_UNLOAD.register((entity, world) -> {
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
}
