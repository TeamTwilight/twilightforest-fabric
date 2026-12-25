package twilightforest.init;

import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import twilightforest.TwilightForestMod;
import twilightforest.advancements.*;
import twilightforest.fabric.registry.LazyHolder;
import twilightforest.fabric.registry.LazyRegistrar;

public class TFAdvancements {

	public static final LazyRegistrar<CriterionTrigger<?>> TRIGGERS = LazyRegistrar.create(Registries.TRIGGER_TYPE, TwilightForestMod.ID);

	public static final LazyHolder<CriterionTrigger<?>, SimpleAdvancementTrigger> MADE_TF_PORTAL = TRIGGERS.register("make_tf_portal", SimpleAdvancementTrigger::new);
	public static final LazyHolder<CriterionTrigger<?>, SimpleAdvancementTrigger> CONSUME_HYDRA_CHOP = TRIGGERS.register("consume_hydra_chop_on_low_hunger", SimpleAdvancementTrigger::new);
	public static final LazyHolder<CriterionTrigger<?>, SimpleAdvancementTrigger> QUEST_RAM_COMPLETED = TRIGGERS.register("complete_quest_ram", SimpleAdvancementTrigger::new);
	public static final LazyHolder<CriterionTrigger<?>, SimpleAdvancementTrigger> PLACED_TROPHY_ON_PEDESTAL = TRIGGERS.register("placed_on_trophy_pedestal", SimpleAdvancementTrigger::new);
	public static final LazyHolder<CriterionTrigger<?>, SimpleAdvancementTrigger> ACTIVATED_GHAST_TRAP = TRIGGERS.register("activate_ghast_trap", SimpleAdvancementTrigger::new);
	public static final LazyHolder<CriterionTrigger<?>, StructureClearedTrigger> STRUCTURE_CLEARED = TRIGGERS.register("structure_cleared", StructureClearedTrigger::new);
	public static final LazyHolder<CriterionTrigger<?>, DrinkFromFlaskTrigger> DRINK_FROM_FLASK = TRIGGERS.register("drink_from_flask", DrinkFromFlaskTrigger::new);
	public static final LazyHolder<CriterionTrigger<?>, KillBugTrigger> KILL_BUG = TRIGGERS.register("kill_bug", KillBugTrigger::new);
	public static final LazyHolder<CriterionTrigger<?>, HurtBossTrigger> HURT_BOSS = TRIGGERS.register("hurt_boss", HurtBossTrigger::new);
	public static final LazyHolder<CriterionTrigger<?>, SimpleAdvancementTrigger> KILL_ALL_PHANTOMS = TRIGGERS.register("kill_all_phantoms", SimpleAdvancementTrigger::new);
	public static final LazyHolder<CriterionTrigger<?>, UncraftItemTrigger> UNCRAFT_ITEM = TRIGGERS.register("uncraft_item", UncraftItemTrigger::new);
}
