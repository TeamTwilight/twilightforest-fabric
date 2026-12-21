package twilightforest.fabric.interfaces.extensions;

import twilightforest.fabric.util.ExtensionUtil;
import twilightforest.fabric.util.PartEntity;

public interface TwilightForestServerLevelExtension {

	default void twilightforest$addServerMultipart(PartEntity<?> partEntity) {
		throw ExtensionUtil.createInjectionError(this.getClass(), TwilightForestServerLevelExtension.class);
	}

	default void twilightforest$removeServerMultipart(int id) {
		throw ExtensionUtil.createInjectionError(this.getClass(), TwilightForestServerLevelExtension.class);
	}
}
