package twilightforest.fabric.injections;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import twilightforest.fabric.common.PartEntity;
import twilightforest.fabric.util.ExtensionUtil;

import java.util.Collection;

public interface TFLevelExtension {

	default Collection<PartEntity<?>> twilightforest$getPartEntities() {
		return twilightforest$getPartEntityMap().values();
	}

	default Int2ObjectMap<PartEntity<?>> twilightforest$getPartEntityMap() {
		throw ExtensionUtil.createInjectionError(this.getClass(), TFLevelExtension.class);
	}
}
