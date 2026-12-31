package twilightforest.util;

import net.fabricmc.fabric.api.lookup.v1.block.BlockApiCache;
import net.fabricmc.fabric.api.lookup.v1.block.BlockApiLookup;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

// Voidscape copy
public class BlockCapabilityDirectionalCache<R> {

	private final Map<BlockPosAndDirection, BlockApiCache<R, Direction>> data = new HashMap<>();

	@Nullable
	public R get(BlockApiLookup<R, Direction> lookup, ServerLevel level, BlockPos pos, Direction direction) {
		BlockApiCache<R, Direction> cache = this.data.get(new BlockPosAndDirection(pos, direction));
		if (cache == null) {
			cache = BlockApiCache.create(lookup, level, pos);
			this.data.put(new BlockPosAndDirection(pos, direction), cache);
		}
		return cache.find(direction);
	}

	private record BlockPosAndDirection(BlockPos pos, Direction direction) {

	}
}
