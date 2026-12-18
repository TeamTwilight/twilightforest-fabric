package twilightforest.fabric.util;

import net.fabricmc.api.EnvType;
import tamaized.beanification.Autowired;
import tamaized.beanification.connector.fabric.RequiresEnv;
import twilightforest.client.FoliageColorHandler;
import twilightforest.client.MultipartRenderDispatcher;
import twilightforest.client.event.ClientGameEvents;
import twilightforest.client.event.CloudEvents;
import twilightforest.command.TFCommand;
import twilightforest.util.ArmorUtil;
import twilightforest.util.HolidayEvent;
import twilightforest.util.multiparts.MultipartEntityUtil;
import twilightforest.world.components.BiomeColorAlgorithms;
import twilightforest.world.components.structures.util.StructureTemplateDefinitions;

public final class BeanAccess {

	@Autowired
	public static ArmorUtil armorUtil;

	@Autowired
	public static BiomeColorAlgorithms biomeColorAlgorithms;

	@Autowired
	public static MultipartEntityUtil multipartEntityUtil;

	@Autowired
	public static TFCommand tfCommand;

	@Autowired
	public static HolidayEvent holidayEvent;

	@Autowired
	public static StructureTemplateDefinitions structureTemplateDefinitions;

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
