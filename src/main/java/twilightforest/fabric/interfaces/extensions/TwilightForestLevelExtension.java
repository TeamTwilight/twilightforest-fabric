package twilightforest.fabric.interfaces.extensions;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import twilightforest.fabric.util.ExtensionUtil;
import twilightforest.fabric.util.PartEntity;

public interface TwilightForestLevelExtension {

	default Int2ObjectMap<PartEntity<?>> twilightforest$getPartEntityMap() {
		throw ExtensionUtil.createInjectionError(this.getClass(), TwilightForestLevelExtension.class);
	}
}
