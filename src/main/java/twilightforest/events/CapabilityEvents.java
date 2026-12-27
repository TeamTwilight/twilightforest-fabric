package twilightforest.events;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import twilightforest.block.TFPortalBlock;
import twilightforest.config.TFConfig;
import twilightforest.init.TFDataAttachments;
import twilightforest.network.UpdateShieldPacket;

public class CapabilityEvents {

	private static final String NBT_TAG_TWILIGHT = "twilightforest_banished";

	public static void updateShields(Entity entity) {
		if (entity instanceof LivingEntity living && living.hasAttached(TFDataAttachments.FORTIFICATION_SHIELDS)) {
			entity.getAttachedOrCreate(TFDataAttachments.FORTIFICATION_SHIELDS).tick(living);
		}
	}

	public static void updatePlayerCaps(Player player) {
		if (player.getAttachedOrCreate(TFDataAttachments.FEATHER_FAN)) {
			player.ignoreFallDamageFromCurrentImpulse = true;
			player.currentImpulseImpactPos = player.position();

			if (player.onGround() || player.isSwimming() || player.isInWater()) {
				player.setAttached(TFDataAttachments.FEATHER_FAN, false);
			}
		}
		player.getAttachedOrCreate(TFDataAttachments.YETI_THROWING).tick(player);
		player.getAttachedOrCreate(TFDataAttachments.TF_PORTAL_COOLDOWN).tick(player);
	}

	public static void livingAttack() {
		ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> {
			// shields
			if (!entity.level().isClientSide() && !source.is(DamageTypeTags.BYPASSES_ARMOR)) {
				var attachment = entity.getAttachedOrCreate(TFDataAttachments.FORTIFICATION_SHIELDS);
				if (attachment.shieldsLeft() > 0) {
					attachment.breakShield(entity, false);
					return false;
				}
			}
			return true;
		});
	}

	public static void onPlayerRespawn() {
		ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
			if (TFConfig.newPlayersSpawnInTF && newPlayer.getRespawnPosition() == null) {
				CompoundTag tagCompound = oldPlayer.getPersistentData();
				CompoundTag playerData = tagCompound.getCompound(Player.PERSISTED_NBT_TAG);
				playerData.putBoolean(NBT_TAG_TWILIGHT, false); // set to false so that the method works
				tagCompound.put(Player.PERSISTED_NBT_TAG, playerData); // commit
				banishNewbieToTwilightZone(newPlayer);
			}
		});
	}

	/**
	 * When player logs in, report conflict status, set progression status
	 */
	public static void playerLogsIn(PlayerEvent.PlayerLoggedInEvent event) {
		if (!event.getEntity().level().isClientSide() && event.getEntity() instanceof ServerPlayer) {
			updateCapabilities((ServerPlayer) event.getEntity(), event.getEntity());
			banishNewbieToTwilightZone(event.getEntity());
		}
	}

	public static void playerPortals(PlayerEvent.PlayerChangedDimensionEvent event) {
		if (!event.getEntity().level().isClientSide() && event.getEntity() instanceof ServerPlayer player) {
			updateCapabilities(player, event.getEntity());
		}
	}

	public static void onStartTracking(PlayerEvent.StartTracking event) {
		updateCapabilities((ServerPlayer) event.getEntity(), event.getTarget());
	}

	// send any capabilities that are needed client-side
	private static void updateCapabilities(ServerPlayer clientTarget, Entity shielded) {
		var attachment = shielded.getAttachedOrCreate(TFDataAttachments.FORTIFICATION_SHIELDS);
		if (attachment.shieldsLeft() > 0) {
			ServerPlayNetworking.send(clientTarget, new UpdateShieldPacket(shielded.getId(), attachment.temporaryShieldsLeft(), attachment.permanentShieldsLeft()));
		}
	}

	// Teleport first-time players to Twilight Forest
	private static void banishNewbieToTwilightZone(Player player) {
		CompoundTag tagCompound = player.getPersistentData();
		CompoundTag playerData = tagCompound.getCompound(Player.PERSISTED_NBT_TAG);

		// getBoolean returns false, if false or didn't exist
		boolean shouldBanishPlayer = TFConfig.newPlayersSpawnInTF && !playerData.getBoolean(NBT_TAG_TWILIGHT);

		playerData.putBoolean(NBT_TAG_TWILIGHT, true); // set true once player has spawned either way
		tagCompound.put(Player.PERSISTED_NBT_TAG, playerData); // commit

		if (shouldBanishPlayer)
			TFPortalBlock.attemptSendEntity(player, true, TFConfig.portalForNewPlayerSpawn); // See ya hate to be ya
	}
}
