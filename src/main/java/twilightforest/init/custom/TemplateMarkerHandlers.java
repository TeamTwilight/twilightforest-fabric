package twilightforest.init.custom;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.codec.RegistryFileCodec;
import net.minecraft.resources.ResourceKey;
import twilightforest.TFRegistries;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.world.components.structures.markerhandler.*;
import twilightforest.world.components.structures.util.TemplateMarkerHandlerList;

public class TemplateMarkerHandlers {

	public static final Codec<TemplateMarkerHandlerType> TYPE_CODEC = Codec.lazyInitialized(TFRegistries.TEMPLATE_MARKER_HANDLER_TYPES::byNameCodec);
	public static final Codec<TemplateMarkerHandler> DISPATCH_CODEC = TYPE_CODEC.dispatch("type", TemplateMarkerHandler::getType, TemplateMarkerHandlerType::getCodec);
	public static final Codec<Holder<TemplateMarkerHandler>> HOLDER_CODEC = RegistryFileCodec.create(TFRegistries.Keys.TEMPLATE_MARKER_HANDLER, DISPATCH_CODEC, true);

	public static final Holder<TemplateMarkerHandlerType> BLOCK_PLACEMENT = RegistryUtil.registerTemplateMarkerHandlerType("block_placement", () -> BlockPlaceMarkerHandler.CODEC);
	public static final Holder<TemplateMarkerHandlerType> HANDLER_SWITCH = RegistryUtil.registerTemplateMarkerHandlerType("handler_switch", () -> SwitchMarkerHandler.CODEC);
	public static final Holder<TemplateMarkerHandlerType> ROTATION = RegistryUtil.registerTemplateMarkerHandlerType("rotation", () -> RotationMarkerHandler.CODEC);
	public static final Holder<TemplateMarkerHandlerType> DRYING_RACK = RegistryUtil.registerTemplateMarkerHandlerType("drying_rack", () -> DryingRackMarkerHandler.CODEC);
	public static final Holder<TemplateMarkerHandlerType> PAINTING = RegistryUtil.registerTemplateMarkerHandlerType("painting", () -> PaintingMarkerHandler.CODEC);
	public static final Holder<TemplateMarkerHandlerType> LOOT = RegistryUtil.registerTemplateMarkerHandlerType("loot", () -> LootMarkerHandler.CODEC);

	public static final ResourceKey<TemplateMarkerHandlerList> CAMP_MARKER_HANDLERS = ResourceKey.create(TFRegistries.Keys.TEMPLATE_MARKER_HANDLER_LIST, TFCommon.prefix("camp_marker_handlers"));

	// TODO
	//  Lich Tower:
	//    Dangling handler
	//    List handler
	//    Mason jar handler
	//    Skull handler
	//    Candle handler
	//    Candled Skull handler
	//    Bookshelf handler
	//    Bookshelf Mimic handler
	//    Lectern handler
	//    Spawner handler

	public static void register() {
		TFCommon.LOGGER.info("Registering template marker handler types...");
	}
}
