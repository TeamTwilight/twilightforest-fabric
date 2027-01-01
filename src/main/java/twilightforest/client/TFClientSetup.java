package twilightforest.client;

import com.ibm.icu.text.RuleBasedNumberFormat;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.SplashRenderer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.SilverfishModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.util.LazyLoadedValue;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.client.event.*;
import twilightforest.TwilightForestMod;
import twilightforest.client.model.TFModelLayers;
import twilightforest.client.model.armor.FieryArmorModel;
import twilightforest.client.model.armor.TFArmorModel;
import twilightforest.client.model.armor.YetiArmorModel;
import twilightforest.client.model.entity.*;
import twilightforest.client.model.entity.newmodels.*;
import twilightforest.client.particle.*;
import twilightforest.client.renderer.entity.*;
import twilightforest.client.renderer.entity.newmodels.*;
import twilightforest.client.renderer.tileentity.*;
import twilightforest.config.TFConfig;
import twilightforest.entity.TFPart;
import twilightforest.entity.boss.HydraHead;
import twilightforest.entity.boss.HydraNeck;
import twilightforest.entity.boss.NagaSegment;
import twilightforest.entity.boss.SnowQueenIceShield;
import twilightforest.fabric.common.PayloadContext;
import twilightforest.init.*;
import twilightforest.network.*;
import twilightforest.util.ArmorRenderingUtil;
import twilightforest.util.TFWoodTypes;

import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;

public class TFClientSetup {

	public static boolean optifinePresent = false;

