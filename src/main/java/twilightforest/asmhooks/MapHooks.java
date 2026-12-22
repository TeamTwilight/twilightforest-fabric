package twilightforest.asmhooks;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.NonNullList;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.jspecify.annotations.Nullable;
import twilightforest.components.item.ItemDisplayContents;
import twilightforest.init.TFDataComponents;
import twilightforest.init.custom.TravellersModifiersManager;
import twilightforest.util.WorldUtil;

import java.util.function.Predicate;

public final class MapHooks {

	public static @Nullable Pair<BlockPos, Holder<Structure>> resolveNearestNonRandomSpreadMapStructure(@Nullable Pair<BlockPos, Holder<Structure>> o, ServerLevel level, HolderSet<Structure> targetStructures, BlockPos pos, int searchRadius, boolean skipKnownStructures) {
		return WorldUtil.findNearestMapLandmark(level, targetStructures, pos, searchRadius, skipKnownStructures).orElse(o);
	}

	public static boolean updateMapsInGoggles(Inventory inventory, Predicate<ItemStack> mapMatcher, boolean o) {
		if (o)
			return true;
		ItemStack headStack = inventory.player.getItemBySlot(EquipmentSlot.HEAD);
		if (!TravellersModifiersManager.isModifierActive(inventory.player, headStack, TravellersModifiersManager.ITEM_DISPLAY_MODIFIER))
			return false;
		ItemDisplayContents contents = headStack.get(TFDataComponents.ITEM_DISPLAY.value());
		if (contents == null || contents.isEmpty())
			return false;
		NonNullList<ItemStack> items = contents.items();
		int activeMapSlot = contents.findActiveMapSlot();
		if (activeMapSlot < 0)
			return false;

		ItemStack map = items.get(activeMapSlot);
		return !map.isEmpty() && mapMatcher.test(map);
	}
}
