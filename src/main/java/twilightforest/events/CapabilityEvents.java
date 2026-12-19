package twilightforest.events;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Unit;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.LevelData;
import tamaized.beanification.Component;
import tamaized.beanification.PostConstruct;
import twilightforest.TFCommon;
import twilightforest.components.entity.FortificationShieldAttachment;
import twilightforest.fabric.TFCommonEvents;
import twilightforest.init.TFDataAttachments;
import twilightforest.init.TFDimension;
import twilightforest.world.NoReturnTeleporter;
import twilightforest.world.TFTeleporter;

@Component
public class CapabilityEvents {

	@PostConstruct
	private void setup() {
		TFCommonEvents.ENTITY_TICK_POST.register(this::updateShields);
		TFCommonEvents.PLAYER_TICK_POST.register(this::updatePlayerCaps);
		ServerLivingEntityEvents.ALLOW_DAMAGE.register(this::absorbShieldHits);
		ServerPlayerEvents.AFTER_RESPAWN.register(this::spawnInTFIfNecessary);
		ServerPlayerEvents.JOIN.register(this::playerLogsIn);
	}

	private void updateShields(Entity entity) {
		if (entity instanceof LivingEntity living && !living.level().isClientSide() && living.hasAttached(TFDataAttachments.FORTIFICATION_SHIELDS)) {
			entity.getAttachedOrCreate(TFDataAttachments.FORTIFICATION_SHIELDS).tick(living);
		}
	}

	private void updatePlayerCaps(Player player) {
		if (player.getAttachedOrCreate(TFDataAttachments.FEATHER_FAN)) {
			player.setIgnoreFallDamageFromCurrentImpulse(true, player.position());
			player.currentImpulseImpactPos = player.position();

			if (player.onGround() || player.isSwimming() || player.isInWater()) {
				player.setAttached(TFDataAttachments.FEATHER_FAN, false);
			}
		}
		player.getAttachedOrCreate(TFDataAttachments.YETI_THROWING).tick(player);
		player.getAttachedOrCreate(TFDataAttachments.TF_PORTAL_COOLDOWN).tick(player);
	}

	private boolean absorbShieldHits(LivingEntity entity, DamageSource source, float amount) {
		// shields
		if (!entity.level().isClientSide() && !source.is(DamageTypeTags.BYPASSES_ARMOR)) {
            FortificationShieldAttachment attachment = entity.getAttachedOrCreate(TFDataAttachments.FORTIFICATION_SHIELDS);
			if (attachment.shieldsLeft() > 0) {
				if (entity.getInvulnerableTime() <= 0) {
					attachment.breakShield(entity, false);
					FortificationShieldAttachment.addShieldBreakParticles(source, entity);
					entity.setInvulnerableTime(20); //invulnerableDuration was only a static constant.
				}
				return false;
			}
		}

		return true;
	}

	private void spawnInTFIfNecessary(ServerPlayer oldPlayer, ServerPlayer newPlayer, boolean alive) {
		if (newPlayer.getRespawnConfig() == null) {
			newSpawnInTwilightForest(newPlayer);
		}
	}

	/**
	 * When player logs in, report conflict status, set progression status
	 */
	public void playerLogsIn(ServerPlayer player) {
		if (!player.hasAttached(TFDataAttachments.BANISHED_TO_TWILIGHT_FOREST))
			newSpawnInTwilightForest(player);
	}

	private static void newSpawnInTwilightForest(ServerPlayer player) {
		if (!TFCommon.config().getNewPlayersSpawnInTF())
			return;
		ServerLevel level = player.level().getServer().getLevel(TFDimension.DIMENSION_KEY);
		if (level == null)
			return;

		BlockPos newDefaultSpawn = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, player.blockPosition());

		player.teleport(TFCommon.config().getPortalForNewPlayerSpawn() ?
			TFTeleporter.createTransition(player, level, newDefaultSpawn, true) :
			NoReturnTeleporter.createNoPortalTransition(level, player, newDefaultSpawn));
		ServerPlayer.RespawnConfig newSpawn = new ServerPlayer.RespawnConfig(
			LevelData.RespawnData.of(TFDimension.DIMENSION_KEY, newDefaultSpawn, player.getYRot(), player.getXRot()), true);
		player.setRespawnPosition(newSpawn, false);

		player.setAttached(TFDataAttachments.BANISHED_TO_TWILIGHT_FOREST, Unit.INSTANCE);
	}
}
