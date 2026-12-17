package twilightforest.datagen.assets.models;

import net.minecraft.client.color.item.GrassColorSource;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.*;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.multipart.CombinedCondition;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.Weighted;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.joml.Vector3f;
import twilightforest.TFCommon;
import twilightforest.block.*;
import twilightforest.client.model.block.connected.UnbakedConnectedTextureModel;
import twilightforest.client.model.block.patch.UnbakedPlantPatchBlockStateModel;
import twilightforest.client.model.item.AnimatedItemModel;
import twilightforest.client.model.item.TrollsteinnItemModel;
import twilightforest.client.renderer.special.*;
import twilightforest.datagen.helpers.models.BlockModelBuilders;
import twilightforest.init.TFBlocks;

import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class BlockModelGenerator extends BlockModelBuilders {
	public BlockModelGenerator(Consumer<BlockModelDefinitionGenerator> stateOutput, ItemModelOutput itemOutput, BiConsumer<Identifier, ModelInstance> modelOutput) {
		super(stateOutput, itemOutput, modelOutput);
	}

	@Override
	public void run() {
		this.generateWoodBlocks();

		this.blockStateOutput.accept(MultiPartGenerator.multiPart(TFBlocks.TWILIGHT_PORTAL.value())
			.with(plainVariant(ModelLocationUtils.getModelLocation(TFBlocks.TWILIGHT_PORTAL.value())))
			.with(condition().term(TFPortalBlock.DISALLOW_RETURN, true), plainVariant(ModelLocationUtils.getModelLocation(TFBlocks.TWILIGHT_PORTAL.value(), "_barrier"))));

		this.spawner(TFBlocks.NAGA_BOSS_SPAWNER.value(), "block/boss_spawner");
		this.spawner(TFBlocks.LICH_BOSS_SPAWNER.value(), "block/boss_spawner");
		this.spawner(TFBlocks.MINOSHROOM_BOSS_SPAWNER.value(), "block/boss_spawner");
		this.spawner(TFBlocks.HYDRA_BOSS_SPAWNER.value(), "block/boss_spawner");
		this.spawner(TFBlocks.KNIGHT_PHANTOM_BOSS_SPAWNER.value(), "block/boss_spawner");
		this.spawner(TFBlocks.UR_GHAST_BOSS_SPAWNER.value(), "block/boss_spawner");
		this.spawner(TFBlocks.ALPHA_YETI_BOSS_SPAWNER.value(), "block/boss_spawner");
		this.spawner(TFBlocks.SNOW_QUEEN_BOSS_SPAWNER.value(), "block/boss_spawner");
		this.spawner(TFBlocks.FINAL_BOSS_BOSS_SPAWNER.value(), "block/boss_spawner");
		this.spawner(TFBlocks.SINISTER_SPAWNER.value(), "block/sinister_spawner");

		this.thorns(TFBlocks.BROWN_THORNS.value(), TFBlocks.POTTED_THORN.value());
		this.thorns(TFBlocks.GREEN_THORNS.value(), TFBlocks.POTTED_GREEN_THORN.value());
		this.thorns(TFBlocks.BURNT_THORNS.value(), TFBlocks.POTTED_DEAD_THORN.value());
		this.directionalCrossModel(TFBlocks.THORN_ROSE.value(), PlantType.NOT_TINTED);
		this.createTintedLeaves(TFBlocks.THORN_LEAVES.value(), TexturedModel.createDefault(_ -> TextureMapping.cube(Blocks.SPRUCE_LEAVES), ModelTemplates.LEAVES), -10380959);
		this.wrapBlockItem(TFBlocks.DEADROCK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.CRACKED_DEADROCK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.WEATHERED_DEADROCK.value(), this::createTrivialCube);

		this.createCrossBlock(TFBlocks.FIDDLEHEAD.value(), PlantType.TINTED);
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.POTTED_FIDDLEHEAD.value(), plainVariant(ModelTemplates.TINTED_FLOWER_POT_CROSS.create(TFBlocks.POTTED_FIDDLEHEAD.value(), TextureMapping.singleSlot(TextureSlot.PLANT, new Material(TFCommon.prefix("block/potted_fiddlehead"))), this.modelOutput))));
		this.createItemWithGrassTint(TFBlocks.FIDDLEHEAD.value());
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.MAYAPPLE.value(), plainVariant(ModelLocationUtils.getModelLocation(TFBlocks.MAYAPPLE.value()))));
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.POTTED_MAYAPPLE.value(), plainVariant(ModelLocationUtils.getModelLocation(TFBlocks.POTTED_MAYAPPLE.value()))));
		this.registerSimpleFlatItemModel(TFBlocks.MAYAPPLE.value());
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.CLOVER_PATCH.value(), MultiVariant.of(new CustomBlockStateModelBuilder.Simple(new UnbakedPlantPatchBlockStateModel(new Material(TFCommon.prefix("block/cloverpatch")), false)))));
        this.registerSimpleItemModel(TFBlocks.CLOVER_PATCH.value().asItem(), ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(TFBlocks.CLOVER_PATCH.value().asItem()), TextureMapping.layer0(new Material(TFCommon.prefix("block/patch/clover"))), this.modelOutput));
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.MOSS_PATCH.value(), MultiVariant.of(new CustomBlockStateModelBuilder.Simple(new UnbakedPlantPatchBlockStateModel(new Material(TFCommon.prefix("block/mosspatch")), true)))));
		this.registerSimpleItemModel(TFBlocks.MOSS_PATCH.value().asItem(), ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(TFBlocks.MOSS_PATCH.value().asItem()), TextureMapping.layer0(new Material(TFCommon.prefix("block/patch/moss"))), this.modelOutput));
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(TFBlocks.TORCHBERRY_PLANT.value()).with(createBooleanModelDispatch(TorchberryPlantBlock.HAS_BERRIES,
			plainVariant(ModelTemplates.CROSS_EMISSIVE.createWithSuffix(TFBlocks.TORCHBERRY_PLANT.value(), "_berries", TextureMapping.crossEmissive(TFBlocks.TORCHBERRY_PLANT.value()), this.modelOutput)),
			plainVariant(ModelTemplates.CROSS.create(TFBlocks.TORCHBERRY_PLANT.value(), TextureMapping.cross(TFBlocks.TORCHBERRY_PLANT.value()), this.modelOutput)))));
		this.registerSimpleFlatItemModel(TFBlocks.TORCHBERRY_PLANT.value());
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.MUSHGLOOM.value(), plainVariant(ModelLocationUtils.getModelLocation(TFBlocks.MUSHGLOOM.value()))));
		this.registerSimpleItemModel(TFBlocks.MUSHGLOOM.value().asItem(), this.createTwoLayeredItemModel(TFBlocks.MUSHGLOOM.value().asItem(), TextureMapping.getBlockTexture(TFBlocks.MUSHGLOOM.value()), TextureMapping.getBlockTexture(TFBlocks.MUSHGLOOM.value(), "_head")));
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.POTTED_MUSHGLOOM.value(),plainVariant( ModelTemplates.FLOWER_POT_CROSS.create(TFBlocks.POTTED_MUSHGLOOM.value(), TextureMapping.singleSlot(TextureSlot.PLANT, new Material(TFCommon.prefix("block/potted_mushgloom"))), this.modelOutput))));
		this.wrapBlockItem(TFBlocks.HEDGE.value(), block -> this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, new MultiVariant(WeightedList.of(
			new Weighted<>(plainModel(ModelTemplates.CUBE_ALL.create(block, TextureMapping.cube(block), this.modelOutput)), 10),
			new Weighted<>(plainModel(ModelTemplates.CUBE_ALL.createWithSuffix(block, "_rose", TextureMapping.cube(TextureMapping.getBlockTexture(block, "_rose")), this.modelOutput)), 1))))));
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.ROOT_STRAND.value(), plainVariant(ModelLocationUtils.getModelLocation(TFBlocks.ROOT_STRAND.value()))));
		this.registerSimpleFlatItemModel(TFBlocks.ROOT_STRAND.value());
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(TFBlocks.FALLEN_LEAVES.value()).with(
			PropertyDispatch.initial(BlockStateProperties.LAYERS).generate(layer -> plainVariant(TFModelTemplates.create("block", String.valueOf(layer), TextureSlot.TEXTURE, TextureSlot.PARTICLE)
				.extend().element(builder -> builder.from(0.0F, 0.0F, 0.0F).to(16.0F, layer == 1 ? 0.2F : (layer - 1) * 2, 16.0F)
					.allFacesExcept((_, face) -> face.tintindex(0).texture(TextureSlot.TEXTURE), Set.of(Direction.DOWN))
					.face(Direction.DOWN, face -> face.cullface(Direction.DOWN).texture(TextureSlot.TEXTURE).tintindex(0))).build().create(TFBlocks.FALLEN_LEAVES.value(), TextureMapping.cube(Blocks.OAK_LEAVES), this.modelOutput)))));
		this.registerSimpleTintedItemModel(TFBlocks.FALLEN_LEAVES.value(), this.createFlatItemModelWithBlockTexture(TFBlocks.FALLEN_LEAVES.value().asItem(), Blocks.OAK_LEAVES), ItemModelUtils.constantTint(-12012264));

		this.nagaStone();

		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(TFBlocks.SPIRAL_BRICKS.value()).with(PropertyDispatch.initial(SpiralBrickBlock.AXIS_FACING, SpiralBrickBlock.DIAGONAL).generate((axis, diagonals) ->
			plainVariant(TFCommon.prefix("block/spiral_bricks/" + axis.getName() + "_spiral_" + diagonals.getSerializedName())))));
		this.itemModelOutput.accept(TFBlocks.SPIRAL_BRICKS.value().asItem(), ItemModelUtils.plainModel(TFCommon.prefix("block/spiral_bricks/z_spiral_bottom_right")));

		this.wrapBlockItem(TFBlocks.TWISTED_STONE.value(), block -> this.createRotatedPillarWithHorizontalVariant(block, TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT));
		this.wrapBlockItem(TFBlocks.BOLD_STONE_PILLAR.value(), block -> this.createRotatedPillarWithHorizontalVariant(block, TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT));
		this.wrapBlockItem(TFBlocks.CORONATION_CARPET.value(), block -> {
			this.blockStateOutput.accept(createSimpleBlock(block, ctmVariant(UnbakedConnectedTextureModel.builder(TextureMapping.getBlockTexture(block)).connectsTo(block).connectionFaces(Direction.UP, Direction.DOWN).element(new Vector3f(0, 0, 0), new Vector3f(16, 1, 16)).build())));
			ModelTemplates.CARPET.create(block, TextureMapping.wool(block), this.modelOutput);
		});
		this.stonePillar();
		this.wroughtIronFence();
		this.terrorcotta();
		this.makeJars();
		MultiVariant floorOminous = this.createFloorFireModels(TFBlocks.OMINOUS_FIRE.value());
		MultiVariant sideOminous = this.createSideFireModels(TFBlocks.OMINOUS_FIRE.value());
		this.blockStateOutput.accept(MultiPartGenerator.multiPart(TFBlocks.OMINOUS_FIRE.value())
			.with(floorOminous)
			.with(sideOminous)
			.with(sideOminous.with(Y_ROT_90))
			.with(sideOminous.with(Y_ROT_180))
			.with(sideOminous.with(Y_ROT_270))
		);
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_CANDLE.value(), Blocks.CANDLE);
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_BROWN_CANDLE.value(), Blocks.DYED_CANDLE.brown());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_WHITE_CANDLE.value(), Blocks.DYED_CANDLE.white());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_LIGHT_GRAY_CANDLE.value(), Blocks.DYED_CANDLE.lightGray());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_GRAY_CANDLE.value(), Blocks.DYED_CANDLE.gray());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_BLACK_CANDLE.value(), Blocks.DYED_CANDLE.black());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_RED_CANDLE.value(), Blocks.DYED_CANDLE.red());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_ORANGE_CANDLE.value(), Blocks.DYED_CANDLE.orange());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_YELLOW_CANDLE.value(), Blocks.DYED_CANDLE.yellow());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_GREEN_CANDLE.value(), Blocks.DYED_CANDLE.green());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_LIME_CANDLE.value(), Blocks.DYED_CANDLE.lime());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_BLUE_CANDLE.value(), Blocks.DYED_CANDLE.blue());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_CYAN_CANDLE.value(), Blocks.DYED_CANDLE.cyan());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_LIGHT_BLUE_CANDLE.value(), Blocks.DYED_CANDLE.lightBlue());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_PURPLE_CANDLE.value(), Blocks.DYED_CANDLE.purple());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_MAGENTA_CANDLE.value(), Blocks.DYED_CANDLE.magenta());
		this.createParticleOnlyBlock(TFBlocks.OMINOUS_PINK_CANDLE.value(), Blocks.DYED_CANDLE.pink());

		this.generateHugeLilyPad();
		this.createCrossBlockWithDefaultItem(TFBlocks.HUGE_WATER_LILY.value(), PlantType.NOT_TINTED);
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.RED_THREAD.value(), plainVariant(ModelTemplates.PARTICLE_ONLY.create(TFBlocks.RED_THREAD.value(), TextureMapping.particle(new Material(TFCommon.prefix("block/blank"))), this.modelOutput))));
		this.wrapBlockItem(TFBlocks.MAZE_SLIME_BLOCK.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(TFModelTemplates.create(TFCommon.prefix("maze_slime_block").toString(), TextureSlot.TEXTURE, TextureSlot.PARTICLE).extend().parent(Identifier.withDefaultNamespace("block/slime_block")).build().create(block, TextureMapping.cube(block).put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(block)), this.modelOutput)))));
		this.wrapBlockItem(TFBlocks.MAZESTONE.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.MAZESTONE_BRICK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.CRACKED_MAZESTONE.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.MOSSY_MAZESTONE.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.DECORATIVE_MAZESTONE.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(ModelTemplates.CUBE_COLUMN.create(block, TextureMapping.column(TextureMapping.getBlockTexture(block), TextureMapping.getBlockTexture(TFBlocks.MAZESTONE.value())), this.modelOutput)))));
		this.wrapBlockItem(TFBlocks.CUT_MAZESTONE.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(ModelTemplates.CUBE_COLUMN.create(block, TextureMapping.column(TextureMapping.getBlockTexture(block), TextureMapping.getBlockTexture(TFBlocks.MAZESTONE.value())), this.modelOutput)))));
		this.wrapBlockItem(TFBlocks.MAZESTONE_MOSAIC.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(ModelTemplates.CUBE_COLUMN.create(block, TextureMapping.column(TextureMapping.getBlockTexture(TFBlocks.MAZESTONE_BRICK.value()), TextureMapping.getBlockTexture(block)), this.modelOutput)))));
		this.wrapBlockItem(TFBlocks.MAZESTONE_BORDER.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(ModelTemplates.CUBE_COLUMN.create(block, TextureMapping.column(TextureMapping.getBlockTexture(TFBlocks.MAZESTONE_BRICK.value()), TextureMapping.getBlockTexture(block)), this.modelOutput)))));
		this.wrapTintedBlockItem(TFBlocks.SMOKER.value(), new GrassColorSource(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(TFModelTemplates.TINTED_CUBE_BOTTOM_TOP.create(block, TextureMapping.cubeTop(TFBlocks.FIRE_JET.value()).put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(Blocks.CONCRETE_POWDER.black())), this.modelOutput)))));
		this.wrapTintedBlockItem(TFBlocks.FIRE_JET.value(), new GrassColorSource(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(TFModelTemplates.TINTED_CUBE_BOTTOM_TOP.create(block, TextureMapping.cubeTop(block).put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(Blocks.CONCRETE_POWDER.black())), this.modelOutput)))));
		this.wrapBlockItem(TFBlocks.UNDERBRICK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.CRACKED_UNDERBRICK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.MOSSY_UNDERBRICK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.UNDERBRICK_FLOOR.value(), this::createTrivialCube);
		this.trophyPedestal();
		this.wrapBlockItem(TFBlocks.STRONGHOLD_SHIELD.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(ModelTemplates.CUBE_TOP.create(block, new TextureMapping().put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block)).put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_inside")), this.modelOutput))).with(PropertyDispatch.modify(BlockStateProperties.FACING)
			.select(Direction.UP, NOP)
			.select(Direction.DOWN, X_ROT_180)
			.select(Direction.NORTH, X_ROT_90)
			.select(Direction.SOUTH, X_ROT_90.then(Y_ROT_180))
			.select(Direction.WEST, X_ROT_90.then(Y_ROT_270))
			.select(Direction.EAST, X_ROT_90.then(Y_ROT_90)))));

		this.wrapBlockItem(TFBlocks.TOWERWOOD.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.CRACKED_TOWERWOOD.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.MOSSY_TOWERWOOD.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.INFESTED_TOWERWOOD.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.ENCASED_TOWERWOOD.value(), this::createTrivialCube);

		this.wrapBlockItem(TFBlocks.ENCASED_SMOKER.value(), block -> this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(
			createBooleanModelDispatch(EncasedSmokerBlock.ACTIVE,
				plainVariant(TFModelTemplates.THREE_LAYER_DEVICE_ACTIVE.createWithSuffix(block, "_on", TFTextureMapping.threeLayerDeviceOn(block, TFBlocks.GHAST_TRAP.value()), this.modelOutput)),
				plainVariant(TFModelTemplates.THREE_LAYER_DEVICE.create(block, TFTextureMapping.threeLayerDevice(block, TFBlocks.GHAST_TRAP.value(), ""), this.modelOutput))))));
		MultiVariant jetOn = plainVariant(TFModelTemplates.THREE_LAYER_DEVICE_ACTIVE.createWithSuffix(TFBlocks.ENCASED_FIRE_JET.value(), "_on", TFTextureMapping.threeLayerDeviceOn(TFBlocks.ENCASED_FIRE_JET.value(), TFBlocks.GHAST_TRAP.value()), this.modelOutput));
		MultiVariant jetOff = plainVariant(TFModelTemplates.THREE_LAYER_DEVICE.create(TFBlocks.ENCASED_FIRE_JET.value(), TFTextureMapping.threeLayerDevice(TFBlocks.ENCASED_FIRE_JET.value(), TFBlocks.GHAST_TRAP.value(), ""), this.modelOutput));
		this.wrapBlockItem(TFBlocks.ENCASED_FIRE_JET.value(), block -> this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(EncasedFireJetBlock.STATE).generate(variant -> variant.isVariantOn() ? jetOn : jetOff))));
		this.wrapBlockItem(TFBlocks.GHAST_TRAP.value(), block -> this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(createBooleanModelDispatch(GhastTrapBlock.ACTIVE,
			plainVariant(TFModelTemplates.THREE_LAYER_DEVICE_ACTIVE.createWithSuffix(block, "_on", TFTextureMapping.threeLayerDeviceOn(block, block), this.modelOutput)),
				plainVariant(TFModelTemplates.THREE_LAYER_DEVICE.create(block, TFTextureMapping.threeLayerDevice(block, block, ""), this.modelOutput))))));
		this.wrapBlockItem(TFBlocks.ANTIBUILDER.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(TFModelTemplates.THREE_LAYER_BLOCK.create(block, TFTextureMapping.threeLayerBlock(block, ""), this.modelOutput)))));
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.ANTIBUILT_BLOCK.value(), plainVariant(TFModelTemplates.TWO_LAYER_BLOCK_DARKER.create(TFBlocks.ANTIBUILT_BLOCK.value(), TFTextureMapping.twoLayerBlock(TFBlocks.ANTIBUILT_BLOCK.value(), ""), this.modelOutput))));
		this.wrapBlockItem(TFBlocks.CARMINITE_BUILDER.value(), block -> this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(BuilderBlock.STATE).generate(state -> {
			Identifier model = switch (state) {
				case BUILDER_INACTIVE -> TFModelTemplates.THREE_LAYER_BLOCK.createWithSuffix(block, "", TFTextureMapping.threeLayerBlock(block, ""), this.modelOutput);
				case BUILDER_ACTIVE -> TFModelTemplates.THREE_LAYER_BLOCK.createWithSuffix(block, "_on", TFTextureMapping.threeLayerBlock(block, "_on"), this.modelOutput);
				case BUILDER_TIMEOUT -> TFModelTemplates.THREE_LAYER_BLOCK.createWithSuffix(block, "_timeout", TFTextureMapping.threeLayerBlock(block, "_timeout"), this.modelOutput);
			};
			return plainVariant(model);
		}))));
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(TFBlocks.BUILT_BLOCK.value())
			.with(PropertyDispatch.initial(TranslucentBuiltBlock.ACTIVE).generate(active -> plainVariant(active ?
				TFModelTemplates.FULLBRIGHT_BLOCK.createWithSuffix(TFBlocks.BUILT_BLOCK.value(), "_on", TextureMapping.cube(TextureMapping.getBlockTexture(TFBlocks.BUILT_BLOCK.value(), "_on")), this.modelOutput) :
				TFModelTemplates.FULLBRIGHT_BLOCK.create(TFBlocks.BUILT_BLOCK.value(), TextureMapping.cube(TFBlocks.BUILT_BLOCK.value()), this.modelOutput)))));
		this.wrapBlockItem(TFBlocks.CARMINITE_REACTOR.value(), block -> this.createTrivialBlock(block, TexturedModel.createDefault(_ -> TFTextureMapping.threeLayerBlock(block, ""), TFModelTemplates.THREE_LAYER_BLOCK)));
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.REACTOR_DEBRIS.value(), plainVariant(ModelTemplates.PARTICLE_ONLY.create(TFBlocks.REACTOR_DEBRIS.value(), TextureMapping.particle(new Material(TFCommon.prefix("block/blank"))), this.modelOutput))));
		this.wrapBlockItem(TFBlocks.LOCKED_VANISHING_BLOCK.value(), block -> this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(LockedVanishingBlock.LOCKED).generate(active -> plainVariant(active ?
					TFModelTemplates.THREE_LAYER_BLOCK.create(block, TFTextureMapping.threeLayerBlock(block, ""), this.modelOutput) :
					TFModelTemplates.THREE_LAYER_BLOCK.createWithSuffix(block, "_on", TFTextureMapping.threeLayerBlock(block, "_on"), this.modelOutput))))));
		this.wrapBlockItem(TFBlocks.VANISHING_BLOCK.value(), block -> this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(VanishingBlock.ACTIVE).generate(active -> plainVariant(active ?
				TFModelTemplates.THREE_LAYER_BLOCK.createWithSuffix(block, "_on", TFTextureMapping.threeLayerBlock(block, "_on"), this.modelOutput) :
				TFModelTemplates.THREE_LAYER_BLOCK.create(block, TFTextureMapping.threeLayerBlock(block, ""), this.modelOutput))))));
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(TFBlocks.UNBREAKABLE_VANISHING_BLOCK.value())
			.with(PropertyDispatch.initial(VanishingBlock.ACTIVE).generate(active -> plainVariant(active ?
				ModelLocationUtils.getModelLocation(TFBlocks.VANISHING_BLOCK.value(), "_on") :
				ModelLocationUtils.getModelLocation(TFBlocks.VANISHING_BLOCK.value())))));
		this.wrapBlockItem(TFBlocks.REAPPEARING_BLOCK.value(), block -> this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(ReappearingBlock.ACTIVE, ReappearingBlock.VANISHED).generate((active, vanished) -> {
				String variant = (vanished ? "_invis" : "") + (active ? "_on" : "");
				return plainVariant(vanished ?
					TFModelTemplates.SMALL_CUBE.createWithSuffix(block, variant, TextureMapping.cube(TextureMapping.getBlockTexture(block, variant)), this.modelOutput) :
					TFModelTemplates.THREE_LAYER_BLOCK.createWithSuffix(block, variant, TFTextureMapping.threeLayerBlock(block, variant), this.modelOutput));
			}))));
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.FAKE_GOLD.value(), plainVariant(ModelLocationUtils.getModelLocation(Blocks.GOLD_BLOCK))));
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.FAKE_DIAMOND.value(), plainVariant(ModelLocationUtils.getModelLocation(Blocks.DIAMOND_BLOCK))));
		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(TFBlocks.EXPERIMENT_115.value()).with(PropertyDispatch.initial(Experiment115Block.BITES_TAKEN, Experiment115Block.REGENERATE).generate((bites, regen) -> {
			String suffix = String.format("_%d_8", 8 - bites);
			Identifier model;
			if (regen) {
				model = TFModelTemplates.create("twilightforest:experiment_115" + suffix, suffix + "_regenerating", TFTextureSlot.TOP_2).create(TFBlocks.EXPERIMENT_115.value(), new TextureMapping().put(TFTextureSlot.TOP_2, new Material(TFCommon.prefix("block/experiment115/experiment115_sprinkle"))), this.modelOutput);
			} else {
				model = ModelLocationUtils.getModelLocation(TFBlocks.EXPERIMENT_115.value(), suffix);
			}
			return plainVariant(model);
		})));

		this.generateAuroraBlocks();
		this.wrapBlockItem(TFBlocks.HUGE_STALK.value(), block -> this.createRotatedPillarWithHorizontalVariant(block, TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT));
		this.createParticleOnlyBlock(TFBlocks.BEANSTALK_GROWER.value(), TFBlocks.HUGE_STALK.value());
		this.wrapBlockItem(TFBlocks.BEANSTALK_LEAVES.value(), block -> this.createTrivialBlock(block, TexturedModel.createDefault(_ -> TextureMapping.cube(Blocks.AZALEA_LEAVES), ModelTemplates.LEAVES)));
		Identifier mushgloomInside = ModelTemplates.SINGLE_FACE.create(TFCommon.prefix("huge_mushgloom_inside"), TextureMapping.cube(new Material(TFCommon.prefix("block/huge_mushgloom_inside"))), this.modelOutput);
		this.createMultifaceBlock(TFBlocks.HUGE_MUSHGLOOM.value(), mushgloomInside, false);
		this.createMultifaceBlock(TFBlocks.HUGE_MUSHGLOOM_STEM.value(), mushgloomInside, false);
		Identifier trollsteinnInside = ModelTemplates.SINGLE_FACE.create(TFCommon.prefix("trollsteinn_inside"), TextureMapping.cube(new Material(TFCommon.prefix("block/trollsteinn_light"))), this.modelOutput);
		this.createMultifaceBlockWithoutItem(TFBlocks.TROLLSTEINN.value(), trollsteinnInside, true);
		Identifier trollsteinn_light = ModelTemplates.CUBE_ALL.create(TFCommon.prefix("item/trollsteinn_light"), TextureMapping.cube(new Material(TFCommon.prefix("block/trollsteinn_light"))) , this.modelOutput);
		Identifier trollsteinn = ModelTemplates.CUBE_ALL.create(TFCommon.prefix("item/trollsteinn"), TextureMapping.cube(new Material(TFCommon.prefix("block/trollsteinn"))) , this.modelOutput);
		this.itemModelOutput.accept(
				TFBlocks.TROLLSTEINN.value().asItem(),
				new TrollsteinnItemModel.Unbaked(
					ItemModelUtils.plainModel(trollsteinn_light),
					ItemModelUtils.plainModel(trollsteinn)
				)
		);
		this.createCrossBlockWithDefaultItem(TFBlocks.TROLLVIDR.value(), PlantType.NOT_TINTED);
		this.createCrossBlockWithDefaultItem(TFBlocks.UNRIPE_TROLLBER.value(), PlantType.NOT_TINTED);
		this.createCrossBlockWithDefaultItem(TFBlocks.TROLLBER.value(), PlantType.EMISSIVE_NOT_TINTED);
		this.wrapBlockItem(TFBlocks.FLUFFY_CLOUD.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.WISPY_CLOUD.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.RAINY_CLOUD.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.SNOWY_CLOUD.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.UBEROUS_SOIL.value(), block -> this.createTrivialBlock(block, TexturedModel.createDefault(_ -> new TextureMapping().put(TextureSlot.TOP, TextureMapping.getBlockTexture(block)).put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block)).put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block)), ModelTemplates.CUBE_BOTTOM_TOP_INDENTED)));

		this.giantBlock(TFBlocks.GIANT_COBBLESTONE.value(), TFTextureMapping.giantBlock(Blocks.COBBLESTONE));
		this.giantBlock(TFBlocks.GIANT_LOG.value(), TFTextureMapping.giantBlock(TextureMapping.getBlockTexture(Blocks.OAK_LOG), TextureMapping.getBlockTexture(Blocks.OAK_LOG, "_top")));
		this.giantBlock(TFBlocks.GIANT_LEAVES.value(), TFTextureMapping.giantBlock(Blocks.OAK_LEAVES), -12012264);
		this.giantBlock(TFBlocks.GIANT_OBSIDIAN.value(), TFTextureMapping.giantBlock(Blocks.OBSIDIAN));

		this.wrapBlockItem(TFBlocks.CASTLE_BRICK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.WORN_CASTLE_BRICK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.CRACKED_CASTLE_BRICK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.MOSSY_CASTLE_BRICK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.THICK_CASTLE_BRICK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.CASTLE_ROOF_TILE.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.ENCASED_CASTLE_BRICK_PILLAR.value(), block -> this.createRotatedPillarWithHorizontalVariant(block, TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT));
		this.wrapBlockItem(TFBlocks.ENCASED_CASTLE_BRICK_TILE.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(ModelTemplates.CUBE_ALL.create(block, TextureMapping.cube(TextureMapping.getBlockTexture(TFBlocks.ENCASED_CASTLE_BRICK_PILLAR.value(), "_top")), this.modelOutput)))));
		this.wrapBlockItem(TFBlocks.BOLD_CASTLE_BRICK_PILLAR.value(), block -> this.createRotatedPillarWithHorizontalVariant(block, TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT));
		this.wrapBlockItem(TFBlocks.BOLD_CASTLE_BRICK_TILE.value(), this::createTrivialCube);
		this.generateStairs(TFBlocks.CASTLE_BRICK_STAIRS.value(), TextureMapping.cube(TFBlocks.BOLD_CASTLE_BRICK_TILE.value()));
		this.generateStairs(TFBlocks.WORN_CASTLE_BRICK_STAIRS.value(), TextureMapping.cube(TFBlocks.BOLD_CASTLE_BRICK_TILE.value()));
		this.generateStairs(TFBlocks.CRACKED_CASTLE_BRICK_STAIRS.value(), TextureMapping.cube(TFBlocks.BOLD_CASTLE_BRICK_TILE.value()));
		this.generateStairs(TFBlocks.MOSSY_CASTLE_BRICK_STAIRS.value(), TextureMapping.cube(TFBlocks.BOLD_CASTLE_BRICK_TILE.value()));
		this.bisectedStairsBlock(TFBlocks.ENCASED_CASTLE_BRICK_STAIRS.value(), TextureMapping.getBlockTexture(TFBlocks.ENCASED_CASTLE_BRICK_PILLAR.value(), "_h"), TextureMapping.getBlockTexture(TFBlocks.CASTLE_BRICK.value()), TextureMapping.getBlockTexture(TFBlocks.CASTLE_ROOF_TILE.value()));
		this.generateStairs(TFBlocks.BOLD_CASTLE_BRICK_STAIRS.value(), TextureMapping.cube(TFBlocks.BOLD_CASTLE_BRICK_TILE.value()));
		this.generateRuneBlock(TFBlocks.PINK_CASTLE_RUNE_BRICK.value(), 16711935);
		this.generateRuneBlock(TFBlocks.YELLOW_CASTLE_RUNE_BRICK.value(), 16776960);
		this.generateRuneBlock(TFBlocks.BLUE_CASTLE_RUNE_BRICK.value(), 65535);
		this.generateRuneBlock(TFBlocks.VIOLET_CASTLE_RUNE_BRICK.value(), 4915330);

		this.castleDoor(TFBlocks.PINK_CASTLE_DOOR.value(), 16711935);
		this.castleDoor(TFBlocks.YELLOW_CASTLE_DOOR.value(), 16776960);
		this.castleDoor(TFBlocks.BLUE_CASTLE_DOOR.value(), 65535);
		this.castleDoor(TFBlocks.VIOLET_CASTLE_DOOR.value(), 4915330);
		this.forcefield(TFBlocks.PINK_FORCE_FIELD.value(), 0xFFFA057E);
		this.forcefield(TFBlocks.ORANGE_FORCE_FIELD.value(), 0xFFFF5B02);
		this.forcefield(TFBlocks.GREEN_FORCE_FIELD.value(), 0xFF89E701);
		this.forcefield(TFBlocks.BLUE_FORCE_FIELD.value(), 0xFF0DDEFF);
		this.forcefield(TFBlocks.VIOLET_FORCE_FIELD.value(), 0xFF5C1074);

		this.skullCasketModels();

		this.generateSpecialModel(TFBlocks.CICADA.value(), Blocks.SLIME_BLOCK, _ -> ItemModelUtils.specialModel(TFCommon.prefix("item/cicada"), new CicadaSpecialRenderer.Unbaked()));
		this.generateSpecialModel(TFBlocks.FIREFLY.value(), Blocks.SLIME_BLOCK, _ -> new AnimatedItemModel.Unbaked(ItemModelUtils.specialModel(TFCommon.prefix("item/firefly"), new FireflySpecialRenderer.Unbaked())));
		this.generateSpecialModel(TFBlocks.MOONWORM.value(), Blocks.SLIME_BLOCK, _ -> new AnimatedItemModel.Unbaked(ItemModelUtils.specialModel(TFCommon.prefix("item/moonworm"), new MoonwormSpecialRenderer.Unbaked())));

		this.blockStateOutput.accept(MultiVariantGenerator.dispatch(TFBlocks.CANDELABRA.value())
			.with(PropertyDispatch.initial(CandelabraBlock.ON_WALL)
				.select(true, plainVariant(TFCommon.prefix("block/wall_candelabra")))
				.select(false, plainVariant(TFCommon.prefix("block/candelabra"))))
			.with(PropertyDispatch.modify(CandelabraBlock.FACING)
				.select(Direction.NORTH, Y_ROT_180)
				.select(Direction.EAST, Y_ROT_270)
				.select(Direction.WEST, Y_ROT_90)
				.select(Direction.SOUTH, NOP)));
		this.itemModelOutput.accept(TFBlocks.CANDELABRA.value().asItem(), ItemModelUtils.composite(ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(TFBlocks.CANDELABRA.value())), ItemModelUtils.specialModel(TFCommon.prefix("block/candelabra"), new CandelabraSpecialRenderer.Unbaked())));

		this.generateSkullCandle(TFBlocks.ZOMBIE_SKULL_CANDLE.value(), TFBlocks.ZOMBIE_WALL_SKULL_CANDLE.value());
		this.generateSkullCandle(TFBlocks.SKELETON_SKULL_CANDLE.value(), TFBlocks.SKELETON_WALL_SKULL_CANDLE.value());
		this.generateSkullCandle(TFBlocks.CREEPER_SKULL_CANDLE.value(), TFBlocks.CREEPER_WALL_SKULL_CANDLE.value());
		this.generateSkullCandle(TFBlocks.WITHER_SKELE_SKULL_CANDLE.value(), TFBlocks.WITHER_SKELE_WALL_SKULL_CANDLE.value());
		this.generateSkullCandle(TFBlocks.PLAYER_SKULL_CANDLE.value(), TFBlocks.PLAYER_WALL_SKULL_CANDLE.value());
		this.generateSkullCandle(TFBlocks.PIGLIN_SKULL_CANDLE.value(), TFBlocks.PIGLIN_WALL_SKULL_CANDLE.value());

		ItemModel.Unbaked major = ItemModelUtils.plainModel(ModelTemplates.FLAT_ITEM.create(TFCommon.prefix("item/major_boss_trophy"), TextureMapping.layer0(new Material(TFCommon.prefix("item/trophy"))), this.modelOutput));
		ItemModel.Unbaked minor = ItemModelUtils.plainModel(ModelTemplates.FLAT_ITEM.create(TFCommon.prefix("item/minor_boss_trophy"), TextureMapping.layer0(new Material(TFCommon.prefix("item/trophy_minor"))), this.modelOutput));
		ItemModel.Unbaked quest = ItemModelUtils.plainModel(ModelTemplates.FLAT_ITEM.create(TFCommon.prefix("item/quest_trophy"), TextureMapping.layer0(new Material(TFCommon.prefix("item/trophy_quest"))), this.modelOutput));

		this.generateTrophy(TFBlocks.NAGA_TROPHY.value(), TFBlocks.NAGA_WALL_TROPHY.value(), major);
		this.generateTrophy(TFBlocks.LICH_TROPHY.value(), TFBlocks.LICH_WALL_TROPHY.value(), major);
		this.generateTrophy(TFBlocks.MINOSHROOM_TROPHY.value(), TFBlocks.MINOSHROOM_WALL_TROPHY.value(), minor, "smaller_gui_trophy");
		this.generateTrophy(TFBlocks.HYDRA_TROPHY.value(), TFBlocks.HYDRA_WALL_TROPHY.value(), major, "hydra_trophy");
		this.generateTrophy(TFBlocks.KNIGHT_PHANTOM_TROPHY.value(), TFBlocks.KNIGHT_PHANTOM_WALL_TROPHY.value(), minor, "smaller_gui_trophy");
		this.generateTrophy(TFBlocks.UR_GHAST_TROPHY.value(), TFBlocks.UR_GHAST_WALL_TROPHY.value(), major, "ur_ghast_trophy");
		this.generateTrophy(TFBlocks.ALPHA_YETI_TROPHY.value(), TFBlocks.ALPHA_YETI_WALL_TROPHY.value(), minor, "alpha_yeti_trophy");
		this.generateTrophy(TFBlocks.SNOW_QUEEN_TROPHY.value(), TFBlocks.SNOW_QUEEN_WALL_TROPHY.value(), major);
		this.generateTrophy(TFBlocks.QUEST_RAM_TROPHY.value(), TFBlocks.QUEST_RAM_WALL_TROPHY.value(), quest, "smaller_gui_trophy");

		this.ironLadder();

		this.blockStateOutput.accept(MultiPartGenerator.multiPart(TFBlocks.ROPE.value())
			.with(condition().term(RopeBlock.X, true), plainVariant(ModelLocationUtils.getModelLocation(TFBlocks.ROPE.value(), "_x")))
			.with(condition().term(RopeBlock.Y, true), plainVariant(ModelLocationUtils.getModelLocation(TFBlocks.ROPE.value(), "_y")))
			.with(condition().term(RopeBlock.Z, true), plainVariant(ModelLocationUtils.getModelLocation(TFBlocks.ROPE.value(), "_z")))
			.with(new CombinedCondition(CombinedCondition.Operation.OR, List.of(
					and(condition().term(RopeBlock.X, true), condition().term(RopeBlock.Y, true)),
					and(condition().term(RopeBlock.Y, true), condition().term(RopeBlock.Z, true)),
					and(condition().term(RopeBlock.Z, true), condition().term(RopeBlock.X, true)))),
				plainVariant(ModelLocationUtils.getModelLocation(TFBlocks.ROPE.value(), "_knot"))));
		this.itemModelOutput.accept(TFBlocks.ROPE.value().asItem(), ItemModelUtils.plainModel(this.createFlatItemModelWithBlockTexture(TFBlocks.ROPE.value().asItem(), TFBlocks.ROPE.value())));

		this.wrapBlockItem(TFBlocks.UNCRAFTING_TABLE.value(), block -> this.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(createBooleanModelDispatch(UncraftingTableBlock.POWERED, plainVariant(TFModelTemplates.TWO_LAYER_COLUMN_NO_BOTTOM.createWithSuffix(block, "_activated", TFTextureMapping.uncraftingTableOn(block), this.modelOutput)), plainVariant(TFModelTemplates.CUBE_BOTTOM_2_LAYER_TOP.create(block, TFTextureMapping.uncraftingTable(block), this.modelOutput))))));
		this.basicCtmBlock(TFBlocks.ARCTIC_FUR_BLOCK.value());
		this.wrapBlockItem(TFBlocks.STEELEAF_BLOCK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.IRONWOOD_BLOCK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.KNIGHTMETAL_BLOCK.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(ModelLocationUtils.getModelLocation(block)))));
		this.wrapBlockItem(TFBlocks.FIERY_BLOCK.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(ModelLocationUtils.getModelLocation(block)))));
		this.wrapBlockItem(TFBlocks.CARMINITE_BLOCK.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(ModelLocationUtils.getModelLocation(block)))));

		this.generateBush(TFBlocks.RASPBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.BLACKBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.BLUEBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.MALOBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.BLIGHTBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.DUSKBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.SKYBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.STINGBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.COPPER_OREBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.IRON_OREBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.GOLD_OREBERRY_BUSH.value(), false);
		this.generateBush(TFBlocks.ESSENCE_OREBERRY_BUSH.value(), true);

		this.generateSpecialModel(TFBlocks.BRAZIER.value(), TFBlocks.CANOPY_PLANKS.value(), _ -> ItemModelUtils.specialModel(TFCommon.prefix("item/brazier"), new BrazierSpecialRenderer.Unbaked()));
		this.wrapBlockItem(TFBlocks.SLIDER.value(), block -> this.blockStateOutput.accept(createRotatedPillarWithHorizontalVariant(block, plainVariant(ModelLocationUtils.getModelLocation(block)), plainVariant(ModelLocationUtils.getModelLocation(block, "_horiz")))));
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.CINDER_FURNACE.value(), plainVariant(ModelLocationUtils.getModelLocation(Blocks.FURNACE))));
		this.registerSimpleItemModel(TFBlocks.CINDER_FURNACE.value(), Identifier.withDefaultNamespace("block/furnace"));
		this.woodProvider(TFBlocks.CINDER_LOG.value()).logWithHorizontal(TFBlocks.CINDER_LOG.value()).wood(TFBlocks.CINDER_WOOD.value());
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.TWILIGHT_PORTAL_MINIATURE_STRUCTURE.value(), plainVariant(TFCommon.prefix("block/miniature/portal"))));
		this.generateMiniatureStructure(TFBlocks.TWILIGHT_PORTAL_MINIATURE_STRUCTURE.value(), TFCommon.prefix("block/miniature/portal"), new GrassColorSource(), true);
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.NAGA_COURTYARD_MINIATURE_STRUCTURE.value(), plainVariant(TFCommon.prefix("block/miniature/naga_courtyard"))));
		this.generateMiniatureStructure(TFBlocks.NAGA_COURTYARD_MINIATURE_STRUCTURE.value(), TFCommon.prefix("block/miniature/naga_courtyard"), new GrassColorSource(), true);
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.LICH_TOWER_MINIATURE_STRUCTURE.value(), plainVariant(TFCommon.prefix("block/miniature/lich_tower"))));
		this.generateMiniatureStructure(TFBlocks.LICH_TOWER_MINIATURE_STRUCTURE.value(), TFCommon.prefix("block/miniature/lich_tower"), false);
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.MINOTAUR_LABYRINTH_MINIATURE_STRUCTURE.value(), plainVariant(TFCommon.prefix("block/miniature/labyrinth"))));
		this.generateMiniatureStructure(TFBlocks.MINOTAUR_LABYRINTH_MINIATURE_STRUCTURE.value(), TFCommon.prefix("block/miniature/labyrinth"), true);
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.DARK_TOWER_MINIATURE_STRUCTURE.value(), plainVariant(TFCommon.prefix("block/miniature/dark_tower"))));
		this.generateMiniatureStructure(TFBlocks.DARK_TOWER_MINIATURE_STRUCTURE.value(), TFCommon.prefix("block/miniature/dark_tower"), false);
	}

	private void generateWoodBlocks() {
		this.wrapBlockItem(TFBlocks.ROOT_BLOCK.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.LIVEROOT_BLOCK.value(), this::createTrivialCube);

		this.woodProvider(TFBlocks.TWILIGHT_OAK_LOG.value()).logWithHorizontal(TFBlocks.TWILIGHT_OAK_LOG.value()).wood(TFBlocks.TWILIGHT_OAK_WOOD.value());
		this.woodProvider(TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.value()).logWithHorizontal(TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.value()).wood(TFBlocks.STRIPPED_TWILIGHT_OAK_WOOD.value());
		this.generateHollowLog(TFBlocks.TWILIGHT_OAK_LOG.value(), TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.value(), TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_VERTICAL.value(), TFBlocks.HOLLOW_TWILIGHT_OAK_LOG_CLIMBABLE.value());
		this.generateSapling(TFBlocks.TWILIGHT_OAK_SAPLING.value(), TFBlocks.POTTED_TWILIGHT_OAK_SAPLING.value(), PlantType.NOT_TINTED);
		this.createTintedLeaves(TFBlocks.TWILIGHT_OAK_LEAVES.value(), TexturedModel.createDefault(_ -> TextureMapping.cube(Blocks.OAK_LEAVES), ModelTemplates.LEAVES), -12012264);
		this.wrapBlockItem(TFBlocks.TWILIGHT_OAK_PLANKS.value(), this::createTrivialCube);
		TextureMapping twilightOak = TextureMapping.cube(TFBlocks.TWILIGHT_OAK_PLANKS.value());
		this.generateStairs(TFBlocks.TWILIGHT_OAK_STAIRS.value(), twilightOak);
		this.generateSlab(TFBlocks.TWILIGHT_OAK_SLAB.value(), TFBlocks.TWILIGHT_OAK_PLANKS.value(), twilightOak);
		this.generateButton(TFBlocks.TWILIGHT_OAK_BUTTON.value(), twilightOak);
		this.generateFence(TFBlocks.TWILIGHT_OAK_FENCE.value(), twilightOak);
		this.generateFenceGate(TFBlocks.TWILIGHT_OAK_GATE.value(), twilightOak);
		this.generatePressurePlate(TFBlocks.TWILIGHT_OAK_PLATE.value(), twilightOak);
		this.generateTrapdoor(TFBlocks.TWILIGHT_OAK_TRAPDOOR.value(), true);
		this.generateDoor(TFBlocks.TWILIGHT_OAK_DOOR.value(), false);
		this.generateSign(TFBlocks.TWILIGHT_OAK_SIGN.value(), TFBlocks.TWILIGHT_WALL_SIGN.value(), TFBlocks.TWILIGHT_OAK_PLANKS.value());
		this.generateHangingSign(TFBlocks.TWILIGHT_OAK_HANGING_SIGN.value(), TFBlocks.TWILIGHT_OAK_WALL_HANGING_SIGN.value(), TFBlocks.STRIPPED_TWILIGHT_OAK_LOG.value());
		this.generateBanister(TFBlocks.TWILIGHT_OAK_BANISTER.value(), twilightOak);
		this.generateDryingRack(TFBlocks.TWILIGHT_OAK_DRYING_RACK.value(), twilightOak);

		this.woodProvider(TFBlocks.CANOPY_LOG.value()).logWithHorizontal(TFBlocks.CANOPY_LOG.value()).wood(TFBlocks.CANOPY_WOOD.value());
		this.woodProvider(TFBlocks.STRIPPED_CANOPY_LOG.value()).logWithHorizontal(TFBlocks.STRIPPED_CANOPY_LOG.value()).wood(TFBlocks.STRIPPED_CANOPY_WOOD.value());
		this.generateHollowLog(TFBlocks.CANOPY_LOG.value(), TFBlocks.STRIPPED_CANOPY_LOG.value(), TFBlocks.HOLLOW_CANOPY_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_CANOPY_LOG_VERTICAL.value(), TFBlocks.HOLLOW_CANOPY_LOG_CLIMBABLE.value());
		this.generateSapling(TFBlocks.CANOPY_SAPLING.value(), TFBlocks.POTTED_CANOPY_SAPLING.value(), PlantType.NOT_TINTED);
		this.createTintedLeaves(TFBlocks.CANOPY_LEAVES.value(), TexturedModel.createDefault(_ -> TextureMapping.cube(Blocks.SPRUCE_LEAVES), ModelTemplates.LEAVES), -10380959);
		this.wrapBlockItem(TFBlocks.CANOPY_PLANKS.value(), this::createTrivialCube);
		TextureMapping canopy = TextureMapping.cube(TFBlocks.CANOPY_PLANKS.value());
		this.generateStairs(TFBlocks.CANOPY_STAIRS.value(), canopy);
		this.generateSlab(TFBlocks.CANOPY_SLAB.value(), TFBlocks.CANOPY_PLANKS.value(), canopy);
		this.generateButton(TFBlocks.CANOPY_BUTTON.value(), canopy);
		this.generateFence(TFBlocks.CANOPY_FENCE.value(), canopy);
		this.generateFenceGate(TFBlocks.CANOPY_GATE.value(), canopy);
		this.generatePressurePlate(TFBlocks.CANOPY_PLATE.value(), canopy);
		this.generateTrapdoor(TFBlocks.CANOPY_TRAPDOOR.value(), true);
		this.generateDoor(TFBlocks.CANOPY_DOOR.value(), false);
		this.generateSign(TFBlocks.CANOPY_SIGN.value(), TFBlocks.CANOPY_WALL_SIGN.value(), TFBlocks.CANOPY_PLANKS.value());
		this.generateHangingSign(TFBlocks.CANOPY_HANGING_SIGN.value(), TFBlocks.CANOPY_WALL_HANGING_SIGN.value(), TFBlocks.STRIPPED_CANOPY_LOG.value());
		this.generateBanister(TFBlocks.CANOPY_BANISTER.value(), canopy);
		this.generateDryingRack(TFBlocks.CANOPY_DRYING_RACK.value(), canopy);
		this.wrapBlockItem(TFBlocks.CANOPY_BOOKSHELF.value(), block -> this.blockStateOutput.accept(createSimpleBlock(block, plainVariant(ModelTemplates.CUBE_COLUMN.create(block, TextureMapping.column(TextureMapping.getBlockTexture(block), TextureMapping.getBlockTexture(TFBlocks.CANOPY_PLANKS.value())), this.modelOutput)))));
		this.generateChiseledBookshelf(TFBlocks.CHISELED_CANOPY_BOOKSHELF.value());
		this.wrapBlockItem(TFBlocks.CANOPY_WINDOW.value(), this::createTrivialCube);
		this.generatePaneBlock(TFBlocks.CANOPY_WINDOW.value(), TFBlocks.CANOPY_WINDOW_PANE.value());

		this.woodProvider(TFBlocks.MANGROVE_LOG.value()).logWithHorizontal(TFBlocks.MANGROVE_LOG.value()).wood(TFBlocks.MANGROVE_WOOD.value());
		this.woodProvider(TFBlocks.STRIPPED_MANGROVE_LOG.value()).logWithHorizontal(TFBlocks.STRIPPED_MANGROVE_LOG.value()).wood(TFBlocks.STRIPPED_MANGROVE_WOOD.value());
		this.generateHollowLog(TFBlocks.MANGROVE_LOG.value(), TFBlocks.STRIPPED_MANGROVE_LOG.value(), TFBlocks.HOLLOW_MANGROVE_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_MANGROVE_LOG_VERTICAL.value(), TFBlocks.HOLLOW_MANGROVE_LOG_CLIMBABLE.value());
		this.generateSapling(TFBlocks.MANGROVE_SAPLING.value(), TFBlocks.POTTED_MANGROVE_SAPLING.value(), PlantType.NOT_TINTED);
		this.createTintedLeaves(TFBlocks.MANGROVE_LEAVES.value(), TexturedModel.createDefault(_ -> TextureMapping.cube(Blocks.BIRCH_LEAVES), ModelTemplates.LEAVES), -8345771);
		this.wrapBlockItem(TFBlocks.MANGROVE_ROOT.value(), this::createTrivialCube);
		this.wrapBlockItem(TFBlocks.MANGROVE_PLANKS.value(), this::createTrivialCube);
		TextureMapping mangrove = TextureMapping.cube(TFBlocks.MANGROVE_PLANKS.value());
		this.generateStairs(TFBlocks.MANGROVE_STAIRS.value(), mangrove);
		this.generateSlab(TFBlocks.MANGROVE_SLAB.value(), TFBlocks.MANGROVE_PLANKS.value(), mangrove);
		this.generateButton(TFBlocks.MANGROVE_BUTTON.value(), mangrove);
		this.generateFence(TFBlocks.MANGROVE_FENCE.value(), mangrove);
		this.generateFenceGate(TFBlocks.MANGROVE_GATE.value(), mangrove);
		this.generatePressurePlate(TFBlocks.MANGROVE_PLATE.value(), mangrove);
		this.generateTrapdoor(TFBlocks.MANGROVE_TRAPDOOR.value(), true);
		this.generateDoor(TFBlocks.MANGROVE_DOOR.value(), false);
		this.generateSign(TFBlocks.MANGROVE_SIGN.value(), TFBlocks.MANGROVE_WALL_SIGN.value(), TFBlocks.MANGROVE_PLANKS.value());
		this.generateHangingSign(TFBlocks.MANGROVE_HANGING_SIGN.value(), TFBlocks.MANGROVE_WALL_HANGING_SIGN.value(), TFBlocks.STRIPPED_MANGROVE_LOG.value());
		this.generateBanister(TFBlocks.MANGROVE_BANISTER.value(), mangrove);
		this.generateDryingRack(TFBlocks.MANGROVE_DRYING_RACK.value(), mangrove);

		this.woodProvider(TFBlocks.DARK_LOG.value()).logWithHorizontal(TFBlocks.DARK_LOG.value()).wood(TFBlocks.DARK_WOOD.value());
		this.woodProvider(TFBlocks.STRIPPED_DARK_LOG.value()).logWithHorizontal(TFBlocks.STRIPPED_DARK_LOG.value()).wood(TFBlocks.STRIPPED_DARK_WOOD.value());
		this.generateHollowLog(TFBlocks.DARK_LOG.value(), TFBlocks.STRIPPED_DARK_LOG.value(), TFBlocks.HOLLOW_DARK_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_DARK_LOG_VERTICAL.value(), TFBlocks.HOLLOW_DARK_LOG_CLIMBABLE.value());
		this.generateSapling(TFBlocks.DARKWOOD_SAPLING.value(), TFBlocks.POTTED_DARKWOOD_SAPLING.value(), PlantType.NOT_TINTED);
		this.createTintedLeaves(TFBlocks.DARK_LEAVES.value(), TexturedModel.LEAVES, -12012264);
		this.blockStateOutput.accept(createSimpleBlock(TFBlocks.HARDENED_DARK_LEAVES.value(), plainVariant(ModelTemplates.LEAVES.create(TFBlocks.HARDENED_DARK_LEAVES.value(), TextureMapping.cube(TFBlocks.DARK_LEAVES.value()), this.modelOutput))));
		this.wrapBlockItem(TFBlocks.DARK_PLANKS.value(), this::createTrivialCube);
		TextureMapping dark = TextureMapping.cube(TFBlocks.DARK_PLANKS.value());
		this.generateStairs(TFBlocks.DARK_STAIRS.value(), dark);
		this.generateSlab(TFBlocks.DARK_SLAB.value(), TFBlocks.DARK_PLANKS.value(), dark);
		this.generateButton(TFBlocks.DARK_BUTTON.value(), dark);
		this.generateFence(TFBlocks.DARK_FENCE.value(), dark);
		this.generateFenceGate(TFBlocks.DARK_GATE.value(), dark);
		this.generatePressurePlate(TFBlocks.DARK_PLATE.value(), dark);
		this.generateTrapdoor(TFBlocks.DARK_TRAPDOOR.value(), true);
		this.generateDoor(TFBlocks.DARK_DOOR.value(), false);
		this.generateSign(TFBlocks.DARK_SIGN.value(), TFBlocks.DARK_WALL_SIGN.value(), TFBlocks.DARK_PLANKS.value());
		this.generateHangingSign(TFBlocks.DARK_HANGING_SIGN.value(), TFBlocks.DARK_WALL_HANGING_SIGN.value(), TFBlocks.STRIPPED_DARK_LOG.value());
		this.generateBanister(TFBlocks.DARK_BANISTER.value(), dark);
		this.generateDryingRack(TFBlocks.DARK_DRYING_RACK.value(), dark);

		this.woodProvider(TFBlocks.TIME_LOG.value()).logWithHorizontal(TFBlocks.TIME_LOG.value()).wood(TFBlocks.TIME_WOOD.value());
		this.woodProvider(TFBlocks.STRIPPED_TIME_LOG.value()).logWithHorizontal(TFBlocks.STRIPPED_TIME_LOG.value()).wood(TFBlocks.STRIPPED_TIME_WOOD.value());
		this.generateTreeCore(TFBlocks.TIME_LOG.value(), TFBlocks.TIME_LOG_CORE.value());
		this.generateHollowLog(TFBlocks.TIME_LOG.value(), TFBlocks.STRIPPED_TIME_LOG.value(), TFBlocks.HOLLOW_TIME_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_TIME_LOG_VERTICAL.value(), TFBlocks.HOLLOW_TIME_LOG_CLIMBABLE.value());
		this.generateSapling(TFBlocks.TIME_SAPLING.value(), TFBlocks.POTTED_TIME_SAPLING.value(), PlantType.NOT_TINTED);
		this.generateMagicLeaves(TFBlocks.TIME_LEAVES.value(), 180, 6986775);
		this.wrapBlockItem(TFBlocks.TIME_PLANKS.value(), this::createTrivialCube);
		TextureMapping time = TextureMapping.cube(TFBlocks.TIME_PLANKS.value());
		this.generateStairs(TFBlocks.TIME_STAIRS.value(), time);
		this.generateSlab(TFBlocks.TIME_SLAB.value(), TFBlocks.TIME_PLANKS.value(), time);
		this.generateButton(TFBlocks.TIME_BUTTON.value(), time);
		this.generateFence(TFBlocks.TIME_FENCE.value(), time);
		this.generateFenceGate(TFBlocks.TIME_GATE.value(), time);
		this.generatePressurePlate(TFBlocks.TIME_PLATE.value(), time);
		this.generateTrapdoor(TFBlocks.TIME_TRAPDOOR.value(), true);
		this.generateDoor(TFBlocks.TIME_DOOR.value(), false);
		this.generateSign(TFBlocks.TIME_SIGN.value(), TFBlocks.TIME_WALL_SIGN.value(), TFBlocks.TIME_PLANKS.value());
		this.generateHangingSign(TFBlocks.TIME_HANGING_SIGN.value(), TFBlocks.TIME_WALL_HANGING_SIGN.value(), TFBlocks.STRIPPED_TIME_LOG.value());
		this.generateBanister(TFBlocks.TIME_BANISTER.value(), time);
		this.generateDryingRack(TFBlocks.TIME_DRYING_RACK.value(), time);

		this.woodProvider(TFBlocks.TRANSFORMATION_LOG.value()).logWithHorizontal(TFBlocks.TRANSFORMATION_LOG.value()).wood(TFBlocks.TRANSFORMATION_WOOD.value());
		this.woodProvider(TFBlocks.STRIPPED_TRANSFORMATION_LOG.value()).logWithHorizontal(TFBlocks.STRIPPED_TRANSFORMATION_LOG.value()).wood(TFBlocks.STRIPPED_TRANSFORMATION_WOOD.value());
		this.generateTreeCore(TFBlocks.TRANSFORMATION_LOG.value(), TFBlocks.TRANSFORMATION_LOG_CORE.value());
		this.generateHollowLog(TFBlocks.TRANSFORMATION_LOG.value(), TFBlocks.STRIPPED_TRANSFORMATION_LOG.value(), TFBlocks.HOLLOW_TRANSFORMATION_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_TRANSFORMATION_LOG_VERTICAL.value(), TFBlocks.HOLLOW_TRANSFORMATION_LOG_CLIMBABLE.value());
		this.generateSapling(TFBlocks.TRANSFORMATION_SAPLING.value(), TFBlocks.POTTED_TRANSFORMATION_SAPLING.value(), PlantType.NOT_TINTED);
		this.generateMagicLeaves(TFBlocks.TRANSFORMATION_LEAVES.value(), 270, 7130346);
		this.wrapBlockItem(TFBlocks.TRANSFORMATION_PLANKS.value(), this::createTrivialCube);
		TextureMapping transformation = TextureMapping.cube(TFBlocks.TRANSFORMATION_PLANKS.value());
		this.generateStairs(TFBlocks.TRANSFORMATION_STAIRS.value(), transformation);
		this.generateSlab(TFBlocks.TRANSFORMATION_SLAB.value(), TFBlocks.TRANSFORMATION_PLANKS.value(), transformation);
		this.generateButton(TFBlocks.TRANSFORMATION_BUTTON.value(), transformation);
		this.generateFence(TFBlocks.TRANSFORMATION_FENCE.value(), transformation);
		this.generateFenceGate(TFBlocks.TRANSFORMATION_GATE.value(), transformation);
		this.generatePressurePlate(TFBlocks.TRANSFORMATION_PLATE.value(), transformation);
		this.generateTrapdoor(TFBlocks.TRANSFORMATION_TRAPDOOR.value(), true);
		this.generateDoor(TFBlocks.TRANSFORMATION_DOOR.value(), false);
		this.generateSign(TFBlocks.TRANSFORMATION_SIGN.value(), TFBlocks.TRANSFORMATION_WALL_SIGN.value(), TFBlocks.TRANSFORMATION_PLANKS.value());
		this.generateHangingSign(TFBlocks.TRANSFORMATION_HANGING_SIGN.value(), TFBlocks.TRANSFORMATION_WALL_HANGING_SIGN.value(), TFBlocks.STRIPPED_TRANSFORMATION_LOG.value());
		this.generateBanister(TFBlocks.TRANSFORMATION_BANISTER.value(), transformation);
		this.generateDryingRack(TFBlocks.TRANSFORMATION_DRYING_RACK.value(), transformation);

		this.woodProvider(TFBlocks.MINING_LOG.value()).logWithHorizontal(TFBlocks.MINING_LOG.value()).wood(TFBlocks.MINING_WOOD.value());
		this.woodProvider(TFBlocks.STRIPPED_MINING_LOG.value()).logWithHorizontal(TFBlocks.STRIPPED_MINING_LOG.value()).wood(TFBlocks.STRIPPED_MINING_WOOD.value());
		this.generateTreeCore(TFBlocks.MINING_LOG.value(), TFBlocks.MINING_LOG_CORE.value());
		this.generateHollowLog(TFBlocks.MINING_LOG.value(), TFBlocks.STRIPPED_MINING_LOG.value(), TFBlocks.HOLLOW_MINING_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_MINING_LOG_VERTICAL.value(), TFBlocks.HOLLOW_MINING_LOG_CLIMBABLE.value());
		this.generateSapling(TFBlocks.MINING_SAPLING.value(), TFBlocks.POTTED_MINING_SAPLING.value(), PlantType.NOT_TINTED);
		this.generateMagicLeaves(TFBlocks.MINING_LEAVES.value(), 90, 16576836);
		this.wrapBlockItem(TFBlocks.MINING_PLANKS.value(), this::createTrivialCube);
		TextureMapping mining = TextureMapping.cube(TFBlocks.MINING_PLANKS.value());
		this.generateStairs(TFBlocks.MINING_STAIRS.value(), mining);
		this.generateSlab(TFBlocks.MINING_SLAB.value(), TFBlocks.MINING_PLANKS.value(), mining);
		this.generateButton(TFBlocks.MINING_BUTTON.value(), mining);
		this.generateFence(TFBlocks.MINING_FENCE.value(), mining);
		this.generateFenceGate(TFBlocks.MINING_GATE.value(), mining);
		this.generatePressurePlate(TFBlocks.MINING_PLATE.value(), mining);
		this.generateTrapdoor(TFBlocks.MINING_TRAPDOOR.value(), true);
		this.generateDoor(TFBlocks.MINING_DOOR.value(), false);
		this.generateSign(TFBlocks.MINING_SIGN.value(), TFBlocks.MINING_WALL_SIGN.value(), TFBlocks.MINING_PLANKS.value());
		this.generateHangingSign(TFBlocks.MINING_HANGING_SIGN.value(), TFBlocks.MINING_WALL_HANGING_SIGN.value(), TFBlocks.STRIPPED_MINING_LOG.value());
		this.generateBanister(TFBlocks.MINING_BANISTER.value(), mining);
		this.generateDryingRack(TFBlocks.MINING_DRYING_RACK.value(), mining);

		this.woodProvider(TFBlocks.SORTING_LOG.value()).logWithHorizontal(TFBlocks.SORTING_LOG.value()).wood(TFBlocks.SORTING_WOOD.value());
		this.woodProvider(TFBlocks.STRIPPED_SORTING_LOG.value()).logWithHorizontal(TFBlocks.STRIPPED_SORTING_LOG.value()).wood(TFBlocks.STRIPPED_SORTING_WOOD.value());
		this.generateTreeCore(TFBlocks.SORTING_LOG.value(), TFBlocks.SORTING_LOG_CORE.value());
		this.generateHollowLog(TFBlocks.SORTING_LOG.value(), TFBlocks.STRIPPED_SORTING_LOG.value(), TFBlocks.HOLLOW_SORTING_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_SORTING_LOG_VERTICAL.value(), TFBlocks.HOLLOW_SORTING_LOG_CLIMBABLE.value());
		this.generateSapling(TFBlocks.SORTING_SAPLING.value(), TFBlocks.POTTED_SORTING_SAPLING.value(), PlantType.NOT_TINTED);
		this.wrapTintedBlockItem(TFBlocks.SORTING_LEAVES.value(), ItemModelUtils.constantTint(3558403), _ -> this.generateSortingLeaves());
		this.wrapBlockItem(TFBlocks.SORTING_PLANKS.value(), this::createTrivialCube);
		TextureMapping sorting = TextureMapping.cube(TFBlocks.SORTING_PLANKS.value());
		this.generateStairs(TFBlocks.SORTING_STAIRS.value(), sorting);
		this.generateSlab(TFBlocks.SORTING_SLAB.value(), TFBlocks.SORTING_PLANKS.value(), sorting);
		this.generateButton(TFBlocks.SORTING_BUTTON.value(), sorting);
		this.generateFence(TFBlocks.SORTING_FENCE.value(), sorting);
		this.generateFenceGate(TFBlocks.SORTING_GATE.value(), sorting);
		this.generatePressurePlate(TFBlocks.SORTING_PLATE.value(), sorting);
		this.generateTrapdoor(TFBlocks.SORTING_TRAPDOOR.value(), true);
		this.generateDoor(TFBlocks.SORTING_DOOR.value(), true);
		this.generateSign(TFBlocks.SORTING_SIGN.value(), TFBlocks.SORTING_WALL_SIGN.value(), TFBlocks.SORTING_PLANKS.value());
		this.generateHangingSign(TFBlocks.SORTING_HANGING_SIGN.value(), TFBlocks.SORTING_WALL_HANGING_SIGN.value(), TFBlocks.STRIPPED_SORTING_LOG.value());
		this.generateBanister(TFBlocks.SORTING_BANISTER.value(), sorting);
		this.generateDryingRack(TFBlocks.SORTING_DRYING_RACK.value(), sorting);

		this.generateSapling(TFBlocks.HOLLOW_OAK_SAPLING.value(), TFBlocks.POTTED_HOLLOW_OAK_SAPLING.value(), PlantType.NOT_TINTED);
		this.createTintedLeaves(TFBlocks.RAINBOW_OAK_LEAVES.value(), TexturedModel.createDefault(_ -> TextureMapping.cube(Blocks.OAK_LEAVES), ModelTemplates.LEAVES), -12012264);
		this.generateSapling(TFBlocks.RAINBOW_OAK_SAPLING.value(), TFBlocks.POTTED_RAINBOW_OAK_SAPLING.value(), PlantType.NOT_TINTED);

		this.createTFChest(TFBlocks.TWILIGHT_OAK_CHEST.value(), TFBlocks.TWILIGHT_OAK_PLANKS.value(), TFCommon.prefix("twilight_oak/normal"));
		this.createTFChest(TFBlocks.CANOPY_CHEST.value(), TFBlocks.CANOPY_PLANKS.value(), TFCommon.prefix("canopy/normal"));
		this.createTFChest(TFBlocks.MANGROVE_CHEST.value(), TFBlocks.MANGROVE_PLANKS.value(), TFCommon.prefix("mangrove/normal"));
		this.createTFChest(TFBlocks.DARK_CHEST.value(), TFBlocks.DARK_PLANKS.value(), TFCommon.prefix("darkwood/normal"));
		this.createTFChest(TFBlocks.TIME_CHEST.value(), TFBlocks.TIME_PLANKS.value(), TFCommon.prefix("time/normal"));
		this.createTFChest(TFBlocks.TRANSFORMATION_CHEST.value(), TFBlocks.TRANSFORMATION_PLANKS.value(), TFCommon.prefix("transformation/normal"));
		this.createTFChest(TFBlocks.MINING_CHEST.value(), TFBlocks.MINING_PLANKS.value(), TFCommon.prefix("mining/normal"));
		this.createTFChest(TFBlocks.SORTING_CHEST.value(), TFBlocks.SORTING_PLANKS.value(), TFCommon.prefix("sorting/normal"));

		this.createTFChest(TFBlocks.TWILIGHT_OAK_TRAPPED_CHEST.value(), TFBlocks.TWILIGHT_OAK_PLANKS.value(), TFCommon.prefix("twilight_oak/trapped"));
		this.createTFChest(TFBlocks.CANOPY_TRAPPED_CHEST.value(), TFBlocks.CANOPY_PLANKS.value(), TFCommon.prefix("canopy/trapped"));
		this.createTFChest(TFBlocks.MANGROVE_TRAPPED_CHEST.value(), TFBlocks.MANGROVE_PLANKS.value(), TFCommon.prefix("mangrove/trapped"));
		this.createTFChest(TFBlocks.DARK_TRAPPED_CHEST.value(), TFBlocks.DARK_PLANKS.value(), TFCommon.prefix("darkwood/trapped"));
		this.createTFChest(TFBlocks.TIME_TRAPPED_CHEST.value(), TFBlocks.TIME_PLANKS.value(), TFCommon.prefix("time/trapped"));
		this.createTFChest(TFBlocks.TRANSFORMATION_TRAPPED_CHEST.value(), TFBlocks.TRANSFORMATION_PLANKS.value(), TFCommon.prefix("transformation/trapped"));
		this.createTFChest(TFBlocks.MINING_TRAPPED_CHEST.value(), TFBlocks.MINING_PLANKS.value(), TFCommon.prefix("mining/trapped"));
		this.createTFChest(TFBlocks.SORTING_TRAPPED_CHEST.value(), TFBlocks.SORTING_PLANKS.value(), TFCommon.prefix("sorting/trapped"));

		this.generateHollowLog(Blocks.OAK_LOG, Blocks.STRIPPED_OAK_LOG, TFBlocks.HOLLOW_OAK_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_OAK_LOG_VERTICAL.value(), TFBlocks.HOLLOW_OAK_LOG_CLIMBABLE.value());
		this.generateBanister(TFBlocks.OAK_BANISTER.value(), TextureMapping.cube(Blocks.OAK_PLANKS));
		this.generateDryingRack(TFBlocks.OAK_DRYING_RACK.value(), TextureMapping.cube(Blocks.OAK_PLANKS));
		this.generateHollowLog(Blocks.SPRUCE_LOG, Blocks.STRIPPED_SPRUCE_LOG, TFBlocks.HOLLOW_SPRUCE_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_SPRUCE_LOG_VERTICAL.value(), TFBlocks.HOLLOW_SPRUCE_LOG_CLIMBABLE.value());
		this.generateBanister(TFBlocks.SPRUCE_BANISTER.value(), TextureMapping.cube(Blocks.SPRUCE_PLANKS));
		this.generateDryingRack(TFBlocks.SPRUCE_DRYING_RACK.value(), TextureMapping.cube(Blocks.SPRUCE_PLANKS));
		this.generateHollowLog(Blocks.BIRCH_LOG, Blocks.STRIPPED_BIRCH_LOG, TFBlocks.HOLLOW_BIRCH_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_BIRCH_LOG_VERTICAL.value(), TFBlocks.HOLLOW_BIRCH_LOG_CLIMBABLE.value());
		this.generateBanister(TFBlocks.BIRCH_BANISTER.value(), TextureMapping.cube(Blocks.BIRCH_PLANKS));
		this.generateDryingRack(TFBlocks.BIRCH_DRYING_RACK.value(), TextureMapping.cube(Blocks.BIRCH_PLANKS));
		this.generateHollowLog(Blocks.JUNGLE_LOG, Blocks.STRIPPED_JUNGLE_LOG, TFBlocks.HOLLOW_JUNGLE_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_JUNGLE_LOG_VERTICAL.value(), TFBlocks.HOLLOW_JUNGLE_LOG_CLIMBABLE.value());
		this.generateBanister(TFBlocks.JUNGLE_BANISTER.value(), TextureMapping.cube(Blocks.JUNGLE_PLANKS));
		this.generateDryingRack(TFBlocks.JUNGLE_DRYING_RACK.value(), TextureMapping.cube(Blocks.JUNGLE_PLANKS));
		this.generateHollowLog(Blocks.ACACIA_LOG, Blocks.STRIPPED_ACACIA_LOG, TFBlocks.HOLLOW_ACACIA_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_ACACIA_LOG_VERTICAL.value(), TFBlocks.HOLLOW_ACACIA_LOG_CLIMBABLE.value());
		this.generateBanister(TFBlocks.ACACIA_BANISTER.value(), TextureMapping.cube(Blocks.ACACIA_PLANKS));
		this.generateDryingRack(TFBlocks.ACACIA_DRYING_RACK.value(), TextureMapping.cube(Blocks.ACACIA_PLANKS));
		this.generateHollowLog(Blocks.DARK_OAK_LOG, Blocks.STRIPPED_DARK_OAK_LOG, TFBlocks.HOLLOW_DARK_OAK_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_DARK_OAK_LOG_VERTICAL.value(), TFBlocks.HOLLOW_DARK_OAK_LOG_CLIMBABLE.value());
		this.generateBanister(TFBlocks.DARK_OAK_BANISTER.value(), TextureMapping.cube(Blocks.DARK_OAK_PLANKS));
		this.generateDryingRack(TFBlocks.DARK_OAK_DRYING_RACK.value(), TextureMapping.cube(Blocks.DARK_OAK_PLANKS));
		this.generateHollowLog(Blocks.CRIMSON_STEM, Blocks.STRIPPED_CRIMSON_STEM, TFBlocks.HOLLOW_CRIMSON_STEM_HORIZONTAL.value(), TFBlocks.HOLLOW_CRIMSON_STEM_VERTICAL.value(), TFBlocks.HOLLOW_CRIMSON_STEM_CLIMBABLE.value());
		this.generateBanister(TFBlocks.CRIMSON_BANISTER.value(), TextureMapping.cube(Blocks.CRIMSON_PLANKS));
		this.generateDryingRack(TFBlocks.CRIMSON_DRYING_RACK.value(), TextureMapping.cube(Blocks.CRIMSON_PLANKS));
		this.generateHollowLog(Blocks.WARPED_STEM, Blocks.STRIPPED_WARPED_STEM, TFBlocks.HOLLOW_WARPED_STEM_HORIZONTAL.value(), TFBlocks.HOLLOW_WARPED_STEM_VERTICAL.value(), TFBlocks.HOLLOW_WARPED_STEM_CLIMBABLE.value());
		this.generateBanister(TFBlocks.WARPED_BANISTER.value(), TextureMapping.cube(Blocks.WARPED_PLANKS));
		this.generateDryingRack(TFBlocks.WARPED_DRYING_RACK.value(), TextureMapping.cube(Blocks.WARPED_PLANKS));
		this.generateHollowLog(Blocks.MANGROVE_LOG, Blocks.STRIPPED_MANGROVE_LOG, TFBlocks.HOLLOW_VANGROVE_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_VANGROVE_LOG_VERTICAL.value(), TFBlocks.HOLLOW_VANGROVE_LOG_CLIMBABLE.value());
		this.generateBanister(TFBlocks.VANGROVE_BANISTER.value(), TextureMapping.cube(Blocks.MANGROVE_PLANKS));
		this.generateDryingRack(TFBlocks.VANGROVE_DRYING_RACK.value(), TextureMapping.cube(Blocks.MANGROVE_PLANKS));
		this.generateHollowLog(Blocks.CHERRY_LOG, Blocks.STRIPPED_CHERRY_LOG, TFBlocks.HOLLOW_CHERRY_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_CHERRY_LOG_VERTICAL.value(), TFBlocks.HOLLOW_CHERRY_LOG_CLIMBABLE.value());
		this.generateBanister(TFBlocks.CHERRY_BANISTER.value(), TextureMapping.cube(Blocks.CHERRY_PLANKS));
		this.generateDryingRack(TFBlocks.CHERRY_DRYING_RACK.value(), TextureMapping.cube(Blocks.CHERRY_PLANKS));
		this.generateBanister(TFBlocks.BAMBOO_BANISTER.value(), TextureMapping.cube(Blocks.BAMBOO_PLANKS));
		this.generateDryingRack(TFBlocks.BAMBOO_DRYING_RACK.value(), TextureMapping.cube(Blocks.BAMBOO_PLANKS));
		this.generateHollowLog(Blocks.PALE_OAK_LOG, Blocks.STRIPPED_PALE_OAK_LOG, TFBlocks.HOLLOW_PALE_OAK_LOG_HORIZONTAL.value(), TFBlocks.HOLLOW_PALE_OAK_LOG_VERTICAL.value(), TFBlocks.HOLLOW_PALE_OAK_LOG_CLIMBABLE.value());
		this.generateBanister(TFBlocks.PALE_OAK_BANISTER.value(), TextureMapping.cube(Blocks.PALE_OAK_PLANKS));
		this.generateDryingRack(TFBlocks.PALE_OAK_DRYING_RACK.value(), TextureMapping.cube(Blocks.PALE_OAK_PLANKS));
	}
}
