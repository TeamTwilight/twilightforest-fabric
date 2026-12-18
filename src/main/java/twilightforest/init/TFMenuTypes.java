package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.inventory.UncraftingMenu;

public class TFMenuTypes {

	public static final Holder<MenuType<UncraftingMenu>> UNCRAFTING = RegistryUtil.registerMenuType("uncrafting", new MenuType<>(UncraftingMenu::fromNetwork, FeatureFlags.REGISTRY.allFlags()));

	public static void register() {
		TFCommon.LOGGER.info("Registering menu types...");
	}
}
