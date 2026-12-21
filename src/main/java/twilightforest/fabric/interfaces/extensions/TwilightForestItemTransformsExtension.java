package twilightforest.fabric.interfaces.extensions;

import net.minecraft.client.resources.model.cuboid.ItemTransform;
import twilightforest.fabric.util.ExtensionUtil;

public interface TwilightForestItemTransformsExtension {

	default void twilightforest$setJarredTransform(ItemTransform transform) {
		throw ExtensionUtil.createInjectionError(this.getClass(), TwilightForestItemTransformsExtension.class);
	}
}
