package twilightforest.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantment;
import twilightforest.TwilightForestMod;
import twilightforest.enchantment.ChillAuraEnchantment;
import twilightforest.enchantment.DestructionEnchantment;
import twilightforest.enchantment.FireReactEnchantment;
import twilightforest.fabric.registry.LazyHolder;
import twilightforest.fabric.registry.LazyRegistrar;

public class TFEnchantments {
	public static final LazyRegistrar<Enchantment> ENCHANTMENTS = LazyRegistrar.create(Registries.ENCHANTMENT, TwilightForestMod.ID);

	public static final LazyHolder<Enchantment, Enchantment> FIRE_REACT = ENCHANTMENTS.register("fire_react", () -> new FireReactEnchantment(4));
	public static final LazyHolder<Enchantment, Enchantment> CHILL_AURA = ENCHANTMENTS.register("chill_aura", () -> new ChillAuraEnchantment(4));
	public static final LazyHolder<Enchantment, Enchantment> DESTRUCTION = ENCHANTMENTS.register("destruction", () -> new DestructionEnchantment(3));
}
