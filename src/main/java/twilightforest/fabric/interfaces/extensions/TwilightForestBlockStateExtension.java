package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.PathType;
import org.jspecify.annotations.Nullable;

public interface TwilightForestBlockStateExtension {

	default boolean twilightforest$onDestroyedByPlayer(Level level, BlockPos pos, Player player, ItemStack toolStack, boolean willHarvest, FluidState fluid) {
		return self().getBlock().twilightforest$onDestroyedByPlayer(self(), level, pos, player, toolStack, willHarvest, fluid);
	}

	default Integer twilightforest$getBeaconColorMultiplier(LevelReader level, BlockPos pos, BlockPos beacon) {
		return self().getBlock().twilightforest$getBeaconColorMultiplier(self(), level, pos, beacon);
	}

	default float twilightforest$getExplosionResistance(BlockGetter level, BlockPos pos, Explosion explosion) {
		return self().getBlock().twilightforest$getExplosionResistance(self(), level, pos, explosion);
	}

	default boolean twilightforest$canEntityDestroy(BlockGetter level, BlockPos pos, Entity entity) {
		return self().getBlock().twilightforest$canEntityDestroy(self(), level, pos, entity);
	}

	default @Nullable PathType twilightforest$getBlockPathType(BlockGetter level, BlockPos pos, @Nullable Mob mob) {
		return self().getBlock().twilightforest$getBlockPathType(self(), level, pos, mob);
	}

	default boolean twilightforest$isStickyBlock() {
		return self().getBlock().twilightforest$isStickyBlock(self());
	}

	default boolean twilightforest$canStickTo(BlockState other) {
		return self().getBlock().twilightforest$canStickTo(self(), other);
	}

	default boolean twilightforest$isScaffolding(LivingEntity entity) {
		return self().getBlock().twilightforest$isScaffolding(self(), entity.level(), entity.blockPosition(), entity);
	}

	default ItemStack twilightforest$getCloneItemStack(BlockPos pos, LevelReader level, boolean includeData, Player player) {
		return self().getBlock().twilightforest$getCloneItemStack(level, pos, self(), includeData, player);
	}

	default boolean twilightforest$addLandingEffects(ServerLevel level, BlockPos pos, BlockState state2, LivingEntity entity, int numberOfParticles) {
		return self().getBlock().twilightforest$addLandingEffects(self(), level, pos, state2, entity, numberOfParticles);
	}

	default boolean twilightforest$isFireSource(LevelReader level, BlockPos pos, Direction side) {
		return self().getBlock().twilightforest$isFireSource(self(), level, pos, side);
	}

	default boolean twilightforest$onCaughtFire(Level level, BlockPos pos, @Nullable LivingEntity igniter, ItemStack ignitionItem) {
		return self().getBlock().twilightforest$onCaughtFire(self(), level, pos, igniter, ignitionItem);
	}

	default boolean twilightforest$addRunningEffects(Level level, BlockPos pos, Entity entity) {
		return self().getBlock().twilightforest$addRunningEffects(self(), level, pos, entity);
	}

	private BlockState self() {
		return (BlockState) this;
	}
}
