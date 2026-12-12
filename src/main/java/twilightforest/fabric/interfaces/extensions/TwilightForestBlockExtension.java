package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BeaconBeamBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathType;
import org.jspecify.annotations.Nullable;

public interface TwilightForestBlockExtension {

	default @Nullable PushReaction twilightforest$getPistonPushReaction(BlockState state) {
		return null;
	}

	default boolean twilightforest$onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, ItemStack toolStack, boolean willHarvest, FluidState fluid) {
		if (level.isClientSide())
			return level.setBlock(pos, fluid.createLegacyBlock(), 11);
		else
			return level.removeBlock(pos, false);
	}

	default Integer twilightforest$getBeaconColorMultiplier(BlockState state, LevelReader level, BlockPos pos, BlockPos beaconPos) {
		if (!(self() instanceof BeaconBeamBlock beaconBeamBlock))
			throw new AssertionError();
		return beaconBeamBlock.getColor().getTextureDiffuseColor();
	}

	default float twilightforest$getExplosionResistance(BlockState state, BlockGetter level, BlockPos pos, Explosion explosion) {
		return self().getExplosionResistance();
	}

	default boolean twilightforest$canEntityDestroy(BlockState state, BlockGetter level, BlockPos pos, Entity entity) {
		if (entity instanceof EnderDragon)
			return !this.self().defaultBlockState().is(BlockTags.DRAGON_IMMUNE);
		else if ((entity instanceof WitherBoss) || (entity instanceof WitherSkull))
			return state.isAir() || WitherBoss.canDestroy(state);

		return true;
	}

	default @Nullable PathType twilightforest$getBlockPathType(BlockState state, BlockGetter level, BlockPos pos, @Nullable Mob mob) {
		return state.getBlock() == Blocks.LAVA ? PathType.LAVA : (self() == Blocks.FIRE || self() == Blocks.LAVA) ? PathType.FIRE : null;
	}

	default boolean twilightforest$isStickyBlock(BlockState state) {
		return state.getBlock() == Blocks.SLIME_BLOCK || state.getBlock() == Blocks.HONEY_BLOCK;
	}

	default boolean twilightforest$canStickTo(BlockState state, BlockState other) {
		if (state.getBlock() == Blocks.HONEY_BLOCK && other.getBlock() == Blocks.SLIME_BLOCK)
			return false;
		if (state.getBlock() == Blocks.SLIME_BLOCK && other.getBlock() == Blocks.HONEY_BLOCK)
			return false;
		return state.twilightforest$isStickyBlock() || other.twilightforest$isStickyBlock();
	}

	default boolean twilightforest$isScaffolding(BlockState state, LevelReader level, BlockPos pos, LivingEntity entity) {
		return state.is(Blocks.SCAFFOLDING);
	}

	default ItemStack twilightforest$getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData, Player player) {
		return state.getCloneItemStack(level, pos, includeData);
	}

	default boolean twilightforest$addLandingEffects(BlockState state1, ServerLevel level, BlockPos pos, BlockState state2, LivingEntity entity, int numberOfParticles) {
		return false;
	}

	default boolean twilightforest$isFireSource(BlockState state, LevelReader level, BlockPos pos, Direction direction) {
		return state.is(level.dimensionType().infiniburn());
	}

	default boolean twilightforest$onCaughtFire(BlockState state, Level level, BlockPos pos, @Nullable LivingEntity igniter, ItemStack ignitionItem) {
		return true;
	}

	default boolean twilightforest$addRunningEffects(BlockState state, Level level, BlockPos pos, Entity entity) {
		return false;
	}

	private Block self() {
		return (Block) this;
	}
}
