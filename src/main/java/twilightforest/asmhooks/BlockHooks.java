package twilightforest.asmhooks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import tamaized.beanification.Autowired;
import twilightforest.block.CloudBlock;
import twilightforest.block.KeepsakeCasketBlock;
import twilightforest.block.SnowLoggable;
import twilightforest.block.WroughtIronFenceBlock;
import twilightforest.client.FoliageColorHandler;
import twilightforest.config.ConfigProxy;
import twilightforest.init.TFBlocks;
import twilightforest.init.TFDataComponents;
import twilightforest.init.TFItems;
import twilightforest.init.custom.TravellersModifiersManager;

public final class BlockHooks {

	@Autowired
	private static FoliageColorHandler foliageColorHandler;

	public static Biome.Precipitation precipitationAt(Biome.Precipitation o, Level level, BlockPos pos) {
		if (o != Biome.Precipitation.RAIN && ConfigProxy.CONFIG.getCommonCloudBlockPrecipitationDistance() > 0) {
			if (!level.hasChunkAt(pos))
				return o;
			LevelChunk chunk = level.getChunkAt(pos);
			for (int y = pos.getY(); y < pos.getY() + ConfigProxy.CONFIG.getCommonCloudBlockPrecipitationDistance(); y++) {
				BlockPos newPos = pos.atY(y);
				BlockState state = chunk.getBlockState(newPos);
				if (state.getBlock() instanceof CloudBlock cloudBlock) {
					return cloudBlock.getCurrentPrecipitation(newPos, level, level.getRainLevel(1.0F)).getLeft();
				}
				if (Heightmap.Types.MOTION_BLOCKING.isOpaque().test(state)) {
					return o;
				}
			}
		}
		return o;
	}

	public static boolean keepSnowyStateForSnowloggableBlocks(boolean o, BlockState state) {
		return o || (state.getBlock() instanceof SnowLoggable && state.getValue(SnowLoggable.SNOW_LAYERS) > 0);
	}

	public static boolean leashFenceKnotSurvives(boolean o, LeashFenceKnotEntity entity) {
		if (o)
			return true;
		BlockState fenceState = entity.level().getBlockState(entity.getPos());
		return fenceState.is(TFBlocks.WROUGHT_IRON_FENCE.value()) && fenceState.getValue(WroughtIronFenceBlock.POST) != WroughtIronFenceBlock.PostState.NONE;
	}

	public static boolean modifySoilDecisionForMushroomBlockSurvivability(boolean o, LevelReader level, BlockPos pos) {
		if (o)
			return true;
		if (!level.getBlockState(pos.below()).isSolidRender())
			return false;
		for (int x = -1; x <= 1; x++) {
			for (int z = -1; z <= 1; z++) {
				if (x == 0 && z == 0)
					continue;
				BlockPos checkPos = pos.offset(x, -1, z);
				if (!level.hasChunkAt(checkPos))
					continue;
				if (level.getBlockState(checkPos).is(TFBlocks.TWILIGHT_PORTAL.value()))
					return true;
			}
		}
		return false;
	}

	public static int resolveFoliageColor(int o, Biome biome, double x, double z) {
		return foliageColorHandler.get(o, biome, x, z);
	}

	public static float resetBlockFrictionWithUnrestrained(float o, Entity entity) {
		return TravellersModifiersManager.isModifierActive(entity, TravellersModifiersManager.UNRESTRAINED_MODIFIER) ? 0.6F : o;
	}

	public static boolean resetSlimeMomentumWithUnrestrained(boolean o, Entity entity) {
		if (TravellersModifiersManager.isModifierActive(entity, TravellersModifiersManager.UNRESTRAINED_MODIFIER)) {
			return true;
		}
		return o;
	}

	public static ItemStack handleCasketCloneItemStack(ItemStack o, BlockState blockState) {
		if (blockState.is(TFBlocks.KEEPSAKE_CASKET) && blockState.getValue(KeepsakeCasketBlock.BREAKAGE) > 0) {
			ItemStack itemstack = new ItemStack(blockState.getBlock());
			itemstack.applyComponents(DataComponentPatch.builder().set(TFDataComponents.CASKET_DAMAGE.value(), blockState.getValue(KeepsakeCasketBlock.BREAKAGE)).build());
			return itemstack;
		}
		return o;
	}

	public static boolean canWalkOnPowderSnow(boolean o, ItemStack wearing) {
		if (o)
			return true;
		return wearing.is(TFItems.YETI_BOOTS) || wearing.is(TFItems.ARCTIC_BOOTS) || wearing.is(TFItems.TRAVELLERS_BOOTS);
	}
}
