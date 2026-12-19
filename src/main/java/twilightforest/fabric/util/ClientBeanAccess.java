package twilightforest.fabric.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import tamaized.beanification.Autowired;
import tamaized.beanification.connector.fabric.RequiresEnv;
import twilightforest.client.FoliageColorHandler;
import twilightforest.client.MultipartRenderDispatcher;
import twilightforest.client.event.ClientGameEvents;
import twilightforest.client.event.CloudEvents;

@Environment(EnvType.CLIENT)
public final class ClientBeanAccess {

	@Autowired
	@RequiresEnv(EnvType.CLIENT)
	public static FoliageColorHandler foliageColorHandler;

	@Autowired
	@RequiresEnv(EnvType.CLIENT)
	public static MultipartRenderDispatcher multipartRenderDispatcher;

	@Autowired
	@RequiresEnv(EnvType.CLIENT)
	public static CloudEvents cloudEvents;

	@Autowired
	@RequiresEnv(EnvType.CLIENT)
	public static ClientGameEvents clientGameEvents;
}
