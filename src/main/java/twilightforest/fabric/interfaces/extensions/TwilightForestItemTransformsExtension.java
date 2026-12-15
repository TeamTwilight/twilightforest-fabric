package twilightforest.fabric.interfaces.extensions;

import net.minecraft.client.resources.model.cuboid.ItemTransform;
import twilightforest.fabric.util.MixinUtil;

public interface TwilightForestItemTransformsExtension {

	default void twilightforest$setJarredTransform(ItemTransform transform) {
		throw MixinUtil.createInjectionError(this.getClass(), TwilightForestItemTransformsExtension.class);
	}
}
