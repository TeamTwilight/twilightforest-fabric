package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;

public class TFAttributes {

	public static final Holder<Attribute> CLONE_COUNT = RegistryUtil.registerAttribute("clone_count", new RangedAttribute("attribute.name.lich.clone_count", 2, 0, 1024).setSyncable(true));
	public static final Holder<Attribute> SHIELD_STRENGTH = RegistryUtil.registerAttribute("max_shield_strength", new RangedAttribute("attribute.name.lich.shield_strength", 6, 0, 1024).setSyncable(true));
	public static final Holder<Attribute> MINION_COUNT = RegistryUtil.registerAttribute("minion_count", new RangedAttribute("attribute.name.lich.minion_count", 9, 0, 1024).setSyncable(true));

	public static void register() {
		TFCommon.LOGGER.info("Registering attributes...");
	}
}
