package twilightforest.init;

import com.google.common.collect.ImmutableSet;
import net.fabricmc.fabric.api.object.builder.v1.world.poi.PointOfInterestHelper;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import twilightforest.TwilightForestMod;

public class TFPOITypes {

	public static final Holder<PoiType> GHAST_TRAP = BuiltInRegistries.POINT_OF_INTEREST_TYPE.wrapAsHolder(PointOfInterestHelper.register(TwilightForestMod.prefix("ghast_trap"), 0, 1, ImmutableSet.copyOf(TFBlocks.GHAST_TRAP.get().getStateDefinition().getPossibleStates())));
}
