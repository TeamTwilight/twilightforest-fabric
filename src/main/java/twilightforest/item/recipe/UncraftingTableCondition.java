package twilightforest.item.recipe;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.minecraft.core.HolderLookup;
import org.jetbrains.annotations.Nullable;
import twilightforest.config.TFConfig;
import twilightforest.init.TFLoot;

public class UncraftingTableCondition implements ResourceCondition {

	public static final UncraftingTableCondition INSTANCE = new UncraftingTableCondition();
	public static final MapCodec<UncraftingTableCondition> CODEC = MapCodec.unit(INSTANCE);

	@Override
	public ResourceConditionType<?> getType() {
		return TFLoot.UNCRAFTING_TABLE_CONDITION;
	}

	@Override
	public boolean test(HolderLookup.@Nullable Provider registryLookup) {
		return !TFConfig.disableEntireTable;
	}

	@Override
	public String toString() {
		return "Uncrafting Table Enabled";
	}
}
