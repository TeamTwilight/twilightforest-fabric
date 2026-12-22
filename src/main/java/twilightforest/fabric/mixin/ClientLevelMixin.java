package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.WritableLevelData;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.asmhooks.EntityHooks;
import twilightforest.client.TwilightForestRenderInfo;
import twilightforest.fabric.TFCommonHooks;
import twilightforest.fabric.interfaces.extensions.TwilightForestClientLevelExtension;
import twilightforest.fabric.util.PartEntity;
import twilightforest.init.TFDimension;
import twilightforest.init.TFParticleType;
import twilightforest.tags.TFBlockTags;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Mixin(ClientLevel.class)
abstract class ClientLevelMixin extends Level implements TwilightForestClientLevelExtension {
	protected ClientLevelMixin(WritableLevelData levelData, ResourceKey<Level> dimension, RegistryAccess registryAccess, Holder<DimensionType> dimensionTypeRegistration, boolean isClientSide, boolean isDebug, long biomeZoomSeed, int maxChainedNeighborUpdates) {
		super(levelData, dimension, registryAccess, dimensionTypeRegistration, isClientSide, isDebug, biomeZoomSeed, maxChainedNeighborUpdates);
	}

	@Unique
	private final List<PartEntity<?>> tf$multipartParts = new ArrayList<>();

	@Override
	public Collection<? extends PartEntity<?>> twilightforest$parts() {
		return tf$multipartParts;
	}

	@Override
	public void twilightforest$addClientMultipart(PartEntity<?> partEntity) {
		tf$multipartParts.add(partEntity);
	}

	@Override
	public void twilightforest$removeClientMultipart(PartEntity<?> partEntity) {
		tf$multipartParts.remove(partEntity);
	}

	@Shadow
	@Final
	private Minecraft minecraft;

	@Inject(
		method = "tickWeatherEffects()V",
		at = @At("HEAD"),
		cancellable = true
	)
	private void tf$tickWeatherEffects(CallbackInfo ci) {
		ClientLevel self = (ClientLevel) (Object) this;
		if (self.dimensionTypeRegistration().is(TFDimension.TWILIGHT_DIM_TYPE) && TwilightForestRenderInfo.tickRain(self, self.getGameTime(), this.minecraft.gameRenderer.mainCamera()))
			ci.cancel();
	}

	@WrapOperation(
		method = "tickNonPassenger(Lnet/minecraft/world/entity/Entity;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;tick()V"
		)
	)
	private void tf$tickNonPassenger(
		Entity instance,
		Operation<Void> original
	) {
		original.call(instance);
		TFCommonHooks.updateShields(instance);
		EntityHooks.preventHostileMountCrouching(instance);
		TFCommonHooks.updateOtherModifiers(instance);
	}

	@ModifyExpressionValue(
		method = "addBreakingBlockEffects(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;Z)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;shouldSpawnTerrainParticles()Z"
		)
	)
	private boolean tf$addBreakingBlockEffects(
		boolean original,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(argsOnly = true, name = "direction") Direction direction,
		@Local(name = "blockState") BlockState blockState
	) {
		ClientLevel self = (ClientLevel) (Object) this;
		if (blockState.is(TFBlockTags.CLOUDS)) {
			if (self.getRandom().nextBoolean()) {
				BlockState blockstate = self.getBlockState(pos);
				if (blockstate.getRenderShape() != RenderShape.INVISIBLE) {
					int posX = pos.getX();
					int posY = pos.getY();
					int posZ = pos.getZ();

					AABB aabb = blockstate.getShape(self, pos).bounds();
					double x = (double) posX + self.getRandom().nextDouble() * (aabb.maxX - aabb.minX - (double) 0.2F) + (double) 0.1F + aabb.minX;
					double y = (double) posY + self.getRandom().nextDouble() * (aabb.maxY - aabb.minY - (double) 0.2F) + (double) 0.1F + aabb.minY;
					double z = (double) posZ + self.getRandom().nextDouble() * (aabb.maxZ - aabb.minZ - (double) 0.2F) + (double) 0.1F + aabb.minZ;

					if (direction == Direction.DOWN)
						y = (double) posY + aabb.minY - (double) 0.1F;
					if (direction == Direction.UP)
						y = (double) posY + aabb.maxY + (double) 0.1F;

					if (direction == Direction.NORTH)
						z = (double) posZ + aabb.minZ - (double) 0.1F;
					if (direction == Direction.SOUTH)
						z = (double) posZ + aabb.maxZ + (double) 0.1F;

					if (direction == Direction.WEST)
						x = (double) posX + aabb.minX - (double) 0.1F;
					if (direction == Direction.EAST)
						x = (double) posX + aabb.maxX + (double) 0.1F;

					Particle particle = this.minecraft.particleEngine.createParticle(TFParticleType.CLOUD_PUFF.value(), x, y, z, (double) direction.getStepX() * 0.01D, (double) direction.getStepY() * 0.01D, (double) direction.getStepZ() * 0.01D);
					if (particle == null)
						return true;
					this.minecraft.particleEngine.add(particle);
				}
			}
			return true;
		}
		return original;
	}


	@ModifyExpressionValue(
		method = "addDestroyBlockEffect(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;shouldSpawnTerrainParticles()Z"
		)
	)
	private boolean tf$addDestroyBlockEffect(
		boolean original,
		@Local(argsOnly = true, name = "pos") BlockPos pos,
		@Local(argsOnly = true, name = "blockState") BlockState blockState
	) {
		ClientLevel self = (ClientLevel) (Object) this;
		if (blockState.is(TFBlockTags.CLOUDS)) {
			blockState.getShape(self, pos).forAllBoxes((boxX, boxY, boxZ, boxX1, boxY1, boxZ1) -> {
				double xSize = Math.min(1.0D, boxX1 - boxX);
				double ySize = Math.min(1.0D, boxY1 - boxY);
				double zSize = Math.min(1.0D, boxZ1 - boxZ);

				int xMax = Math.max(2, Mth.ceil(xSize / 0.25D));
				int yMax = Math.max(2, Mth.ceil(ySize / 0.25D));
				int zMax = Math.max(2, Mth.ceil(zSize / 0.25D));

				for (int xSlice = 0; xSlice < xMax; ++xSlice) {
					if (self.getRandom().nextInt(3) == 1)
						continue;
					for (int ySlice = 0; ySlice < yMax; ++ySlice) {
						if (self.getRandom().nextInt(3) == 1)
							continue;
						for (int zSlice = 0; zSlice < zMax; ++zSlice) {
							if (self.getRandom().nextInt(3) == 1)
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

							Particle particle = this.minecraft.particleEngine.createParticle(TFParticleType.CLOUD_PUFF.value(), (double) pos.getX() + x, (double) pos.getY() + y, (double) pos.getZ() + z, speedX, speedY, speedZ);
							if (particle == null)
								return;
							this.minecraft.particleEngine.add(particle);
						}
					}
				}
			});
			return false;
		}
		return original;
	}
}
