package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.item.recipe.*;
import twilightforest.item.recipe.travellers.TravellersGearModifierShapedRecipe;
import twilightforest.item.recipe.travellers.TravellersGearModifierShapelessRecipe;
import twilightforest.item.recipe.travellers.TravellersVestGlovesMergeRecipe;

public class TFRecipes {

	public static final Holder<RecipeSerializer<CasketRepairRecipe>> CASKET_REPAIR_RECIPE = RegistryUtil.registerRecipeSerializer("casket_repair_recipe", CasketRepairRecipe.SERIALIZER);
	public static final Holder<RecipeSerializer<EmperorsClothRecipe>> EMPERORS_CLOTH_RECIPE = RegistryUtil.registerRecipeSerializer("emperors_cloth_recipe", EmperorsClothRecipe.SERIALIZER);
	public static final Holder<RecipeSerializer<SimpleRepairRecipe>> SIMPLE_REPAIR_RECIPE = RegistryUtil.registerRecipeSerializer("simple_repair", SimpleRepairRecipe.SERIALIZER);
	public static final Holder<RecipeSerializer<ComplexRepairRecipe>> COMPLEX_REPAIR_RECIPE = RegistryUtil.registerRecipeSerializer("complex_repair", ComplexRepairRecipe.SERIALIZER);
	public static final Holder<RecipeSerializer<UncraftingRecipe>> UNCRAFTING_SERIALIZER = RegistryUtil.registerRecipeSerializer("uncrafting", UncraftingRecipe.SERIALIZER);
	public static final Holder<RecipeSerializer<TravellersGearModifierShapelessRecipe>> MODIFIER_SHAPELESS_RECIPE_SERIALIZER = RegistryUtil.registerRecipeSerializer("travellers_gear_modifier_shapeless_recipe", TravellersGearModifierShapelessRecipe.SERIALIZER);
	public static final Holder<RecipeSerializer<TravellersGearModifierShapedRecipe>> MODIFIER_SHAPED_RECIPE_SERIALIZER = RegistryUtil.registerRecipeSerializer("travellers_gear_modifier_shaped_recipe", TravellersGearModifierShapedRecipe.SERIALIZER);
	public static final Holder<RecipeSerializer<TravellersVestGlovesMergeRecipe>> TRAVELLERS_VEST_GLOVES_MERGE_RECIPE_SERIALIZER = RegistryUtil.registerRecipeSerializer("travellers_vest_gloves_merge_recipe", TravellersVestGlovesMergeRecipe.SERIALIZER);
	public static final Holder<RecipeSerializer<ComponentAttachingSmithingRecipe>> NO_TEMPLATE_SMITHING_SERIALIZER = RegistryUtil.registerRecipeSerializer("no_template_smithing", ComponentAttachingSmithingRecipe.SERIALIZER);
	public static final Holder<RecipeSerializer<DryingRecipe>> DRYING_SERIALIZER = RegistryUtil.registerRecipeSerializer("drying", DryingRecipe.SERIALIZER);

	public static final Holder<RecipeType<UncraftingRecipe>> UNCRAFTING_RECIPE = RegistryUtil.registerRecipeType("uncrafting", new RecipeType<UncraftingRecipe>() {
		public String toString() {
			return "uncrafting";
		}
	});

	public static final Holder<RecipeType<DryingRecipe>> DRYING_RECIPE = RegistryUtil.registerRecipeType("drying", new RecipeType<DryingRecipe>() {
		public String toString() {
			return "drying";
		}
	});

	public static void register() {
		TFCommon.LOGGER.info("Registering recipe serializers...");
		TFCommon.LOGGER.info("Registering recipe types...");
	}
}
