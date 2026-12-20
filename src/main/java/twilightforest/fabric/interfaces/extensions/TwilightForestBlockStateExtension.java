package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;

public interface TwilightForestBlockStateExtension {

	default boolean twilightforest$onDestroyedByPlayer(Level level, BlockPos pos, Player player, ItemStack toolStack, boolean willHarvest, FluidState fluid) {
		return self().getBlock().twilightforest$onDestroyedByPlayer(self(), level, pos, player, toolStack, willHarvest, fluid);
	}

	default float twilightforest$getExplosionResistance(BlockGetter level, BlockPos pos, Explosion explosion) {
		return self().getBlock().twilightforest$getExplosionResistance(self(), level, pos, explosion);
	}

	default boolean twilightforest$canEntityDestroy(BlockGetter level, BlockPos pos, Entity entity) {
		return self().getBlock().twilightforest$canEntityDestroy(self(), level, pos, entity);
	}

	default boolean twilightforest$addLandingEffects(ServerLevel level, BlockPos pos, BlockState state2, LivingEntity entity, int numberOfParticles) {
		return self().getBlock().twilightforest$addLandingEffects(self(), level, pos, state2, entity, numberOfParticles);
	}

	private BlockState self() {
		return (BlockState) this;
	}
}
