package twilightforest.client.event;

import com.google.common.reflect.TypeToken;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.PartNames;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.extensions.common.IClientBlockExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.map.RegisterMapDecorationRenderersEvent;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import tamaized.beanification.Component;
import twilightforest.block.AbstractTrophyBlock;
import twilightforest.client.*;
import twilightforest.client.model.armor.*;
import twilightforest.client.model.entity.*;
import twilightforest.client.particle.*;
import twilightforest.client.properties.*;
import twilightforest.client.renderer.block.*;
import twilightforest.client.renderer.entity.*;
import twilightforest.client.renderer.entity.layers.IceLayer;
import twilightforest.client.renderer.entity.layers.ShieldLayer;
import twilightforest.client.renderer.map.ConqueredMapIconRenderer;
import twilightforest.client.renderer.map.MagicMapPlayerIconRenderer;
import twilightforest.client.renderer.special.*;
import twilightforest.init.*;
import twilightforest.potions.FrostedEffect;

@Component
public class ClientRegistrationEvents {

	private void setup() {
		bus.addListener(this::registerClientExtensions);
		bus.addListener(this::registerMapDecorators);
		bus.addListener(this::registerCustomRenderData);
	}

	private void registerClientExtensions(RegisterClientExtensionsEvent event) {
		event.registerBlock(new IClientBlockExtensions() {
			@Override
			public boolean addHitEffects(BlockState state, Level level, BlockPos pos, Direction face, ParticleEngine manager) {
				if (level.getRandom().nextBoolean()) {
					BlockState blockstate = level.getBlockState(pos);
					if (blockstate.getRenderShape() != RenderShape.INVISIBLE) {
						int posX = pos.getX();
						int posY = pos.getY();
						int posZ = pos.getZ();

						AABB aabb = blockstate.getShape(level, pos).bounds();
						double x = (double) posX + level.getRandom().nextDouble() * (aabb.maxX - aabb.minX - (double) 0.2F) + (double) 0.1F + aabb.minX;
						double y = (double) posY + level.getRandom().nextDouble() * (aabb.maxY - aabb.minY - (double) 0.2F) + (double) 0.1F + aabb.minY;
						double z = (double) posZ + level.getRandom().nextDouble() * (aabb.maxZ - aabb.minZ - (double) 0.2F) + (double) 0.1F + aabb.minZ;

						if (face == Direction.DOWN)
							y = (double) posY + aabb.minY - (double) 0.1F;
						if (face == Direction.UP)
							y = (double) posY + aabb.maxY + (double) 0.1F;

						if (face == Direction.NORTH)
							z = (double) posZ + aabb.minZ - (double) 0.1F;
						if (face == Direction.SOUTH)
							z = (double) posZ + aabb.maxZ + (double) 0.1F;

						if (face == Direction.WEST)
							x = (double) posX + aabb.minX - (double) 0.1F;
						if (face == Direction.EAST)
							x = (double) posX + aabb.maxX + (double) 0.1F;

						Particle particle = Minecraft.getInstance().particleEngine.createParticle(TFParticleType.CLOUD_PUFF.value(), x, y, z, (double) face.getStepX() * 0.01D, (double) face.getStepY() * 0.01D, (double) face.getStepZ() * 0.01D);
						if (particle == null)
							return true;
						manager.add(particle);
					}
				}
				return true;
			}

			@Override
			public boolean addDestroyEffects(BlockState state, Level level, BlockPos pos, ParticleEngine manager) {
				state.getShape(level, pos).forAllBoxes((boxX, boxY, boxZ, boxX1, boxY1, boxZ1) -> {
					double xSize = Math.min(1.0D, boxX1 - boxX);
					double ySize = Math.min(1.0D, boxY1 - boxY);
					double zSize = Math.min(1.0D, boxZ1 - boxZ);

					int xMax = Math.max(2, Mth.ceil(xSize / 0.25D));
					int yMax = Math.max(2, Mth.ceil(ySize / 0.25D));
					int zMax = Math.max(2, Mth.ceil(zSize / 0.25D));

					for (int xSlice = 0; xSlice < xMax; ++xSlice) {
						if (level.getRandom().nextInt(3) == 1)
							continue;
						for (int ySlice = 0; ySlice < yMax; ++ySlice) {
							if (level.getRandom().nextInt(3) == 1)
								continue;
							for (int zSlice = 0; zSlice < zMax; ++zSlice) {
								if (level.getRandom().nextInt(3) == 1)
									continue;

								double speedX = ((double) xSlice + 0.5D) / (double) xMax;
								double speedY = ((double) ySlice + 0.5D) / (double) yMax;
								double speedZ = ((double) zSlice + 0.5D) / (double) zMax;

								double x = speedX * xSize + boxX;
								double y = speedY * ySize + boxY;
								double z = speedZ * zSize + boxZ;

								speedX = (speedX - 0.5D) * 0.05D;
								speedY = (speedY - 0.5D) * 0.05D;
								speedZ = (speedZ - 0.5D) * 0.05D;

								Particle particle = Minecraft.getInstance().particleEngine.createParticle(TFParticleType.CLOUD_PUFF.value(), (double) pos.getX() + x, (double) pos.getY() + y, (double) pos.getZ() + z, speedX, speedY, speedZ);
								if (particle == null)
									return;
								manager.add(particle);
							}
						}
					}
				});
				return true;
			}
		}, TFBlocks.WISPY_CLOUD.value(), TFBlocks.RAINY_CLOUD.value(), TFBlocks.SNOWY_CLOUD.value(), TFBlocks.FLUFFY_CLOUD.value());
	}

