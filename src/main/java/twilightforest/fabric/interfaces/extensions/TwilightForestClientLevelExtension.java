package twilightforest.fabric.interfaces.extensions;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import twilightforest.fabric.util.ExtensionUtil;
import twilightforest.fabric.util.PartEntity;

@Environment(EnvType.CLIENT)
public interface TwilightForestClientLevelExtension {

	default void twilightforest$addClientMultipart(PartEntity<?> partEntity) {
		throw ExtensionUtil.createInjectionError(this.getClass(), TwilightForestClientLevelExtension.class);
	}

	default void twilightforest$removeClientMultipart(PartEntity<?> partEntity) {
		throw ExtensionUtil.createInjectionError(this.getClass(), TwilightForestClientLevelExtension.class);
	}
}
