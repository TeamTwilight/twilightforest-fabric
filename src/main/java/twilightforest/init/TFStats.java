package twilightforest.init;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;
import twilightforest.TFCommon;
import twilightforest.fabric.util.RegistryUtil;

import java.util.ArrayList;
import java.util.List;

public class TFStats {

	private static final List<Runnable> STAT_SETUP = new ArrayList<>();

	public static final Holder<Identifier> BUGS_SQUISHED = makeTFStat("bugs_squished");
	public static final Holder<Identifier> UNCRAFTING_TABLE_INTERACTIONS = makeTFStat("uncrafting_table_interactions");
	public static final Holder<Identifier> TROPHY_PEDESTALS_ACTIVATED = makeTFStat("trophy_pedestals_activated");
	public static final Holder<Identifier> E115_SLICES_EATEN = makeTFStat("e115_slices_eaten");
	public static final Holder<Identifier> TORCHBERRIES_HARVESTED = makeTFStat("torchberries_harvested");
	public static final Holder<Identifier> BLOCKS_CRUMBLED = makeTFStat("blocks_crumbled");
	public static final Holder<Identifier> LIFE_CHARMS_ACTIVATED = makeTFStat("life_charms_activated");
	public static final Holder<Identifier> KEEPING_CHARMS_ACTIVATED = makeTFStat("keeping_charms_activated");
	public static final Holder<Identifier> SKULL_CANDLES_MADE = makeTFStat("skull_candles_made");
	public static final Holder<Identifier> TF_SHIELDS_BROKEN = makeTFStat("tf_shields_broken");

	private static Holder<Identifier> makeTFStat(String key) {
		Identifier identifier = TFCommon.prefix(key);
		STAT_SETUP.add(() -> Stats.CUSTOM.get(identifier, StatFormatter.DEFAULT));
		return RegistryUtil.registerCustomStat(key, identifier);
	}

	public static void register() {
		STAT_SETUP.forEach(Runnable::run);
		TFCommon.LOGGER.info("Registering stats...");
	}
}
