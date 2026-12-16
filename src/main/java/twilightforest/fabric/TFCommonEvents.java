package twilightforest.fabric;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult;
import twilightforest.fabric.util.ItemAttributeModifierContext;

public final class TFCommonEvents {

	public static final Event<EntityTickPost> ENTITY_TICK_POST = EventFactory.create(EntityTickPost.class, EventFactory.Behavior.INVOKE_ALL);
	public interface EntityTickPost { void entityTickPost(Entity entity); }

	public static final Event<LivingFall> LIVING_FALL = EventFactory.create(LivingFall.class, EventFactory.Behavior.STOP_ON_FALSE);
	public interface LivingFall { boolean livingFall(LivingEntity entity, double distance, float damageMultiplier); }

	public static final Event<LivingJump> LIVING_JUMP = EventFactory.create(LivingJump.class, EventFactory.Behavior.INVOKE_ALL);
	public interface LivingJump { void livingJump(LivingEntity entity); }

	public static final Event<PlayerTickPre> PLAYER_TICK_PRE = EventFactory.create(PlayerTickPre.class, EventFactory.Behavior.INVOKE_ALL);
	public interface PlayerTickPre { void playerTickPre(Player player); }

	public static final Event<PlayerTickPost> PLAYER_TICK_POST = EventFactory.create(PlayerTickPost.class, EventFactory.Behavior.INVOKE_ALL);
	public interface PlayerTickPost { void playerTickPost(Player player); }

	public static final Event<PlayerItemCrafted> PLAYER_ITEM_CRAFTED = EventFactory.create(PlayerItemCrafted.class, EventFactory.Behavior.INVOKE_ALL);
	public interface PlayerItemCrafted { void playerItemCrafted(Player player, ItemStack crafted, Container craftMatrix); }

	public static final Event<ProjectileImpact> PROJECTILE_IMPACT = EventFactory.create(ProjectileImpact.class, EventFactory.Behavior.STOP_ON_FALSE);
	public interface ProjectileImpact { boolean projectileImpact(Projectile projectile, HitResult ray); }

	public static final Event<AdvancementEarn> ADVANCEMENT_EARN = EventFactory.create(AdvancementEarn.class, EventFactory.Behavior.INVOKE_ALL);
	public interface AdvancementEarn { void advancementEarn(Player player, AdvancementHolder earned); }

	public static final Event<GrindstoneTake> GRINDSTONE_TAKE = EventFactory.create(GrindstoneTake.class, EventFactory.Behavior.INVOKE_ALL);
	public interface GrindstoneTake { void grindstoneTake(Player player, ItemStack top, ItemStack bottom); }

	public static final Event<ItemAttributeModifiers> ITEM_ATTRIBUTE_MODIFIERS = EventFactory.create(ItemAttributeModifiers.class, EventFactory.Behavior.INVOKE_ALL);
	public interface ItemAttributeModifiers { void itemAttributeModifiers(ItemAttributeModifierContext context); }
}
