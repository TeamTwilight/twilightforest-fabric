package twilightforest.events;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import tamaized.beanification.Component;
import tamaized.beanification.PostConstruct;
import twilightforest.entity.IHostileMount;
import twilightforest.fabric.TFCommonEvents;
import twilightforest.init.TFDamageTypes;
import twilightforest.init.TFDataAttachments;

@Component
public class HostileMountEvents {

	public static volatile boolean allowDismount = false;

	@PostConstruct
	private void setup() {
		ServerLivingEntityEvents.ALLOW_DAMAGE.register(this::handleMountDamage);
		TFCommonEvents.ENTITY_TICK_POST.register(this::preventHostilMountCrouching);
		ServerPlayerEvents.LEAVE.register(this::playerLogOut);
	}

	private boolean handleMountDamage(LivingEntity entity, DamageSource source, float amount) {
		// lets not make the player take suffocation damage if riding something
		if (entity instanceof Player && isRidingUnfriendly(entity) && source.is(DamageTypes.IN_WALL)) {
			return false;
		}

		if (source.is(DamageTypes.FALL) && entity.getAttachedOrCreate(TFDataAttachments.YETI_THROWING).getThrown()) {
			entity.hurt(TFDamageTypes.getEntityDamageSource(entity.level(), TFDamageTypes.YEETED, entity.getAttachedOrCreate(TFDataAttachments.YETI_THROWING).getThrower()), amount);
			return false;
		}

		return true;
	}

	private void playerLogOut(ServerPlayer player) {
			hostileDismount(player);
	}

	public static boolean preventTeleportingOffHostileMounts(Entity entity) {
		// if our grabbed target tries to teleport dont let them
		return !(entity instanceof LivingEntity living) || !isRidingUnfriendly(living);
	}

	public static void hostileDismount(Entity rider) {
		HostileMountEvents.allowDismount = true;
		rider.stopRiding();
		HostileMountEvents.allowDismount = false;
	}

	private void preventHostilMountCrouching(Entity entity) {
		if (entity instanceof IHostileMount)
			entity.getPassengers().forEach(e -> e.setShiftKeyDown(false));
	}

	public static boolean isRidingUnfriendly(LivingEntity entity) {
		return entity.isPassenger() && entity.getVehicle() instanceof IHostileMount;
	}
}
