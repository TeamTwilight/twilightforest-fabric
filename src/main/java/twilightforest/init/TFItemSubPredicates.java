package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.core.component.predicates.DataComponentPredicate;
import twilightforest.TFCommon;
import twilightforest.advancements.predicate.ItemColorPredicate;
import twilightforest.fabric.util.RegistryUtil;

public class TFItemSubPredicates {

	public static final Holder<DataComponentPredicate.Type<ItemColorPredicate>> COLOR = RegistryUtil.registerDataComponentPredicateType("color", ItemColorPredicate.TYPE);

	public static void register() {
		TFCommon.LOGGER.info("Registering data component predicate types...");
	}
}