	public static void init() {
		TFShaders.init();
		TFBlocks.BEWLR_BLOCKS.forEach(itemLike -> BuiltinItemRendererRegistry.INSTANCE.register(itemLike, ISTER.INSTANCE.get()));
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.NAGA_TROPHY, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.LICH_TROPHY, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.MINOSHROOM_TROPHY, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.HYDRA_TROPHY, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.KNIGHT_PHANTOM_TROPHY, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.UR_GHAST_TROPHY, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.ALPHA_YETI_TROPHY, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.SNOW_QUEEN_TROPHY, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.QUEST_RAM_TROPHY, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.ZOMBIE_SKULL_CANDLE, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.SKELETON_SKULL_CANDLE, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.WITHER_SKELETON_SKULL_CANDLE, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.CREEPER_SKULL_CANDLE, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.PLAYER_SKULL_CANDLE, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.PIGLIN_SKULL_CANDLE, ISTER.INSTANCE.get());
		BuiltinItemRendererRegistry.INSTANCE.register(TFItems.KNIGHTMETAL_SHIELD, ISTER.INSTANCE.get());
		ArmorRenderer.register(
			(matrices, vertexConsumers, stack, entity, slot, light, contextModel) -> {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(slot == EquipmentSlot.LEGS ? TFModelLayers.YETI_ARMOR_INNER : TFModelLayers.YETI_ARMOR_OUTER);
				YetiArmorModel model = new YetiArmorModel(root);
				contextModel.copyPropertiesTo(model);
				ArmorRenderingUtil.setPartVisibility(model, slot);
				ArmorRenderer.renderPart(matrices, vertexConsumers, light, stack, model, slot == EquipmentSlot.LEGS ? TwilightForestMod.getArmorTexture("yeti_layer_2") : TwilightForestMod.getArmorTexture("yeti_layer_1"));
			},
			TFItems.YETI_BOOTS, TFItems.YETI_LEGGINGS, TFItems.YETI_CHESTPLATE, TFItems.YETI_HELMET
		);
		ArmorRenderer.register(
			(matrices, vertexConsumers, stack, entity, slot, light, contextModel) -> {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(slot == EquipmentSlot.LEGS ? TFModelLayers.PHANTOM_ARMOR_INNER : TFModelLayers.PHANTOM_ARMOR_OUTER);
				TFArmorModel model = new TFArmorModel(root);
				contextModel.copyPropertiesTo(model);
				ArmorRenderingUtil.setPartVisibility(model, slot);
				ArmorRenderer.renderPart(matrices, vertexConsumers, light, stack, model, TwilightForestMod.getArmorTexture("phantom_layer_1"));
			},
			TFItems.PHANTOM_CHESTPLATE, TFItems.PHANTOM_HELMET
		);
		ArmorRenderer.register(
			(matrices, vertexConsumers, stack, entity, slot, light, contextModel) -> {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(slot == EquipmentSlot.LEGS ? TFModelLayers.FIERY_ARMOR_INNER : TFModelLayers.FIERY_ARMOR_OUTER);
				FieryArmorModel model = new FieryArmorModel(root);
				contextModel.copyPropertiesTo(model);
				ArmorRenderingUtil.setPartVisibility(model, slot);
				ArmorRenderer.renderPart(matrices, vertexConsumers, light, stack, model, slot == EquipmentSlot.LEGS ? TwilightForestMod.getArmorTexture("fiery_layer_2") : TwilightForestMod.getArmorTexture("fiery_layer_1"));
			},
			TFItems.FIERY_BOOTS, TFItems.FIERY_LEGGINGS, TFItems.FIERY_CHESTPLATE, TFItems.FIERY_HELMET
		);
		ArmorRenderer.register(
			(matrices, vertexConsumers, stack, entity, slot, light, contextModel) -> {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(slot == EquipmentSlot.LEGS ? TFModelLayers.KNIGHTMETAL_ARMOR_INNER : TFModelLayers.KNIGHTMETAL_ARMOR_OUTER);
				TFArmorModel model = new TFArmorModel(root);
				contextModel.copyPropertiesTo(model);
				ArmorRenderingUtil.setPartVisibility(model, slot);
				ArmorRenderer.renderPart(matrices, vertexConsumers, light, stack, model, slot == EquipmentSlot.LEGS ? TwilightForestMod.getArmorTexture("knightmetal_layer_2") : TwilightForestMod.getArmorTexture("knightmetal_layer_1"));
			},
			TFItems.KNIGHTMETAL_BOOTS, TFItems.KNIGHTMETAL_LEGGINGS, TFItems.KNIGHTMETAL_CHESTPLATE, TFItems.KNIGHTMETAL_HELMET
		);
	}

	public void setupPackets() {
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
		ClientPlayNetworking.registerGlobalReceiver(SyncUncraftingTableConfigPacket.TYPE, (payload, context) -> SyncUncraftingTableConfigPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(UpdateFeatherFanFallPacket.TYPE, (payload, context) -> UpdateFeatherFanFallPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(UpdateShieldPacket.TYPE, (payload, context) -> UpdateShieldPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(UpdateTFMultipartPacket.TYPE, (payload, context) -> UpdateTFMultipartPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(UpdateThrownPacket.TYPE, (payload, context) -> UpdateThrownPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(LifedrainParticlePacket.TYPE, (payload, context) -> LifedrainParticlePacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(UpdateDeathTimePacket.TYPE, (payload, context) -> UpdateDeathTimePacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(TFBossBarPacket.AddTFBossBarPacket.TYPE, (payload, context) -> TFBossBarPacket.AddTFBossBarPacket.handle(payload, PayloadContext.ofClient(context)));
		ClientPlayNetworking.registerGlobalReceiver(TFBossBarPacket.UpdateTFBossBarStylePacket.TYPE, (payload, context) -> TFBossBarPacket.UpdateTFBossBarStylePacket.handle(payload, PayloadContext.ofClient(context)));
	}

	public static class ForgeEvents {

		private static boolean firstTitleScreenShown = false;

		public static void showOptifineWarning() {
			ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
				if (firstTitleScreenShown || !(screen instanceof TitleScreen)) return;

				// Registering this resource listener earlier than the main screen will cause a crash
				// Yes, crashing happens if registered to RegisterClientReloadListenersEvent
				if (Minecraft.getInstance().getResourceManager() instanceof ReloadableResourceManager resourceManager) {
					resourceManager.registerReloadListener(ISTER.INSTANCE.get());
					TwilightForestMod.LOGGER.debug("Registered ISTER listener");
				}

				if (optifinePresent && !TFConfig.disableOptifineNagScreen) {
					Minecraft.getInstance().setScreen(new OptifineWarningScreen(screen));
				}

				firstTitleScreenShown = true;
			});
		}

		public static void customizeSplashes() {
			ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
				if (screen instanceof TitleScreen title) {
					SplashRenderer renderer = title.splash;
					if (renderer != null) {
						LocalDate date = LocalDate.now();
						if (date.getMonth() == Month.AUGUST && date.getDayOfMonth() == 19) {
							RuleBasedNumberFormat formatter = new RuleBasedNumberFormat(Locale.US, RuleBasedNumberFormat.ORDINAL);
							renderer.splash = String.format("Happy %s birthday to the Twilight Forest!", formatter.format(date.getYear() - 2011));
						}
					}
				}
			});
		}
	}

	public static void clientSetup() {
		try {
			Class.forName("net.optifine.Config");
			optifinePresent = true;
		} catch (ClassNotFoundException e) {
			optifinePresent = false;
		}

		registerWoodType(TFWoodTypes.TWILIGHT_OAK_WOOD_TYPE);
		registerWoodType(TFWoodTypes.CANOPY_WOOD_TYPE);
		registerWoodType(TFWoodTypes.MANGROVE_WOOD_TYPE);
		registerWoodType(TFWoodTypes.DARK_WOOD_TYPE);
		registerWoodType(TFWoodTypes.TIME_WOOD_TYPE);
		registerWoodType(TFWoodTypes.TRANSFORMATION_WOOD_TYPE);
		registerWoodType(TFWoodTypes.MINING_WOOD_TYPE);
		registerWoodType(TFWoodTypes.SORTING_WOOD_TYPE);

		JappaPackReloadListener.clientSetup();
	}

	private static void registerWoodType(WoodType woodType) {
		Sheets.SIGN_MATERIALS.put(woodType, Sheets.createSignMaterial(woodType));
		Sheets.HANGING_SIGN_MATERIALS.put(woodType, Sheets.createHangingSignMaterial(woodType));
	}

	public static void registerClientReloadListeners() {
		ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(JappaPackReloadListener.INSTANCE);
		MagicPaintingTextureManager.instance = new MagicPaintingTextureManager(Minecraft.getInstance().getTextureManager());
		ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(MagicPaintingTextureManager.instance);
	}

	public static void registerScreens() {
		MenuScreens.register(TFMenuTypes.UNCRAFTING.get(), UncraftingScreen::new);
	}

	public static void registerEntityRenderers() {
		BooleanSupplier jappa = JappaPackReloadListener.INSTANCE.uncachedJappaPackCheck();
		EntityRendererRegistry.register(TFEntities.BOAT.get(), m -> new TwilightBoatRenderer(m, false));
		EntityRendererRegistry.register(TFEntities.CHEST_BOAT.get(), m -> new TwilightBoatRenderer(m, true));
		EntityRendererRegistry.register(TFEntities.BOAR.get(), m -> !jappa.getAsBoolean() ? new BoarRenderer(m, new BoarModel<>(m.bakeLayer(TFModelLayers.NEW_BOAR))) : new NewBoarRenderer(m, new NewBoarModel<>(m.bakeLayer(TFModelLayers.BOAR))));
		EntityRendererRegistry.register(TFEntities.BIGHORN_SHEEP.get(), m -> new BighornRenderer(m, new NewBighornModel<>(m.bakeLayer(!jappa.getAsBoolean() ? TFModelLayers.NEW_BIGHORN_SHEEP : TFModelLayers.BIGHORN_SHEEP)), new BighornFurLayer(m.bakeLayer(TFModelLayers.BIGHORN_SHEEP_FUR)), 0.7F));
		EntityRendererRegistry.register(TFEntities.DEER.get(), m -> new TFGenericMobRenderer<>(m, !jappa.getAsBoolean() ? new DeerModel(m.bakeLayer(TFModelLayers.NEW_DEER)) : new NewDeerModel(m.bakeLayer(TFModelLayers.DEER)), 0.7F, "wilddeer.png"));
		EntityRendererRegistry.register(TFEntities.REDCAP.get(), m -> new TFBipedRenderer<>(m, !jappa.getAsBoolean() ? new RedcapModel<>(m.bakeLayer(TFModelLayers.NEW_REDCAP)) : new NewRedcapModel<>(m.bakeLayer(TFModelLayers.REDCAP)), new NewRedcapModel<>(m.bakeLayer(TFModelLayers.REDCAP_ARMOR_INNER)), new NewRedcapModel<>(m.bakeLayer(TFModelLayers.REDCAP_ARMOR_OUTER)), 0.4F, "redcap.png"));
		EntityRendererRegistry.register(TFEntities.SKELETON_DRUID.get(), m -> new TFBipedRenderer<>(m, new SkeletonDruidModel(m.bakeLayer(TFModelLayers.SKELETON_DRUID)), 0.5F, "skeletondruid.png"));
		EntityRendererRegistry.register(TFEntities.HOSTILE_WOLF.get(), HostileWolfRenderer::new);
		EntityRendererRegistry.register(TFEntities.WRAITH.get(), m -> new WraithRenderer(m, new WraithModel(m.bakeLayer(TFModelLayers.WRAITH)), 0.5F));
		EntityRendererRegistry.register(TFEntities.HYDRA.get(), m -> !jappa.getAsBoolean() ? new HydraRenderer(m, new HydraModel(m.bakeLayer(TFModelLayers.NEW_HYDRA)), 4.0F) : new NewHydraRenderer(m, new NewHydraModel(m.bakeLayer(TFModelLayers.HYDRA)), 4.0F));
		EntityRendererRegistry.register(TFEntities.LICH.get(), m -> new LichRenderer(m, new LichModel(m.bakeLayer(TFModelLayers.LICH)), 0.6F));
		EntityRendererRegistry.register(TFEntities.PENGUIN.get(), m -> new BirdRenderer<>(m, new PenguinModel(m.bakeLayer(TFModelLayers.PENGUIN)), 0.375F, "penguin.png"));
		EntityRendererRegistry.register(TFEntities.LICH_MINION.get(), m -> new TFBipedRenderer<>(m, new LichMinionModel(m.bakeLayer(TFModelLayers.LICH_MINION)), new LichMinionModel(m.bakeLayer(ModelLayers.ZOMBIE_INNER_ARMOR)), new LichMinionModel(m.bakeLayer(ModelLayers.ZOMBIE_OUTER_ARMOR)), 0.5F, "textures/entity/zombie/zombie.png"));
		EntityRendererRegistry.register(TFEntities.LOYAL_ZOMBIE.get(), m -> new TFBipedRenderer<>(m, new LoyalZombieModel(m.bakeLayer(TFModelLayers.LOYAL_ZOMBIE)), new LoyalZombieModel(m.bakeLayer(ModelLayers.ZOMBIE_INNER_ARMOR)), new LoyalZombieModel(m.bakeLayer(ModelLayers.ZOMBIE_OUTER_ARMOR)), 0.5F, "textures/entity/zombie/zombie.png"));
		EntityRendererRegistry.register(TFEntities.TINY_BIRD.get(), m -> !jappa.getAsBoolean() ? new TinyBirdRenderer(m, new TinyBirdModel(m.bakeLayer(TFModelLayers.NEW_TINY_BIRD)), 0.3F) : new NewTinyBirdRenderer(m, new NewTinyBirdModel(m.bakeLayer(TFModelLayers.TINY_BIRD)), 0.3F));
		EntityRendererRegistry.register(TFEntities.SQUIRREL.get(), m -> new TFGenericMobRenderer<>(m, !jappa.getAsBoolean() ? new SquirrelModel(m.bakeLayer(TFModelLayers.NEW_SQUIRREL)) : new NewSquirrelModel(m.bakeLayer(TFModelLayers.SQUIRREL)), 0.3F, "squirrel2.png"));
		EntityRendererRegistry.register(TFEntities.DWARF_RABBIT.get(), m -> new BunnyRenderer(m, new BunnyModel(m.bakeLayer(TFModelLayers.BUNNY)), 0.3F));
		EntityRendererRegistry.register(TFEntities.RAVEN.get(), m -> new BirdRenderer<>(m, !jappa.getAsBoolean() ? new RavenModel(m.bakeLayer(TFModelLayers.NEW_RAVEN)) : new NewRavenModel(m.bakeLayer(TFModelLayers.RAVEN)), 0.3F, "raven.png"));
		EntityRendererRegistry.register(TFEntities.QUEST_RAM.get(), m -> !jappa.getAsBoolean() ? new QuestRamRenderer(m, new QuestRamModel(m.bakeLayer(TFModelLayers.NEW_QUEST_RAM))) : new NewQuestRamRenderer(m, new NewQuestRamModel(m.bakeLayer(TFModelLayers.QUEST_RAM))));
		EntityRendererRegistry.register(TFEntities.KOBOLD.get(), m -> !jappa.getAsBoolean() ? new KoboldRenderer(m, new KoboldModel(m.bakeLayer(TFModelLayers.NEW_KOBOLD)), 0.4F, "kobold.png") : new NewKoboldRenderer(m, new NewKoboldModel(m.bakeLayer(TFModelLayers.KOBOLD)), 0.4F, "kobold.png"));
		//EntityRendererRegistry.register(TFEntities.BOGGARD.get(), m -> new RenderTFBiped<>(m, new BipedModel<>(0), 0.625F, "kobold.png"));
		EntityRendererRegistry.register(TFEntities.MOSQUITO_SWARM.get(), MosquitoSwarmRenderer::new);
		EntityRendererRegistry.register(TFEntities.DEATH_TOME.get(), m -> new TFGenericMobRenderer<>(m, new DeathTomeModel(m.bakeLayer(TFModelLayers.DEATH_TOME)), 0.3F, "textures/entity/enchanting_table_book.png"));
		EntityRendererRegistry.register(TFEntities.MINOTAUR.get(), m -> new TFBipedRenderer<>(m, !jappa.getAsBoolean() ? new MinotaurModel(m.bakeLayer(TFModelLayers.NEW_MINOTAUR)) : new NewMinotaurModel(m.bakeLayer(TFModelLayers.MINOTAUR)), 0.625F, "minotaur.png"));
		EntityRendererRegistry.register(TFEntities.MINOSHROOM.get(), m -> !jappa.getAsBoolean() ? new MinoshroomRenderer(m, new MinoshroomModel(m.bakeLayer(TFModelLayers.NEW_MINOSHROOM)), 0.625F) : new NewMinoshroomRenderer(m, new NewMinoshroomModel(m.bakeLayer(TFModelLayers.MINOSHROOM)), 0.625F));
		EntityRendererRegistry.register(TFEntities.FIRE_BEETLE.get(), m -> new TFGenericMobRenderer<>(m, !jappa.getAsBoolean() ? new FireBeetleModel(m.bakeLayer(TFModelLayers.NEW_FIRE_BEETLE)) : new NewFireBeetleModel(m.bakeLayer(TFModelLayers.FIRE_BEETLE)), 0.8F, "firebeetle.png"));
		EntityRendererRegistry.register(TFEntities.SLIME_BEETLE.get(), m -> !jappa.getAsBoolean() ? new SlimeBeetleRenderer(m, new SlimeBeetleModel(m.bakeLayer(TFModelLayers.NEW_SLIME_BEETLE)), 0.6F) : new NewSlimeBeetleRenderer(m, new NewSlimeBeetleModel(m.bakeLayer(TFModelLayers.SLIME_BEETLE)), 0.6F));
		EntityRendererRegistry.register(TFEntities.PINCH_BEETLE.get(), m -> new TFGenericMobRenderer<>(m, !jappa.getAsBoolean() ? new PinchBeetleModel(m.bakeLayer(TFModelLayers.NEW_PINCH_BEETLE)) : new NewPinchBeetleModel(m.bakeLayer(TFModelLayers.PINCH_BEETLE)), 0.6F, "pinchbeetle.png"));
		EntityRendererRegistry.register(TFEntities.MIST_WOLF.get(), MistWolfRenderer::new);
		EntityRendererRegistry.register(TFEntities.CARMINITE_GHASTLING.get(), m -> new TFGhastRenderer<>(m, new TFGhastModel<>(m.bakeLayer(TFModelLayers.CARMINITE_GHASTLING)), 0.625F));
		EntityRendererRegistry.register(TFEntities.CARMINITE_GOLEM.get(), m -> new CarminiteGolemRenderer<>(m, new CarminiteGolemModel<>(m.bakeLayer(TFModelLayers.CARMINITE_GOLEM)), 0.75F));
		EntityRendererRegistry.register(TFEntities.TOWERWOOD_BORER.get(), m -> new TFGenericMobRenderer<>(m, new SilverfishModel<>(m.bakeLayer(ModelLayers.SILVERFISH)), 0.3F, "towertermite.png"));
		EntityRendererRegistry.register(TFEntities.CARMINITE_GHASTGUARD.get(), m -> new CarminiteGhastRenderer<>(m, new TFGhastModel<>(m.bakeLayer(TFModelLayers.CARMINITE_GHASTGUARD)), 3.0F));
		EntityRendererRegistry.register(TFEntities.UR_GHAST.get(), m -> !jappa.getAsBoolean() ? new UrGhastRenderer(m, new UrGhastModel(m.bakeLayer(TFModelLayers.NEW_UR_GHAST)), 8.0F, 24F) : new NewUrGhastRenderer(m, new NewUrGhastModel(m.bakeLayer(TFModelLayers.UR_GHAST)), 8.0F, 24F));
		EntityRendererRegistry.register(TFEntities.BLOCKCHAIN_GOBLIN.get(), m -> !jappa.getAsBoolean() ? new BlockChainGoblinRenderer<>(m, new BlockChainGoblinModel<>(m.bakeLayer(TFModelLayers.NEW_BLOCKCHAIN_GOBLIN)), 0.4F) : new NewBlockChainGoblinRenderer<>(m, new NewBlockChainGoblinModel<>(m.bakeLayer(TFModelLayers.BLOCKCHAIN_GOBLIN)), 0.4F));
		EntityRendererRegistry.register(TFEntities.UPPER_GOBLIN_KNIGHT.get(), m -> !jappa.getAsBoolean() ? new UpperGoblinKnightRenderer(m, new UpperGoblinKnightModel(m.bakeLayer(TFModelLayers.NEW_UPPER_GOBLIN_KNIGHT)), 0.625F) : new NewUpperGoblinKnightRenderer(m, new NewUpperGoblinKnightModel(m.bakeLayer(TFModelLayers.UPPER_GOBLIN_KNIGHT)), 0.625F));
		EntityRendererRegistry.register(TFEntities.LOWER_GOBLIN_KNIGHT.get(), m -> new TFBipedRenderer<>(m, !jappa.getAsBoolean() ? new LowerGoblinKnightModel(m.bakeLayer(TFModelLayers.NEW_LOWER_GOBLIN_KNIGHT)) : new NewLowerGoblinKnightModel(m.bakeLayer(TFModelLayers.LOWER_GOBLIN_KNIGHT)), 0.625F, "doublegoblin.png"));
		EntityRendererRegistry.register(TFEntities.HELMET_CRAB.get(), m -> new TFGenericMobRenderer<>(m, !jappa.getAsBoolean() ? new HelmetCrabModel(m.bakeLayer(TFModelLayers.NEW_HELMET_CRAB)) : new NewHelmetCrabModel(m.bakeLayer(TFModelLayers.HELMET_CRAB)), 0.625F, "helmetcrab.png"));
		EntityRendererRegistry.register(TFEntities.KNIGHT_PHANTOM.get(), m -> new KnightPhantomRenderer(m, new KnightPhantomModel(m.bakeLayer(TFModelLayers.KNIGHT_PHANTOM)), 0.625F));
		EntityRendererRegistry.register(TFEntities.NAGA.get(), m -> !jappa.getAsBoolean() ? new NagaRenderer<>(m, new NagaModel<>(m.bakeLayer(TFModelLayers.NEW_NAGA)), 1.45F) : new NewNagaRenderer<>(m, new NewNagaModel<>(m.bakeLayer(TFModelLayers.NAGA)), 1.45F));
		EntityRendererRegistry.register(TFEntities.SWARM_SPIDER.get(), SwarmSpiderRenderer::new);
		EntityRendererRegistry.register(TFEntities.KING_SPIDER.get(), KingSpiderRenderer::new);
		EntityRendererRegistry.register(TFEntities.CARMINITE_BROODLING.get(), CarminiteBroodlingRenderer::new);
		EntityRendererRegistry.register(TFEntities.HEDGE_SPIDER.get(), HedgeSpiderRenderer::new);
		EntityRendererRegistry.register(TFEntities.REDCAP_SAPPER.get(), m -> new TFBipedRenderer<>(m, !jappa.getAsBoolean() ? new RedcapModel<>(m.bakeLayer(TFModelLayers.NEW_REDCAP)) : new NewRedcapModel<>(m.bakeLayer(TFModelLayers.REDCAP)), new NewRedcapModel<>(m.bakeLayer(TFModelLayers.REDCAP_ARMOR_INNER)), new NewRedcapModel<>(m.bakeLayer(TFModelLayers.REDCAP_ARMOR_OUTER)), 0.4F, "redcapsapper.png"));
		EntityRendererRegistry.register(TFEntities.MAZE_SLIME.get(), m -> new MazeSlimeRenderer(m, 0.625F));
		EntityRendererRegistry.register(TFEntities.YETI.get(), m -> new TFBipedRenderer<>(m, new YetiModel<>(m.bakeLayer(TFModelLayers.YETI)), 0.625F, "yeti2.png"));
		EntityRendererRegistry.register(TFEntities.PROTECTION_BOX.get(), ProtectionBoxRenderer::new);
		EntityRendererRegistry.register(TFEntities.MAGIC_PAINTING.get(), MagicPaintingRenderer::new);
		EntityRendererRegistry.register(TFEntities.ALPHA_YETI.get(), m -> new TFBipedRenderer<>(m, new AlphaYetiModel(m.bakeLayer(TFModelLayers.ALPHA_YETI)), 1.75F, "yetialpha.png"));
		EntityRendererRegistry.register(TFEntities.WINTER_WOLF.get(), WinterWolfRenderer::new);
		EntityRendererRegistry.register(TFEntities.SNOW_GUARDIAN.get(), m -> new SnowGuardianRenderer(m, new NoopModel<>(m.bakeLayer(TFModelLayers.NOOP))));
		EntityRendererRegistry.register(TFEntities.STABLE_ICE_CORE.get(), m -> new StableIceCoreRenderer(m, new StableIceCoreModel(m.bakeLayer(TFModelLayers.STABLE_ICE_CORE))));
		EntityRendererRegistry.register(TFEntities.UNSTABLE_ICE_CORE.get(), m -> new UnstableIceCoreRenderer<>(m, new UnstableIceCoreModel<>(m.bakeLayer(TFModelLayers.UNSTABLE_ICE_CORE))));
		EntityRendererRegistry.register(TFEntities.SNOW_QUEEN.get(), m -> !jappa.getAsBoolean() ? new SnowQueenRenderer(m, new SnowQueenModel(m.bakeLayer(TFModelLayers.NEW_SNOW_QUEEN))) : new NewSnowQueenRenderer(m, new NewSnowQueenModel(m.bakeLayer(TFModelLayers.SNOW_QUEEN))));
		EntityRendererRegistry.register(TFEntities.TROLL.get(), m -> new TFBipedRenderer<>(m, !jappa.getAsBoolean() ? new TrollModel(m.bakeLayer(TFModelLayers.NEW_TROLL)) : new NewTrollModel(m.bakeLayer(TFModelLayers.TROLL)), 0.625F, "troll.png"));
		EntityRendererRegistry.register(TFEntities.GIANT_MINER.get(), TFGiantRenderer::new);
		EntityRendererRegistry.register(TFEntities.ARMORED_GIANT.get(), TFGiantRenderer::new);
		EntityRendererRegistry.register(TFEntities.ICE_CRYSTAL.get(), IceCrystalRenderer::new);
		EntityRendererRegistry.register(TFEntities.CHAIN_BLOCK.get(), BlockChainRenderer::new);
		EntityRendererRegistry.register(TFEntities.CUBE_OF_ANNIHILATION.get(), CubeOfAnnihilationRenderer::new);
		EntityRendererRegistry.register(TFEntities.HARBINGER_CUBE.get(), HarbingerCubeRenderer::new);
		EntityRendererRegistry.register(TFEntities.ADHERENT.get(), AdherentRenderer::new);
		EntityRendererRegistry.register(TFEntities.ROVING_CUBE.get(), RovingCubeRenderer::new);
		EntityRendererRegistry.register(TFEntities.RISING_ZOMBIE.get(), m -> new TFBipedRenderer<>(m, new RisingZombieModel(m.bakeLayer(TFModelLayers.RISING_ZOMBIE)), new RisingZombieModel(m.bakeLayer(ModelLayers.ZOMBIE_INNER_ARMOR)), new RisingZombieModel(m.bakeLayer(ModelLayers.ZOMBIE_OUTER_ARMOR)), 0.5F, "textures/entity/zombie/zombie.png"));
		EntityRendererRegistry.register(TFEntities.PLATEAU_BOSS.get(), NoopRenderer::new);

		// projectiles
		EntityRendererRegistry.register(TFEntities.NATURE_BOLT.get(), ThrownItemRenderer::new);
		EntityRendererRegistry.register(TFEntities.LICH_BOLT.get(), c -> new CustomProjectileTextureRenderer(c, TwilightForestMod.prefix("textures/item/twilight_orb.png")));
		EntityRendererRegistry.register(TFEntities.WAND_BOLT.get(), c -> new CustomProjectileTextureRenderer(c, TwilightForestMod.prefix("textures/item/twilight_orb.png")));
		EntityRendererRegistry.register(TFEntities.TOME_BOLT.get(), ThrownItemRenderer::new);
		EntityRendererRegistry.register(TFEntities.HYDRA_MORTAR.get(), HydraMortarRenderer::new);
		EntityRendererRegistry.register(TFEntities.SLIME_BLOB.get(), ThrownItemRenderer::new);
		EntityRendererRegistry.register(TFEntities.MOONWORM_SHOT.get(), MoonwormShotRenderer::new);
		EntityRendererRegistry.register(TFEntities.CHARM_EFFECT.get(), ThrownItemRenderer::new);
		EntityRendererRegistry.register(TFEntities.LICH_BOMB.get(), ThrownItemRenderer::new);
		EntityRendererRegistry.register(TFEntities.THROWN_WEP.get(), ThrownWepRenderer::new);
		EntityRendererRegistry.register(TFEntities.FALLING_ICE.get(), FallingIceRenderer::new);
		EntityRendererRegistry.register(TFEntities.THROWN_ICE.get(), ThrownIceRenderer::new);
		EntityRendererRegistry.register(TFEntities.THROWN_BLOCK.get(), ThrownBlockRenderer::new);
		EntityRendererRegistry.register(TFEntities.ICE_SNOWBALL.get(), ThrownItemRenderer::new);
		EntityRendererRegistry.register(TFEntities.SLIDER.get(), SlideBlockRenderer::new);
		EntityRendererRegistry.register(TFEntities.SEEKER_ARROW.get(), DefaultArrowRenderer::new);
		EntityRendererRegistry.register(TFEntities.ICE_ARROW.get(), DefaultArrowRenderer::new);

		// Block Entities
		BlockEntityRenderers.register(TFBlockEntities.FIREFLY.get(), FireflyTileEntityRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.CICADA.get(), CicadaTileEntityRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.MOONWORM.get(), MoonwormTileEntityRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.TROPHY.get(), TrophyTileEntityRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.TF_SIGN.get(), SignRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.TF_HANGING_SIGN.get(), HangingSignRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.TF_CHEST.get(), TFChestTileEntityRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.TF_TRAPPED_CHEST.get(), TFChestTileEntityRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.KEEPSAKE_CASKET.get(), CasketTileEntityRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.SKULL_CANDLE.get(), SkullCandleTileEntityRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.RED_THREAD.get(), RedThreadRenderer::new);
		BlockEntityRenderers.register(TFBlockEntities.CANDELABRA.get(), CandelabraTileEntityRenderer::new);
	}

	@SuppressWarnings("deprecation")
	public static class BakedMultiPartRenderers {

		private static final Map<ResourceLocation, LazyLoadedValue<EntityRenderer<?>>> renderers = new HashMap<>();

		public static void bakeMultiPartRenderers(EntityRendererProvider.Context context) {
			BooleanSupplier jappa = JappaPackReloadListener.INSTANCE.uncachedJappaPackCheck();
			renderers.put(TFPart.RENDERER, new LazyLoadedValue<>(() -> new NoopRenderer<>(context)));
			renderers.put(HydraHead.RENDERER, new LazyLoadedValue<>(() -> !jappa.getAsBoolean() ? new HydraHeadRenderer(context) : new NewHydraHeadRenderer(context)));
			renderers.put(HydraNeck.RENDERER, new LazyLoadedValue<>(() -> !jappa.getAsBoolean() ? new HydraNeckRenderer(context) : new NewHydraNeckRenderer(context)));
			renderers.put(SnowQueenIceShield.RENDERER, new LazyLoadedValue<>(() -> new SnowQueenIceShieldLayer<>(context)));
			renderers.put(NagaSegment.RENDERER, new LazyLoadedValue<>(() -> !jappa.getAsBoolean() ? new NagaSegmentRenderer<>(context) : new NewNagaSegmentRenderer<>(context)));
		}

		public static EntityRenderer<?> lookup(ResourceLocation location) {
			return renderers.get(location).get();
		}
	}

	public static void attachRenderLayers(EntityRenderersEvent.AddLayers event) {
		for (EntityType<?> type : event.getEntityTypes()) {
			var renderer = event.getRenderer(type);
			if (renderer instanceof LivingEntityRenderer<?, ?> living) {
				attachRenderLayers(living);
			}
		}

		event.getSkins().forEach(renderer -> {
			LivingEntityRenderer<Player, EntityModel<Player>> skin = event.getSkin(renderer);
			attachRenderLayers(Objects.requireNonNull(skin));
		});
	}

	private static <T extends LivingEntity, M extends EntityModel<T>> void attachRenderLayers(LivingEntityRenderer<T, M> renderer) {
		renderer.addLayer(new ShieldLayer<>(renderer));
		renderer.addLayer(new IceLayer<>(renderer));
	}

	public static void registerParticleFactories() {
		ParticleFactoryRegistry.getInstance().register(TFParticleType.LARGE_FLAME.get(), LargeFlameParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.LEAF_RUNE.get(), LeafRuneParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.BOSS_TEAR.get(), new GhastTearParticle.Factory());
		ParticleFactoryRegistry.getInstance().register(TFParticleType.GHAST_TRAP.get(), GhastTrapParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.PROTECTION.get(), ProtectionParticle.Factory::new); //probably not a good idea, but worth a shot
		ParticleFactoryRegistry.getInstance().register(TFParticleType.SNOW.get(), SnowParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.SNOW_GUARDIAN.get(), SnowGuardianParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.SNOW_WARNING.get(), SnowWarningParticle.SimpleFactory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.EXTENDED_SNOW_WARNING.get(), SnowWarningParticle.ExtendedFactory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.ICE_BEAM.get(), IceBeamParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.ANNIHILATE.get(), AnnihilateParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.HUGE_SMOKE.get(), SmokeScaleParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.FIREFLY.get(), FireflyParticle.StationaryProvider::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.WANDERING_FIREFLY.get(), FireflyParticle.WanderingProvider::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.PARTICLE_SPAWNER_FIREFLY.get(), FireflyParticle.ParticleSpawnerProvider::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.FALLEN_LEAF.get(), LeafParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.DIM_FLAME.get(), FlameParticle.SmallFlameProvider::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.OMINOUS_FLAME.get(), FlameParticle.SmallFlameProvider::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.SORTING_PARTICLE.get(), SortingParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.TRANSFORMATION_PARTICLE.get(), TransformationParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.LOG_CORE_PARTICLE.get(), LogCoreParticle.Factory::new);
		ParticleFactoryRegistry.getInstance().register(TFParticleType.CLOUD_PUFF.get(), CloudPuffParticle.Factory::new);
	}
}
