package twilightforest.fabric.util;

import net.fabricmc.api.EnvType;
import tamaized.beanification.Autowired;
import tamaized.beanification.connector.fabric.RequiresEnv;
import twilightforest.client.FoliageColorHandler;
import twilightforest.client.MultipartRenderDispatcher;
import twilightforest.client.event.ClientGameEvents;
import twilightforest.client.event.CloudEvents;
import twilightforest.util.ArmorUtil;
import twilightforest.util.multiparts.MultipartEntityUtil;
import twilightforest.world.components.BiomeColorAlgorithms;

public final class MixinBeanAccess {

	@Autowired
	public static ArmorUtil armorUtil;

	@Autowired
	public static BiomeColorAlgorithms biomeColorAlgorithms;

	@Autowired
	public static MultipartEntityUtil multipartEntityUtil;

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
