package twilightforest.config;

import net.fabricmc.loader.api.FabricLoader;
import twilightforest.TFCommon;

public final class ConfigProxy {

	public static final TFConfigAccess CONFIG = instantiateConfig();

	private static TFConfigAccess instantiateConfig() {
		if (FabricLoader.getInstance().isModLoaded(TFCommon.FCAP_ID))
			try {
				return (TFConfigAccess) Class.forName("twilightforest.compat.config.FCAPConfig").getConstructor().newInstance();
			} catch (ReflectiveOperationException e) {
				throw new RuntimeException("Failed to instantiate config proxy", e);
			}
		return new DefaultConfig();
	}
}
