package twilightforest.datagen.data.reloadable.loot;

import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import twilightforest.init.TFItems;
import twilightforest.loot.TFLootTables;

public class TFBlockInteractLoot implements LootTableSubProvider {

	protected final LootTableSubProvider.Context output;

	public TFBlockInteractLoot(LootTableSubProvider.Context output) {
		this.output = output;
	}

	@Override
	public void run() {
		output.accept(TFLootTables.RASPBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.RASPBERRY.value()))));
		output.accept(TFLootTables.BLUEBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.BLUEBERRY.value()))));
		output.accept(TFLootTables.BLACKBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.BLACKBERRY.value()))));
		output.accept(TFLootTables.MALOBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.MALOBERRY.value()))));
		output.accept(TFLootTables.BLIGHTBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.BLIGHTBERRY.value()))));
		output.accept(TFLootTables.DUSKBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.DUSKBERRY.value()))));
		output.accept(TFLootTables.SKYBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.SKYBERRY.value()))));
		output.accept(TFLootTables.STINGBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.STINGBERRY.value()))));

		output.accept(TFLootTables.COPPER_OREBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.COPPER_BERRY.value()))));
		output.accept(TFLootTables.IRON_OREBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.IRON_BERRY.value()))));
		output.accept(TFLootTables.GOLD_OREBERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.GOLD_BERRY.value()))));
		output.accept(TFLootTables.ESSENCE_BERRY_BUSH_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.ESSENCE_BERRY.value()))));

		output.accept(TFLootTables.TORCHBERRY_PLANT_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.TORCHBERRIES.value()))));
		output.accept(TFLootTables.TROLLBER_PLANT_DROPS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(TFItems.TORCHBERRIES.value()))));
		output.accept(
			TFLootTables.LIVEROOT_STRIP_DROPS,
			LootTable.lootTable().withPool(
				LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.LIVEROOT.value()).apply(ApplyBonusCount.addOreBonusCount(output.lookup(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE))))
					.when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(output.lookup(Registries.ITEM), ItemTags.AXES)))
			)
		);
	}
}
