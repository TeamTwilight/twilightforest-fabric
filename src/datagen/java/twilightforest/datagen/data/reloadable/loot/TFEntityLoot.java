package twilightforest.datagen.data.reloadable.loot;

import net.minecraft.advancements.predicates.MinMaxBounds;
import net.minecraft.advancements.predicates.entity.CubeMobPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.functions.*;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import twilightforest.init.TFBlocks;
import twilightforest.init.TFEntities;
import twilightforest.init.TFItems;
import twilightforest.loot.LootingEnchantNumberProvider;
import twilightforest.loot.MultiplayerBasedAdditionLootFunction;
import twilightforest.loot.MultiplayerBasedNumberProvider;
import twilightforest.loot.TFLootTables;
import twilightforest.loot.conditions.IsMinionCondition;

public class TFEntityLoot extends EntityLootSubProvider {

	public TFEntityLoot(LootTableSubProvider.Context output) {
		super(FeatureFlags.REGISTRY.allFlags(), output);
	}

	@Override
	public void generate() {
		add(TFEntities.ADHERENT.value(), emptyLootTable());
		add(TFEntities.LICH_MINION.value(), emptyLootTable());
		add(TFEntities.LOYAL_ZOMBIE.value(), emptyLootTable());
		add(TFEntities.HARBINGER_CUBE.value(), emptyLootTable());
		add(TFEntities.MOSQUITO_SWARM.value(), emptyLootTable());
		add(TFEntities.PINCH_BEETLE.value(), emptyLootTable());
		add(TFEntities.QUEST_RAM.value(), emptyLootTable());
		add(TFEntities.SQUIRREL.value(), emptyLootTable());
		add(TFEntities.DWARF_RABBIT.value(), fromEntityLootTable(EntityTypes.RABBIT));
		add(TFEntities.HEDGE_SPIDER.value(), fromEntityLootTable(EntityTypes.SPIDER));
		add(TFEntities.HOSTILE_WOLF.value(), fromEntityLootTable(EntityTypes.WOLF));
		add(TFEntities.KING_SPIDER.value(), fromEntityLootTable(EntityTypes.SPIDER));
		add(TFEntities.MIST_WOLF.value(), fromEntityLootTable(EntityTypes.WOLF));
		add(TFEntities.REDCAP_SAPPER.value(), fromEntityLootTable(TFEntities.REDCAP.value()));
		add(TFEntities.SWARM_SPIDER.value(), fromEntityLootTable(EntityTypes.SPIDER));
		add(TFEntities.CARMINITE_BROODLING.value(), fromEntityLootTable(EntityTypes.SPIDER));
		add(TFEntities.BIGHORN_SHEEP.value(), fromEntityLootTable(EntityTypes.SHEEP));
		add(TFEntities.RISING_ZOMBIE.value(), fromEntityLootTable(EntityTypes.ZOMBIE));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_BLACK, sheepLootTableBuilderWithDrop(Blocks.WOOL.black()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_BLUE, sheepLootTableBuilderWithDrop(Blocks.WOOL.blue()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_BROWN, sheepLootTableBuilderWithDrop(Blocks.WOOL.brown()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_CYAN, sheepLootTableBuilderWithDrop(Blocks.WOOL.cyan()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_GRAY, sheepLootTableBuilderWithDrop(Blocks.WOOL.gray()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_GREEN, sheepLootTableBuilderWithDrop(Blocks.WOOL.green()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_LIGHT_BLUE, sheepLootTableBuilderWithDrop(Blocks.WOOL.lightBlue()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_LIGHT_GRAY, sheepLootTableBuilderWithDrop(Blocks.WOOL.lightGray()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_LIME, sheepLootTableBuilderWithDrop(Blocks.WOOL.lime()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_MAGENTA, sheepLootTableBuilderWithDrop(Blocks.WOOL.magenta()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_ORANGE, sheepLootTableBuilderWithDrop(Blocks.WOOL.orange()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_PINK, sheepLootTableBuilderWithDrop(Blocks.WOOL.pink()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_PURPLE, sheepLootTableBuilderWithDrop(Blocks.WOOL.purple()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_RED, sheepLootTableBuilderWithDrop(Blocks.WOOL.red()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_WHITE, sheepLootTableBuilderWithDrop(Blocks.WOOL.white()));
		add(TFEntities.BIGHORN_SHEEP.value(), TFLootTables.BIGHORN_SHEEP_YELLOW, sheepLootTableBuilderWithDrop(Blocks.WOOL.yellow()));

		add(TFEntities.FIRE_BEETLE.value(),
			LootTable.lootTable()
				.withPool(
					LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(1))
						.add(
							LootItem.lootTableItem(Items.GUNPOWDER)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
								.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						)
				));

		add(TFEntities.ARMORED_GIANT.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.GIANT_SWORD.value()))
					.when(LootItemKilledByPlayerCondition.killedByPlayer())));

		add(TFEntities.GIANT_MINER.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.GIANT_PICKAXE.value()))
					.when(LootItemKilledByPlayerCondition.killedByPlayer())));

		add(TFEntities.BLOCKCHAIN_GOBLIN.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.ARMOR_SHARD.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.CARMINITE_GHASTGUARD.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.GHAST_TEAR)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 1)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.GUNPOWDER)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.CARMINITE_GHASTLING.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(NestedLootTable.lootTableReference(lootTables.getOrThrow(TFEntities.CARMINITE_GHASTGUARD.value().getDefaultLootTable().orElseThrow())))
					.when(IsMinionCondition.builder(true))));

		/*registerLootTable(TFEntities.BOGGARD.value(),
				LootTable.builder()
						.addLootPool(LootPool.builder()
								.rolls(ConstantRange.of(1))
								.addEntry(ItemLootEntry.builder(TFItems.MAZE_MAP_FOCUS.value())
										.acceptFunction(LootingEnchantBonus.builder(RandomValueRange.of(1.0F, 1.0F))))
								.acceptCondition(RandomChance.builder(0.2F)))
						.addLootPool(LootPool.builder()
								.rolls(ConstantRange.of(1))
								.addEntry(ItemLootEntry.builder(Items.IRON_BOOTS)
										.acceptFunction(LootingEnchantBonus.builder(RandomValueRange.of(1.0F, 1.0F))))
								.acceptCondition(RandomChance.builder(0.1666F)))
						.addLootPool(LootPool.builder()
								.rolls(ConstantRange.of(1))
								.addEntry(ItemLootEntry.builder(Items.IRON_PICKAXE)
										.acceptFunction(LootingEnchantBonus.builder(RandomValueRange.of(1.0F, 1.0F))))
								.acceptCondition(RandomChance.builder(0.1111F))));*/

		add(TFEntities.BOAR.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.PORKCHOP)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3)))
						.apply(SmeltItemFunction.smelted().when(this.shouldSmeltLoot()))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.apply(SetNameFunction.setName(Component.translatable("item.twilightforest.boarkchop").withStyle(Style.EMPTY.withItalic(false)), SetNameFunction.Target.ITEM_NAME)
							.when(LootItemRandomChanceCondition.randomChance(0.002F))
							.when(LootItemKilledByPlayerCondition.killedByPlayer())))));

		add(TFEntities.HELMET_CRAB.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.ARMOR_SHARD.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.COD)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 1)))
						.apply(SmeltItemFunction.smelted().when(this.shouldSmeltLoot()))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))
					.when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantments, 0.5F, 0.1F))));

		add(TFEntities.UPPER_GOBLIN_KNIGHT.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.ARMOR_SHARD.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.LOWER_GOBLIN_KNIGHT.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.ARMOR_SHARD.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.WRAITH.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.GLOWSTONE_DUST)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.REDCAP.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.COAL)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 1)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.YETI.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.ARCTIC_FUR.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.WINTER_WOLF.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.ARCTIC_FUR.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.TINY_BIRD.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.FEATHER)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.PENGUIN.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.FEATHER)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.ICE_CRYSTAL.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.SNOWBALL)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.UNSTABLE_ICE_CORE.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.SNOWBALL)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.STABLE_ICE_CORE.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.SNOWBALL)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.SNOW_GUARDIAN.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.SNOWBALL)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.RAVEN.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.RAVEN_FEATHER.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.TOWERWOOD_BORER.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.BORER_ESSENCE.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.SKELETON_DRUID.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.BONE)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.TORCHBERRIES.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.DEER.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.LEATHER)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.RAW_VENISON.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3)))
						.apply(SmeltItemFunction.smelted().when(this.shouldSmeltLoot()))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.KOBOLD.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.WHEAT)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.GOLD_NUGGET)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(-1, 1)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))
					.when(LootItemKilledByPlayerCondition.killedByPlayer())));

		add(TFEntities.MAZE_SLIME.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.MAZE_SLIME_BALL.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.when(this.killedByFrog().invert()))
					.add(LootItem.lootTableItem(TFItems.MAZE_SLIME_BALL.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
						.when(this.killedByFrog()))
					.when(LootItemEntityPropertyCondition.hasProperties(
						LootContext.EntityTarget.THIS,
						EntityPredicate.Builder.entity().cubeMob(CubeMobPredicate.sized(MinMaxBounds.Ints.exactly(1)))
					)))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.CHARM_OF_KEEPING_1.value()))
					.when(LootItemKilledByPlayerCondition.killedByPlayer())
					.when((LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantments, 0.015F, 0.005F)))));

		add(TFEntities.MINOTAUR.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.RAW_MEEF.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.apply(SmeltItemFunction.smelted().when(this.shouldSmeltLoot()))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.MAZE_MAP_FOCUS.value()))
					.when((LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantments, 0.025F, 0.01F)))));

		add(TFEntities.CARMINITE_GOLEM.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.IRON_INGOT)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFBlocks.TOWERWOOD.value()))
					.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
					.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))));

		add(TFEntities.SLIME_BEETLE.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.SLIME_BALL)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F))))));

		add(TFEntities.TROLL.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.MAGIC_BEANS.value()))
					.when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantments, 0.025F, 0.01F))));

		add(TFEntities.DEATH_TOME.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.PAPER))
					.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(3)))
					.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0, 1))))
				.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.WRITABLE_BOOK).setWeight(2).setQuality(3))
					.add(LootItem.lootTableItem(Items.BOOK).setWeight(19))
					.add(NestedLootTable.lootTableReference(lootTables.getOrThrow(TFLootTables.DEATH_TOME_BOOKS)).setWeight(1)))
				.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
					.when(LootItemKilledByPlayerCondition.killedByPlayer())
					.when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantments, 0.025F, 0.005F))
					.add(LootItem.lootTableItem(TFItems.MAGIC_MAP_FOCUS.value()))));

		add(TFEntities.DEATH_TOME.value(), TFLootTables.DEATH_TOME_HURT,
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(EmptyLootItem.emptyItem())
					.add(LootItem.lootTableItem(Items.PAPER))));

		add(TFEntities.DEATH_TOME.value(), TFLootTables.DEATH_TOME_BOOKS,
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.BOOK).setWeight(32)
						.apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.between(1, 10))))
					.add(LootItem.lootTableItem(Items.BOOK).setWeight(8)
						.apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.between(11, 20))))
					.add(LootItem.lootTableItem(Items.BOOK).setWeight(4)
						.apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.between(21, 30))))
					.add(LootItem.lootTableItem(Items.BOOK).setWeight(1)
						.apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.between(31, 40))))));

		add(TFEntities.NAGA.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.NAGA_SCALE.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(6, 11)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.apply(MultiplayerBasedAdditionLootFunction.addForAllParticipatingPlayers(ContextIntProviders.between(2, 4)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFBlocks.NAGA_TROPHY.value().asItem()))));

		add(TFEntities.LICH.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(Holder.direct(MultiplayerBasedNumberProvider.rollsForPlayers(ContextFloatProviders.between(-2.0F, 1.0F), ContextFloatProviders.exactly(1.0F))))
					.add(LootItem.lootTableItem(TFItems.TWILIGHT_SCEPTER.value()))
					.add(LootItem.lootTableItem(TFItems.LIFEDRAIN_SCEPTER.value()))
					.add(LootItem.lootTableItem(TFItems.ZOMBIE_SCEPTER.value()))
					.add(LootItem.lootTableItem(TFItems.FORTIFICATION_SCEPTER.value())))
				.withPool(LootPool.lootPool()
					.setRolls(Holder.direct(MultiplayerBasedNumberProvider.rollsForPlayers(ContextFloatProviders.between(0.0F, 1.0F), ContextFloatProviders.between(2, 4))))
					.add(LootItem.lootTableItem(Items.GOLDEN_SWORD)
						.apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.between(10, 40))))
					.add(LootItem.lootTableItem(Items.GOLDEN_HELMET)
						.apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.between(10, 40))))
					.add(LootItem.lootTableItem(Items.GOLDEN_CHESTPLATE)
						.apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.between(10, 40))))
					.add(LootItem.lootTableItem(Items.GOLDEN_LEGGINGS)
						.apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.between(10, 40))))
					.add(LootItem.lootTableItem(Items.GOLDEN_BOOTS)
						.apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.between(10, 40)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.ENDER_PEARL)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 4)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.apply(MultiplayerBasedAdditionLootFunction.addForAllParticipatingPlayers(ContextIntProviders.between(0, 2)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.BONE)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(5, 9)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFBlocks.LICH_TROPHY.value())))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.EXANIMATE_ESSENCE.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.apply(MultiplayerBasedAdditionLootFunction.addForAllParticipatingPlayers(ContextIntProviders.between(0, 1))))));

		add(TFEntities.MINOSHROOM.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(Holder.direct(MultiplayerBasedNumberProvider.rollsForPlayers(ContextFloatProviders.between(0.0F, 1.0F), ContextFloatProviders.between(2.0F, 5.0F))))
					.add(LootItem.lootTableItem(TFItems.MEEF_STROGANOFF.value())
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFBlocks.MINOSHROOM_TROPHY.value().asItem())))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.DIAMOND_MINOTAUR_AXE.value())
						.apply(MultiplayerBasedAdditionLootFunction.addForAllParticipatingPlayers(ContextIntProviders.between(-2, 1))))));

		add(TFEntities.HYDRA.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.HYDRA_CHOP.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(5, 35)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.apply(MultiplayerBasedAdditionLootFunction.addForAllParticipatingPlayers(ContextIntProviders.between(5, 10)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.FIERY_BLOOD.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(7, 10)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 2.0F)))
						.apply(MultiplayerBasedAdditionLootFunction.addForAllParticipatingPlayers(ContextIntProviders.between(1, 3)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFBlocks.HYDRA_TROPHY.value().asItem()))));

		add(TFEntities.KNIGHT_PHANTOM.value(), LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.setRolls(Holder.direct(new BinomialDistributionGenerator(LootingEnchantNumberProvider.applyLootingLevelTo(enchantments, MultiplayerBasedNumberProvider.rollsForPlayers(ContextFloatProviders.exactly(1.5F), ContextFloatProviders.exactly(4.0F))), ContextFloatProviders.exactly(0.17F))))
				.add(LootItem.lootTableItem(TFItems.KNIGHTMETAL_SWORD.value()).apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.exactly(20))))
				.add(LootItem.lootTableItem(TFItems.KNIGHTMETAL_PICKAXE.value()).apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.exactly(20))))
				.add(LootItem.lootTableItem(TFItems.KNIGHTMETAL_AXE.value()).apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.exactly(20)))))
			.withPool(LootPool.lootPool()
				.setRolls(Holder.direct(new BinomialDistributionGenerator(LootingEnchantNumberProvider.applyLootingLevelTo(enchantments, MultiplayerBasedNumberProvider.rollsForPlayers(ContextFloatProviders.exactly(1.0F), ContextFloatProviders.exactly(2.0F))), ContextFloatProviders.exactly(0.17F))))
				.add(LootItem.lootTableItem(TFItems.PHANTOM_HELMET.value()).apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.exactly(20))))
				.add(LootItem.lootTableItem(TFItems.PHANTOM_CHESTPLATE.value()).apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.exactly(20)))))
			.withPool(LootPool.lootPool()
				.setRolls(Holder.direct(new BinomialDistributionGenerator(LootingEnchantNumberProvider.applyLootingLevelTo(enchantments, MultiplayerBasedNumberProvider.rollsForPlayers(ContextFloatProviders.exactly(0.5F), ContextFloatProviders.exactly(1.0F))), ContextFloatProviders.exactly(0.17F))))
				.add(LootItem.lootTableItem(TFItems.PHANTOM_HELMET.value()).apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.exactly(30))))
				.add(LootItem.lootTableItem(TFItems.PHANTOM_CHESTPLATE.value()).apply(EnchantWithLevelsFunction.enchantWithLevels(enchantments, ContextIntProviders.exactly(30))))));

		add(TFEntities.UR_GHAST.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(4))
					.add(LootItem.lootTableItem(TFItems.CARMINITE.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.apply(MultiplayerBasedAdditionLootFunction.addForAllParticipatingPlayers(ContextIntProviders.between(1, 3)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(2))
					.add(LootItem.lootTableItem(TFItems.FIERY_TEARS.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 5)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.apply(MultiplayerBasedAdditionLootFunction.addForAllParticipatingPlayers(ContextIntProviders.between(1, 2)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFBlocks.UR_GHAST_TROPHY.value().asItem()))));

		add(TFEntities.ALPHA_YETI.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.ALPHA_YETI_FUR.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(6)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.apply(MultiplayerBasedAdditionLootFunction.addForAllParticipatingPlayers(ContextIntProviders.between(1, 3)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.ICE_BOMB.value())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(6)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
						.apply(MultiplayerBasedAdditionLootFunction.addForAllParticipatingPlayers(ContextIntProviders.between(0, 2)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFBlocks.ALPHA_YETI_TROPHY.value().asItem()))));

		add(TFEntities.SNOW_QUEEN.value(),
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(Holder.direct(MultiplayerBasedNumberProvider.rollsForPlayers(ContextFloatProviders.between(-2.0F, 1.0F), ContextFloatProviders.exactly(1.0F))))
					.add(LootItem.lootTableItem(TFItems.TRIPLE_BOW.value()))
					.add(LootItem.lootTableItem(TFItems.SEEKER_BOW.value())))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.between(1, 4))
					.add(LootItem.lootTableItem(Blocks.PACKED_ICE.asItem())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(7)))
						.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.between(2, 5))
					.add(LootItem.lootTableItem(Items.SNOWBALL)
						.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(16)))))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFBlocks.SNOW_QUEEN_TROPHY.value().asItem()))));

		add(TFEntities.QUEST_RAM.value(), TFLootTables.QUESTING_RAM_REWARDS,
			LootTable.lootTable()
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(TFItems.CRUMBLE_HORN.value())))
				.withPool(LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(LootItem.lootTableItem(Items.BUNDLE).apply(SetContainerContents.setContents(ContainerComponentManipulators.BUNDLE_CONTENTS)
						.withEntry(LootItem.lootTableItem(TFBlocks.QUEST_RAM_TROPHY.value()))
						.withEntry(NestedLootTable.lootTableReference(lootTables.getOrThrow(TFLootTables.QUESTING_RAM_REWARD_BLOCKS)))
					))));

		add(TFEntities.QUEST_RAM.value(), TFLootTables.QUESTING_RAM_REWARD_BLOCKS, LootTable.lootTable()
			.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Blocks.COAL_BLOCK)))
			.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Blocks.IRON_BLOCK)))
			.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Blocks.COPPER_BLOCK.weathering().unaffected())))
			.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Blocks.LAPIS_BLOCK)))
			.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Blocks.GOLD_BLOCK)))
			.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Blocks.DIAMOND_BLOCK)))
			.withPool(LootPool.lootPool().add(LootItem.lootTableItem(Blocks.EMERALD_BLOCK)))
		);
	}

	public LootTable.Builder emptyLootTable() {
		return LootTable.lootTable();
	}

	public LootTable.Builder fromEntityLootTable(EntityType<?> parent) {
		return LootTable.lootTable()
			.withPool(LootPool.lootPool()
				.setRolls(ContextIntProviders.exactly(1))
				.add(NestedLootTable.lootTableReference(lootTables.getOrThrow(parent.getDefaultLootTable().orElseThrow()))));
	}

	private LootTable.Builder sheepLootTableBuilderWithDrop(ItemLike wool) {
		return LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(LootItem.lootTableItem(wool))).withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).add(NestedLootTable.lootTableReference(lootTables.getOrThrow(EntityTypes.SHEEP.getDefaultLootTable().orElseThrow()))));
	}
}
