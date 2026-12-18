package twilightforest.init.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;
import twilightforest.item.travellers_gear.modifiers.*;

public class TravellersModifierTypes {

	public static final Holder<MapCodec<? extends TravellersModifier>> ATTRIBUTE_ENTRY = RegistryUtil.registerTravellersModifierType("attribute", TravellersEntryModifier.CODEC);
	public static final Holder<MapCodec<? extends TravellersModifier>> BUILTIN = RegistryUtil.registerTravellersModifierType("builtin", BuiltinTravellersComponentModifier.CODEC);
	public static final Holder<MapCodec<? extends TravellersModifier>> COMPONENT = RegistryUtil.registerTravellersModifierType("component", TravellersComponentModifier.CODEC);
	public static final Holder<MapCodec<? extends TravellersModifier>> TRANSFERABLE_COMPONENT = RegistryUtil.registerTravellersModifierType("transferable_component", TransferableComponentModifier.CODEC);

	public static void register() {
		TFCommon.LOGGER.info("Registering travellers modifier types...");
	}
}