	private void registerMapDecorators(RegisterMapDecorationRenderersEvent event) {
		event.register(MapDecorationTypes.PLAYER.value(), new MagicMapPlayerIconRenderer());
		event.register(TFMapDecorations.QUEST_GROVE.value(), new ConqueredMapIconRenderer());
		event.register(TFMapDecorations.NAGA_COURTYARD.value(), new ConqueredMapIconRenderer());
		event.register(TFMapDecorations.LICH_TOWER.value(), new ConqueredMapIconRenderer());
		event.register(TFMapDecorations.LABYRINTH.value(), new ConqueredMapIconRenderer());
		event.register(TFMapDecorations.HYDRA_LAIR.value(), new ConqueredMapIconRenderer());
		event.register(TFMapDecorations.KNIGHT_STRONGHOLD.value(), new ConqueredMapIconRenderer());
		event.register(TFMapDecorations.DARK_TOWER.value(), new ConqueredMapIconRenderer());
		event.register(TFMapDecorations.YETI_LAIR.value(), new ConqueredMapIconRenderer());
		event.register(TFMapDecorations.AURORA_PALACE.value(), new ConqueredMapIconRenderer());
		event.register(TFMapDecorations.FINAL_CASTLE.value(), new ConqueredMapIconRenderer());
	}

	private void registerCustomRenderData(RegisterRenderStateModifiersEvent event) {
		event.registerMapModifier(new MagicMapPlayerIconRenderer());
		ConqueredMapIconRenderer conquered = new ConqueredMapIconRenderer();
		event.registerMapDecorationModifier(TFMapDecorations.QUEST_GROVE.unwrapKey().orElseThrow(), conquered);
		event.registerMapDecorationModifier(TFMapDecorations.NAGA_COURTYARD.unwrapKey().orElseThrow(), conquered);
		event.registerMapDecorationModifier(TFMapDecorations.LICH_TOWER.unwrapKey().orElseThrow(), conquered);
		event.registerMapDecorationModifier(TFMapDecorations.LABYRINTH.unwrapKey().orElseThrow(), conquered);
		event.registerMapDecorationModifier(TFMapDecorations.HYDRA_LAIR.unwrapKey().orElseThrow(), conquered);
		event.registerMapDecorationModifier(TFMapDecorations.KNIGHT_STRONGHOLD.unwrapKey().orElseThrow(), conquered);
		event.registerMapDecorationModifier(TFMapDecorations.DARK_TOWER.unwrapKey().orElseThrow(), conquered);
		event.registerMapDecorationModifier(TFMapDecorations.YETI_LAIR.unwrapKey().orElseThrow(), conquered);
		event.registerMapDecorationModifier(TFMapDecorations.AURORA_PALACE.unwrapKey().orElseThrow(), conquered);
		event.registerMapDecorationModifier(TFMapDecorations.FINAL_CASTLE.unwrapKey().orElseThrow(), conquered);

		event.registerEntityModifier(new TypeToken<LivingEntityRenderer<LivingEntity, LivingEntityRenderState, ?>>() {}, (LivingEntity living, LivingEntityRenderState state) -> {
			if (living.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof BlockItem head && head.getBlock() instanceof AbstractTrophyBlock)
				state.overrideModelPartVisibility(PartNames.HEAD, false);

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
	}
}