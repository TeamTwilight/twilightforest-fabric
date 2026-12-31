package twilightforest.fabric.injections;

import twilightforest.fabric.util.ExtensionUtil;

public interface TFMinecraftExtension {

	default float twilightforest$getPartialTick() {
		throw ExtensionUtil.createInjectionError(this.getClass(), TFMinecraftExtension.class);
	}
}
