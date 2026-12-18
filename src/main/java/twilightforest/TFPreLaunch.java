package twilightforest;

import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import tamaized.beanification.connector.fabric.FabricBeanContextConnector;

public final class TFPreLaunch implements PreLaunchEntrypoint {

	@Override
	public void onPreLaunch() {
		FabricBeanContextConnector.init(TFCommon.ID);
	}
}
