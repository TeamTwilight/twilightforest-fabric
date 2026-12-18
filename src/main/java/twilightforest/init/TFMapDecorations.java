package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;

public class TFMapDecorations {

	public static final Holder<MapDecorationType> HEDGE_MAZE = register("hedge_maze");
	public static final Holder<MapDecorationType> SMALL_HOLLOW_HILL = register("small_hollow_hill");
	public static final Holder<MapDecorationType> MEDIUM_HOLLOW_HILL = register("medium_hollow_hill");
	public static final Holder<MapDecorationType> LARGE_HOLLOW_HILL = register("large_hollow_hill");
	public static final Holder<MapDecorationType> QUEST_GROVE = register("quest_grove");
	public static final Holder<MapDecorationType> NAGA_COURTYARD = register("naga_courtyard");
	public static final Holder<MapDecorationType> LICH_TOWER = register("lich_tower");
	public static final Holder<MapDecorationType> LABYRINTH = register("labyrinth");
	public static final Holder<MapDecorationType> HYDRA_LAIR = register("hydra_lair");
	public static final Holder<MapDecorationType> KNIGHT_STRONGHOLD = register("knight_stronghold");
	public static final Holder<MapDecorationType> DARK_TOWER = register("dark_tower");
	public static final Holder<MapDecorationType> YETI_LAIR = register("yeti_lair");
	public static final Holder<MapDecorationType> AURORA_PALACE = register("aurora_palace");
	public static final Holder<MapDecorationType> TROLL_CAVES = register("troll_caves");
	public static final Holder<MapDecorationType> FINAL_CASTLE = register("final_castle");

	private static Holder<MapDecorationType> register(String name) {
		return RegistryUtil.registerMapDecorationType(name, new MapDecorationType(TFCommon.prefix(name), true, true));
	}

	public static void register() {
		TFCommon.LOGGER.info("Registering map decoration types...");
	}
}
