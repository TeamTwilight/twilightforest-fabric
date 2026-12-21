package twilightforest.fabric.interfaces.extensions;

import twilightforest.fabric.util.ExtensionUtil;
import twilightforest.fabric.util.PartEntity;

import java.util.Collection;

public interface TwilightForestLevelExtension {

	default Collection<? extends PartEntity<?>> twilightforest$parts() {
		throw ExtensionUtil.createInjectionError(this.getClass(), TwilightForestLevelExtension.class);
	}
}
