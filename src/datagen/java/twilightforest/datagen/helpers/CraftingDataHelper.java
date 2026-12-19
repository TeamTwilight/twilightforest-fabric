package twilightforest.datagen.helpers;

import com.mojang.datafixers.util.Pair;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockItemTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.DyeRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import twilightforest.TFCommon;
import twilightforest.block.TFTrappedChestBlock;
import twilightforest.tags.TFItemTags;
import twilightforest.init.TFBlocks;

import java.util.Collections;
import java.util.Optional;

import static twilightforest.TFCommon.prefix;

public abstract class CraftingDataHelper extends RecipeProvider {
	public CraftingDataHelper(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
		super(recipeOutput, advancementOutput);
	}

	protected final void charmRecipe(HolderGetter<Item> getter, String name, Holder<? extends Item> result, Holder<? extends Item> item) {
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, result.value())
			.requires(item.value(), 4)
			.unlockedBy("has_item", has(item.value()))
			.save(this.output, this.createKey(name));
	}

	protected final void castleBlock(HolderGetter<Item> getter, Holder<? extends Block> result, ItemLike... ingredients) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.BUILDING_BLOCKS, result.value(), 4)
			.pattern("##")
			.pattern("##")
			.define('#', Ingredient.of(ingredients))
			.unlockedBy("has_castle_brick", has(TFBlocks.CASTLE_BRICK.value()))
			.save(this.output, locCastle(result.unwrapKey().orElseThrow().identifier().getPath()));
	}

	protected final void woodenStairsBlock(HolderGetter<Item> getter, ResourceKey<Recipe<?>> loc, Holder<? extends Block> result, Holder<? extends Block> criteria, ItemLike... ingredients) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.BUILDING_BLOCKS, result.value(), 8)
			.pattern("#  ")
			.pattern("## ")
			.pattern("###")
			.define('#', Ingredient.of(ingredients))
			.unlockedBy("has_item", has(criteria.value()))
			.group("wooden_stairs")
			.save(this.output, loc);
	}

	protected final void stairsBlock(HolderGetter<Item> getter, ResourceKey<Recipe<?>> loc, Holder<? extends Block> result, Holder<? extends Block> criteria, ItemLike... ingredients) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.BUILDING_BLOCKS, result.value(), 8)
			.pattern("#  ")
			.pattern("## ")
			.pattern("###")
			.define('#', Ingredient.of(ingredients))
			.unlockedBy("has_item", has(criteria.value()))
			.save(this.output, loc);
	}

	protected final void stairsRightBlock(HolderGetter<Item> getter, ResourceKey<Recipe<?>> loc, Holder<? extends Block> result, Holder<? extends Block> criteria, ItemLike... ingredients) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.BUILDING_BLOCKS, result.value(), 8)
			.pattern("###")
			.pattern(" ##")
			.pattern("  #")
			.define('#', Ingredient.of(ingredients))
			.unlockedBy("has_item", has(criteria.value()))
			.save(this.output, loc);
	}

	protected final void compressedBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, TagKey<Item> ingredient) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.BUILDING_BLOCKS, result.value())
			.pattern("###")
			.pattern("###")
			.pattern("###")
			.define('#', ingredient)
			.unlockedBy("has_item", has(ingredient))
			.save(this.output, this.createKey("compressed_blocks/" + name));
	}

	protected final void reverseCompressBlock(HolderGetter<Item> getter, String name, Holder<? extends Item> result, TagKey<Item> ingredient) {
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.MISC, result.value(), 9)
			.requires(ingredient)
			.unlockedBy("has_item", has(ingredient))
			.save(this.output, this.createKey("compressed_blocks/reversed/" + name));
	}

	protected final void helmetItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material) {
		this.helmetItem(getter, result, material, DataComponentPatch.builder());
	}

	protected final void helmetItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, DataComponentPatch.Builder component) {
		shapedWithComponents(getter, RecipeCategory.COMBAT, new ItemStackTemplate(BuiltInRegistries.ITEM.wrapAsHolder(result.value()), 1, component.build()))
			.pattern("###")
			.pattern("# #")
			.define('#', material)
			.unlockedBy("has_item", has(material))
			.save(this.output, locEquip(result.unwrapKey().orElseThrow().identifier().getPath()));
	}

	protected final void chestplateItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material) {
		this.chestplateItem(getter, result, material, DataComponentPatch.builder());
	}

	protected final void chestplateItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, DataComponentPatch.Builder component) {
		shapedWithComponents(getter, RecipeCategory.COMBAT, new ItemStackTemplate(BuiltInRegistries.ITEM.wrapAsHolder(result.value()), 1, component.build()))
			.pattern("# #")
			.pattern("###")
			.pattern("###")
			.define('#', material)
			.unlockedBy("has_item", has(material))
			.save(this.output, locEquip(result.unwrapKey().orElseThrow().identifier().getPath()));
	}

	protected final void leggingsItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material) {
		this.leggingsItem(getter, result, material, DataComponentPatch.builder());
	}

	protected final void leggingsItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, DataComponentPatch.Builder component) {
		shapedWithComponents(getter, RecipeCategory.COMBAT, new ItemStackTemplate(BuiltInRegistries.ITEM.wrapAsHolder(result.value()), 1, component.build()))
			.pattern("###")
			.pattern("# #")
			.pattern("# #")
			.define('#', material)
			.unlockedBy("has_item", has(material))
			.save(this.output, locEquip(result.unwrapKey().orElseThrow().identifier().getPath()));
	}

	protected final void bootsItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material) {
		this.bootsItem(getter, result, material, DataComponentPatch.builder());
	}

	protected final void bootsItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, DataComponentPatch.Builder component) {
		shapedWithComponents(getter, RecipeCategory.COMBAT, new ItemStackTemplate(BuiltInRegistries.ITEM.wrapAsHolder(result.value()), 1, component.build()))
			.pattern("# #")
			.pattern("# #")
			.define('#', material)
			.unlockedBy("has_item", has(material))
			.save(this.output, locEquip(result.unwrapKey().orElseThrow().identifier().getPath()));
	}

	protected final void dyedEquipment(Holder<? extends Item> result, String group) {
		Item target = result.value();
		CustomCraftingRecipeBuilder.customCrafting(RecipeCategory.MISC, (commonInfo, bookInfo) -> new DyeRecipe(commonInfo, bookInfo, Ingredient.of(target), tag(ItemTags.DYES), new ItemStackTemplate(target)))
			.unlockedBy(getHasName(target), has(target))
			.group(group)
			.save(this.output, locEquip(result.unwrapKey().orElseThrow().identifier().getPath() + "_dyed"));
	}

	protected final void pickaxeItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, TagKey<Item> handle) {
		this.pickaxeItem(getter, result, material, handle, DataComponentPatch.builder());
	}

	protected final void pickaxeItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, TagKey<Item> handle, DataComponentPatch.Builder component) {
		shapedWithComponents(getter, RecipeCategory.TOOLS, new ItemStackTemplate(BuiltInRegistries.ITEM.wrapAsHolder(result.value()), 1, component.build()))
			.pattern("###")
			.pattern(" X ")
			.pattern(" X ")
			.define('#', material)
			.define('X', handle)
			.unlockedBy("has_item", has(material))
			.save(this.output, locEquip(result.unwrapKey().orElseThrow().identifier().getPath()));
	}

	protected final void swordItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, TagKey<Item> handle) {
		this.swordItem(getter, result, material, handle, DataComponentPatch.builder());
	}

	protected final void swordItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, TagKey<Item> handle, DataComponentPatch.Builder component) {
		shapedWithComponents(getter, RecipeCategory.COMBAT, new ItemStackTemplate(BuiltInRegistries.ITEM.wrapAsHolder(result.value()), 1, component.build()))
			.pattern("#")
			.pattern("#")
			.pattern("X")
			.define('#', material)
			.define('X', handle)
			.unlockedBy("has_item", has(material))
			.save(this.output, locEquip(result.unwrapKey().orElseThrow().identifier().getPath()));
	}

	protected final void axeItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, TagKey<Item> handle) {
		this.axeItem(getter, result, material, handle, DataComponentPatch.builder());
	}

	protected final void axeItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, TagKey<Item> handle, DataComponentPatch.Builder component) {
		shapedWithComponents(getter, RecipeCategory.TOOLS, new ItemStackTemplate(BuiltInRegistries.ITEM.wrapAsHolder(result.value()), 1, component.build()))
			.pattern("##")
			.pattern("#X")
			.pattern(" X")
			.define('#', material)
			.define('X', handle)
			.unlockedBy("has_item", has(material))
			.save(this.output, locEquip(result.unwrapKey().orElseThrow().identifier().getPath()));
	}

	protected final void shovelItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, TagKey<Item> handle, DataComponentPatch.Builder component) {
		shapedWithComponents(getter, RecipeCategory.TOOLS, new ItemStackTemplate(BuiltInRegistries.ITEM.wrapAsHolder(result.value()), 1, component.build()))
			.pattern("#")
			.pattern("X")
			.pattern("X")
			.define('#', material)
			.define('X', handle)
			.unlockedBy("has_item", has(material))
			.save(this.output, locEquip(result.unwrapKey().orElseThrow().identifier().getPath()));
	}

	protected final void hoeItem(HolderGetter<Item> getter, Holder<? extends Item> result, TagKey<Item> material, TagKey<Item> handle, DataComponentPatch.Builder component) {
		shapedWithComponents(getter, RecipeCategory.TOOLS, new ItemStackTemplate(BuiltInRegistries.ITEM.wrapAsHolder(result.value()), 1, component.build()))
			.pattern("##")
			.pattern(" X")
			.pattern(" X")
			.define('#', material)
			.define('X', handle)
			.unlockedBy("has_item", has(material))
			.save(this.output, locEquip(result.unwrapKey().orElseThrow().identifier().getPath()));
	}

	@SafeVarargs
	protected final DataComponentPatch.Builder buildEnchants(HolderGetter<Enchantment> lookup, Pair<ResourceKey<Enchantment>, Integer>... enchantments) {
		ItemEnchantments.Mutable itemEnchants = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
		for (var pair : enchantments) {
			itemEnchants.set(lookup.getOrThrow(pair.getFirst()), pair.getSecond());
		}
		return DataComponentPatch.builder().set(DataComponents.ENCHANTMENTS, itemEnchants.toImmutable());
	}

	protected static ShapedRecipeBuilder shapedWithComponents(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result) {
		return new ShapedRecipeBuilder(items, category, result);
	}

	protected final void buttonBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.REDSTONE, result.value())
			.requires(material.value())
			.unlockedBy("has_item", has(material.value()))
			.group("wooden_button")
			.save(this.output, locWood(name + "_button"));
	}

	protected final void doorBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.REDSTONE, result.value(), 3)
			.pattern("##")
			.pattern("##")
			.pattern("##")
			.define('#', material.value())
			.unlockedBy("has_item", has(material.value()))
			.group("wooden_door")
			.save(this.output, locWood(name + "_door"));
	}

	protected final void fenceBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.DECORATIONS, result.value(), 3)
			.pattern("#S#")
			.pattern("#S#")
			.define('#', material.value())
			.define('S', ConventionalItemTags.WOODEN_RODS)
			.unlockedBy("has_item", has(material.value()))
			.group("wooden_fence")
			.save(this.output, locWood(name + "_fence"));
	}

	protected final void gateBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.REDSTONE, result.value())
			.pattern("S#S")
			.pattern("S#S")
			.define('#', material.value())
			.define('S', ConventionalItemTags.WOODEN_RODS)
			.unlockedBy("has_item", has(material.value()))
			.group("wooden_fence_gate")
			.save(this.output, locWood(name + "_gate"));
	}

	protected final void planksBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, TagKey<Item> material) {
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.BUILDING_BLOCKS, result.value(), 4)
			.requires(material)
			.unlockedBy("has_item", has(material))
			.group("planks")
			.save(this.output, locWood(name + "_planks"));
	}

	protected final void plateBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.REDSTONE, result.value())
			.pattern("##")
			.define('#', material.value())
			.unlockedBy("has_item", has(material.value()))
			.group("wooden_pressure_plate")
			.save(this.output, locWood(name + "_plate"));
	}

	protected final void woodenSlabBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.BUILDING_BLOCKS, result.value(), 6)
			.pattern("###")
			.define('#', material.value())
			.unlockedBy("has_item", has(material.value()))
			.group("wooden_slab")
			.save(this.output, locWood(name + "_slab"));
	}

	protected final void slabBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.BUILDING_BLOCKS, result.value(), 6)
			.pattern("###")
			.define('#', material.value())
			.unlockedBy("has_item", has(material.value()))
			.save(this.output, locWood(name + "_slab"));
	}

	protected final void bannerPattern(HolderGetter<Item> getter, String name, Holder<? extends Block> trophy, Holder<? extends Item> result) {
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.MISC, result.value())
			.requires(Ingredient.of(getter.getOrThrow(TFItemTags.PAPER)))
			.requires(Ingredient.of(trophy.value().asItem()))
			.unlockedBy("has_trophy", has(trophy.value()))
			.save(this.output);
	}

	protected final void trapdoorBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.REDSTONE, result.value(), 2)
			.pattern("###")
			.pattern("###")
			.define('#', material.value())
			.unlockedBy("has_item", has(material.value()))
			.group("wooden_trapdoor")
			.save(this.output, locWood(name + "_trapdoor"));
	}

	protected final void woodBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.BUILDING_BLOCKS, result.value(), 3)
			.pattern("##")
			.pattern("##")
			.define('#', material.value())
			.unlockedBy("has_item", has(material.value()))
			.group("bark")
			.save(this.output, locWood(name + "_wood"));
	}

	protected final void strippedWoodBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.BUILDING_BLOCKS, result.value(), 3)
			.pattern("##")
			.pattern("##")
			.define('#', material.value())
			.unlockedBy("has_item", has(material.value()))
			.save(this.output, locWood(name + "_stripped_wood"));
	}

	protected final void signBlock(HolderGetter<Item> getter, String name, Holder<? extends Item> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.DECORATIONS, result.value(), 3)
			.pattern("###")
			.pattern("###")
			.pattern(" - ")
			.define('#', material.value())
			.define('-', ConventionalItemTags.WOODEN_RODS)
			.unlockedBy("has_item", has(material.value()))
			.group("wooden_sign")
			.save(this.output, locWood(name + "_sign"));
	}

	protected final void hangingSignBlock(HolderGetter<Item> getter, String name, Holder<? extends Item> result, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.DECORATIONS, result.value(), 6)
			.pattern("| |")
			.pattern("###")
			.pattern("###")
			.define('#', material.value())
			.define('|', Items.IRON_CHAIN)
			.unlockedBy("has_item", has(material.value()))
			.group("hanging_sign")
			.save(this.output, locWood(name + "_hanging_sign"));
	}

	protected final void banisterBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		this.banisterBlock(getter, name, result, material.value());
	}

	protected final void banisterBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Block material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.DECORATIONS, result.value(), 3)
			.pattern("---")
			.pattern("| |")
			.define('-', material)
			.define('|', ConventionalItemTags.WOODEN_RODS)
			.unlockedBy("has_item", has(material))
			.group("wooden_banister")
			.save(this.output, locWood(name + "_banister"));
	}

	protected final void dryingRackBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Holder<? extends Block> material) {
		this.dryingRackBlock(getter, name, result, material.value());
	}

	protected final void dryingRackBlock(HolderGetter<Item> getter, String name, Holder<? extends Block> result, Block material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.DECORATIONS, result.value())
			.pattern("---")
			.define('-', material)
			.unlockedBy("has_item", has(material))
			.group("drying_rack")
			.save(this.output, locWood(name + "_drying_rack"));
	}

	protected final void chestBlock(HolderGetter<Item> getter, String name, Holder<? extends ChestBlock> chest, Holder<? extends TFTrappedChestBlock> trapped, Holder<? extends Block> material) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.DECORATIONS, chest.value())
			.pattern("###")
			.pattern("# #")
			.pattern("###")
			.define('#', material.value())
			.unlockedBy("has_item", has(material.value()))
			.group("chest")
			.save(this.output, locWood(name + "_chest"));

		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.REDSTONE, trapped.value())
			.requires(chest.value())
			.requires(Items.TRIPWIRE_HOOK)
			.unlockedBy("has_item", has(material.value()))
			.group("trapped_chest")
			.save(this.output, locWood(name + "_trapped_chest"));
	}

	protected final void fieryConversion(HolderGetter<Item> getter, Holder<? extends Item> result, Item armor, int vials) {
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.COMBAT, result.value())
			.requires(armor)
			.requires(Ingredient.of(getter.getOrThrow(TFItemTags.FIERY_VIAL)), vials)
			.unlockedBy("has_item", has(TFItemTags.FIERY_VIAL))
			.group(result.unwrapKey().orElseThrow().identifier().getPath())
			.save(this.output, locEquip("fiery_" + BuiltInRegistries.ITEM.getKey(armor).getPath()));
	}

	protected final void buildBoats(HolderGetter<Item> getter, Holder<? extends Item> boat, Holder<? extends Item> chestBoat, Holder<? extends Block> planks) {
		ShapedRecipeBuilder.shaped(getter, RecipeCategory.TRANSPORTATION, boat.value())
			.pattern("P P")
			.pattern("PPP")
			.define('P', planks.value())
			.group("boat")
			.unlockedBy("in_water", insideOf(Blocks.WATER))
			.save(this.output);

		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TRANSPORTATION, chestBoat.value())
			.requires(boat.value())
			.requires(ConventionalBlockItemTags.WOODEN_CHESTS.item())
			.group("chest_boat")
			.unlockedBy("has_boat", has(ItemTags.BOATS))
			.save(this.output);
	}

	protected void stonecutting(HolderGetter<Item> getter, RecipeOutput recipe, ItemLike input, ItemLike output) {
		stonecutting(getter, recipe, input, output, 1);
	}

	protected void stonecutting(HolderGetter<Item> getter, RecipeOutput recipe, ItemLike input, ItemLike output, int count) {
		SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), RecipeCategory.BUILDING_BLOCKS, output.asItem(), count).unlockedBy("has_block", has(getter, input)).save(recipe, getIdFor(input, output));
	}

	protected ResourceKey<Recipe<?>> getIdFor(ItemLike input, ItemLike output) {
		String path = String.format("stonecutting/%s/%s", BuiltInRegistries.ITEM.getKey(input.asItem()).getPath(), BuiltInRegistries.ITEM.getKey(output.asItem()).getPath());
		return ResourceKey.create(Registries.RECIPE, prefix(path));
	}

	protected Criterion<InventoryChangeTrigger.TriggerInstance> has(HolderGetter<Item> getter, ItemLike item) {
		return CriteriaTriggers.INVENTORY_CHANGED.createCriterion(new InventoryChangeTrigger.TriggerInstance(Optional.empty(), InventoryChangeTrigger.TriggerInstance.Slots.ANY, Collections.singletonList(ItemPredicate.Builder.item().of(getter, item).build())));
	}

	protected final ResourceKey<Recipe<?>> locCastle(String name) {
		return this.createKey("castleblock/" + name);
	}

	protected final ResourceKey<Recipe<?>> locEquip(String name) {
		return this.createKey("equipment/" + name);
	}

	protected final ResourceKey<Recipe<?>> locNaga(String name) {
		return this.createKey("nagastone/" + name);
	}

	protected final ResourceKey<Recipe<?>> locWood(String name) {
		return this.createKey("wood/" + name);
	}

	protected ResourceKey<Recipe<?>> createKey(String name) {
		return ResourceKey.create(Registries.RECIPE, TFCommon.prefix(name));
	}
}
