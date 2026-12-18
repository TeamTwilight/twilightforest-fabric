package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.core.Holder;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.item.recipe.UncraftingTableCondition;
import twilightforest.loot.LootingEnchantNumberProvider;
import twilightforest.loot.MultiplayerBasedAdditionLootFunction;
import twilightforest.loot.MultiplayerBasedNumberProvider;
import twilightforest.loot.conditions.GiantPickUsedCondition;
import twilightforest.loot.conditions.IsMinionCondition;
import twilightforest.loot.conditions.ModExistsCondition;
import twilightforest.loot.conditions.UncraftingTableEnabledCondition;

public class TFLoot {

	public static final Holder<MapCodec<? extends LootItemCondition>> IS_MINION = RegistryUtil.registerLootConditionType("is_minion", IsMinionCondition.CODEC);
	public static final Holder<MapCodec<? extends LootItemCondition>> MOD_EXISTS = RegistryUtil.registerLootConditionType("mod_exists", ModExistsCondition.CODEC);
	public static final Holder<MapCodec<? extends LootItemCondition>> UNCRAFTING_TABLE_ENABLED = RegistryUtil.registerLootConditionType("uncrafting_table_enabled", UncraftingTableEnabledCondition.CODEC);
	public static final Holder<MapCodec<? extends LootItemCondition>> GIANT_PICK_USED_CONDITION = RegistryUtil.registerLootConditionType("giant_pick_used", GiantPickUsedCondition.CODEC);

	public static final Holder<MapCodec<? extends LootItemFunction>> MULTIPLAYER_MULTIPLIER = RegistryUtil.registerLootFunctionType("multiplayer_addition", MultiplayerBasedAdditionLootFunction.MAP_CODEC);

	public static final Holder<MapCodec<? extends ContextIntProvider>> MULTIPLAYER_ROLLS = RegistryUtil.registerContextIntProviderType("multiplayer_rolls", MultiplayerBasedNumberProvider.MAP_CODEC);
	public static final Holder<MapCodec<? extends ContextIntProvider>> LOOTING_ROLLS = RegistryUtil.registerContextIntProviderType("looting_rolls", LootingEnchantNumberProvider.MAP_CODEC);

	public static final ResourceConditionType<UncraftingTableCondition> UNCRAFTING_TABLE_CONDITION = registerResourceCondition("uncrafting_table_enabled", UncraftingTableCondition.CODEC);

	private static <T extends ResourceCondition> ResourceConditionType<T> registerResourceCondition(String name, MapCodec<T> codec) {
		ResourceConditionType<T> type = ResourceConditionType.create(TFCommon.prefix(name), codec);
		ResourceConditions.register(type);
		return type;
	}

	public static void register() {
		TFCommon.LOGGER.info("Registering int providers...");
		TFCommon.LOGGER.info("Registering loot conditions...");
		TFCommon.LOGGER.info("Registering loot functions...");
		TFCommon.LOGGER.info("Registering resource conditions...");
	}
}
