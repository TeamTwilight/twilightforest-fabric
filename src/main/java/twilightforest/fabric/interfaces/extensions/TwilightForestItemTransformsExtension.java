package twilightforest.fabric.interfaces.extensions;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import twilightforest.fabric.util.ExtensionUtil;

@Environment(EnvType.CLIENT)
public interface TwilightForestItemTransformsExtension {

	default void twilightforest$setJarredTransform(ItemTransform transform) {
		throw ExtensionUtil.createInjectionError(this.getClass(), TwilightForestItemTransformsExtension.class);
	}
}
