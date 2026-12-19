package twilightforest.fabric.util;

import tamaized.beanification.Autowired;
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
}
