package twilightforest.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import twilightforest.TFCommon;
import twilightforest.enchantment.ApplyFrostedEffect;
import twilightforest.enchantment.RechargeScepterEffect;
import twilightforest.enchantment.SmashBlocksEffect;
import twilightforest.fabric.util.RegistryUtil;

public class TFEnchantmentEffects {

	public static final Holder<MapCodec<? extends EnchantmentEntityEffect>> APPLY_FROSTED = RegistryUtil.registerEnchantmentEntityEffectType("apply_frosted", ApplyFrostedEffect.CODEC);
	public static final Holder<MapCodec<? extends EnchantmentEntityEffect>> RECHARGE_SCEPTER = RegistryUtil.registerEnchantmentEntityEffectType("recharge_scepter", RechargeScepterEffect.CODEC);
	public static final Holder<MapCodec<? extends EnchantmentEntityEffect>> SMASH_BLOCKS = RegistryUtil.registerEnchantmentEntityEffectType("smash_blocks", SmashBlocksEffect.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering enchantment entity effects...");
	}
}
