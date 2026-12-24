package twilightforest.fabric.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import tamaized.beanification.Autowired;
import tamaized.beanification.connector.fabric.RequiresEnv;
import twilightforest.client.MultipartRenderDispatcher;

@Environment(EnvType.CLIENT)
public final class ClientBeanAccess {

	@Autowired
	@RequiresEnv(EnvType.CLIENT)
	public static MultipartRenderDispatcher multipartRenderDispatcher;
}
