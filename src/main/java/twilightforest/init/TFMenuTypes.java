package twilightforest.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import twilightforest.TwilightForestMod;
import twilightforest.fabric.registry.LazyHolder;
import twilightforest.fabric.registry.LazyRegistrar;
import twilightforest.inventory.UncraftingMenu;

public class TFMenuTypes {

	public static final LazyRegistrar<MenuType<?>> CONTAINERS = LazyRegistrar.create(Registries.MENU, TwilightForestMod.ID);

	public static final LazyHolder<MenuType<?>, MenuType<UncraftingMenu>> UNCRAFTING = CONTAINERS.register("uncrafting",
		() -> new MenuType<>(UncraftingMenu::fromNetwork, FeatureFlags.REGISTRY.allFlags()));
}
