package twilightforest.events;

import com.mojang.datafixers.util.Pair;
import net.fabricmc.fabric.api.entity.FakePlayer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.player.BlockEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleEvents;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;
import tamaized.beanification.Component;
import tamaized.beanification.PostConstruct;
import twilightforest.TFCommon;
import twilightforest.block.TFPortalBlock;
import twilightforest.fabric.TFCommonEvents;
import twilightforest.init.TFAdvancements;
import twilightforest.init.TFBlocks;
import twilightforest.init.TFDimension;
import twilightforest.init.TFGameRules;
import twilightforest.network.AreaProtectionPacket;
import twilightforest.network.CreatePortalItemEmitterPacket;
import twilightforest.network.EnforceProgressionStatusPacket;
import twilightforest.network.MissingAdvancementToastPacket;
import twilightforest.network.StructureProtectionPacket;
import twilightforest.tags.TFBlockTags;
import twilightforest.tags.TFEntityTypeTags;
import twilightforest.tags.TFItemTags;
import twilightforest.util.Enforcement;
import twilightforest.util.PlayerHelper;
import twilightforest.util.landmarks.LandmarkUtil;
import twilightforest.world.components.structures.util.AdvancementLockedStructure;
import twilightforest.world.components.structures.util.ProgressionPiece;
import twilightforest.world.components.structures.util.ProgressionStructure;

import java.util.*;

/**
 * A class to store events relating to progression
 */
@Component
public class ProgressionEvents {

	@PostConstruct
	private void setup() {
		GameRuleEvents.changeCallback(TFGameRules.ENFORCED_PROGRESSION_RULE.value()).register(this::gameRuleChanged);
		PlayerBlockBreakEvents.BEFORE.register(this::preventLockedAreaBlockBreaking);
		BlockEvents.USE_ITEM_ON.register(this::preventLockedAreaBlockPlacing);
		BlockEvents.USE_ITEM_ON.register(this::preventLockedAreaBlockInteracting);
		ServerLivingEntityEvents.ALLOW_DAMAGE.register(this::preventLockedAreaEntityDamage);
		TFCommonEvents.PLAYER_TICK_POST.register(this::performProtectionAndPortalChecks);
		ServerPlayerEvents.JOIN.register(this::syncProgressionGameRuleStatus);
	}

	/**
	 * Notify all players' clients of gamerule change if progression is the change.
	 */
	private void gameRuleChanged(Boolean progressionEnforced, MinecraftServer server) {
		for (ServerPlayer serverPlayer : PlayerLookup.all(server)) {
			ServerPlayNetworking.send(serverPlayer, new EnforceProgressionStatusPacket(progressionEnforced));
		}
	}

	/**
	 * Check if the player is trying to break a block in a structure that's considered unbreakable for progression reasons
	 */
	private boolean preventLockedAreaBlockBreaking(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity) {
		if (!(level instanceof ServerLevel serverLevel))
			return true;
		return !isBlockProtectedFromBreaking(serverLevel, pos) || !isAreaProtected(serverLevel, player, pos);
	}

	/**
	 * Check if the player is trying to place a block in a structure that's considered inaccessible for progression reasons
	 */
	private @Nullable InteractionResult preventLockedAreaBlockPlacing(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
		if (!(level instanceof ServerLevel serverLevel))
			return null;

		if (isAreaProtected(serverLevel, player, blockPos)) {
			player.inventoryMenu.sendAllDataToRemote();
			return InteractionResult.PASS;
		}

		return null;
	}

	/**
	 * Stop the player from interacting with blocks that could produce treasure or open doors in a protected area
	 */
	private @Nullable InteractionResult preventLockedAreaBlockInteracting(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
		if (!level.isClientSide() && level instanceof ServerLevel serverLevel && isBlockProtectedFromInteraction(level, blockPos) && isAreaProtected(serverLevel, player, blockPos)) {
			return InteractionResult.PASS;
		}
		return null;
	}

	/**
	 * Return if the area at the coordinates is considered protected for that player.
	 * Currently, if we return true, we also send the area protection packet here.
	 */
	private static boolean isAreaProtected(ServerLevel level, Player player, BlockPos pos) {
		if (player.getAbilities().instabuild || player.isSpectator() ||
			!LandmarkUtil.isProgressionEnforced(level) || player instanceof FakePlayer) {
			return false;
		}

		Optional<StructureStart> struct = LandmarkUtil.locateNearestLandmarkStart(level, SectionPos.blockToSectionCoord(pos.getX()), SectionPos.blockToSectionCoord(pos.getZ()));
		if (struct.isPresent()) {
			StructureStart structureStart = struct.get();
			if (structureStart.getPieces().stream().anyMatch(structurePiece -> structurePiece.getBoundingBox().isInside(pos) && isPieceProtected(structurePiece)) && structureStart.getStructure() instanceof ProgressionStructure structureHints) {
				if (!structureHints.doesPlayerHaveRequiredAdvancements(player)/* && chunkGenerator.isBlockProtected(pos)*/) {
					// send protection packet
					List<BoundingBox> boxes = new ArrayList<>();
					structureStart.getPieces().forEach(piece -> {
						if (piece.getBoundingBox().isInside(pos))
							boxes.add(piece.getBoundingBox());
					});

					sendAreaProtectionPacket(level, pos, boxes);

					// send a hint monster?
					structureHints.trySpawnHintMonster(level, player, pos);

					return true;
				}
			}
		}
		return false;
	}

	private boolean preventLockedAreaEntityDamage(LivingEntity entity, DamageSource source, float amount) {
		// cancel attacks in protected areas
		return !(entity.level() instanceof ServerLevel serverLevel) || !(entity instanceof Enemy)
			|| !(source.getEntity() instanceof Player) || entity.is(TFEntityTypeTags.PROGRESSION_LOCK_VULNERABLE)
			|| !isAreaProtected(serverLevel, (Player) source.getEntity(), entity.blockPosition());
	}

	private void performProtectionAndPortalChecks(Player player) {
		if (!(player instanceof ServerPlayer serverPlayer))
			return;

		ServerLevel level = serverPlayer.level();

		// check for portal creation, at least if it's not disabled
		int portalCheckInterval = !TFCommon.config().getCheckPortalPlacement() ? 100 : 20;
		if (!TFCommon.config().getDisablePortalCreation() && serverPlayer.tickCount % portalCheckInterval == 0) {
			// skip non admin players when the option is on
			if (level.getServer().getProfilePermissions(serverPlayer.nameAndId()).level().isEqualOrHigherThan(TFCommon.config().getPortalCreationPermission())) {
				// reduce range to 4.0 if config is set to admins/owners only
				checkForPortalCreation(serverPlayer, level, TFCommon.config().getPortalCreationPermission().isEqualOrHigherThan(PermissionLevel.ADMINS)  ? 4.0F : 32.0F, portalCheckInterval);
			}
		}

		// check the player for being in a forbidden progression area, only every 20 ticks
		if (serverPlayer.tickCount % 20 == 0 && LandmarkUtil.isProgressionEnforced(level) && !serverPlayer.isCreative() && !serverPlayer.isSpectator()) {
			Enforcement.enforceBiomeProgression(serverPlayer, level);
		}

		// check and send nearby forbidden structures, every 100 ticks or so
		if (serverPlayer.tickCount % 100 == 0 && LandmarkUtil.isProgressionEnforced(level)) {
			if (serverPlayer.isCreative() || serverPlayer.isSpectator()) {
				sendAllClearPacket(serverPlayer);
			} else {
				checkForLockedStructuresSendPacket(serverPlayer, level);
			}
		}
	}

	@SuppressWarnings("UnusedReturnValue")
	private static boolean checkForLockedStructuresSendPacket(Player player, ServerLevel world) {
		ChunkPos chunkPlayer = player.chunkPosition();
		return LandmarkUtil.locateNearestLandmarkStart(world, chunkPlayer.x(), chunkPlayer.z()).map(structureStart -> {
			if (structureStart.getStructure() instanceof AdvancementLockedStructure advancementLockedStructure && !advancementLockedStructure.doesPlayerHaveRequiredAdvancements(player)) {
				List<Pair<BoundingBox, Boolean>> boundingBoxesData = structureStart.getPieces().stream()
					.map(piece -> Pair.of(isPieceProtected(piece) ? piece.getBoundingBox().inflatedBy(4) : piece.getBoundingBox(), isPieceProtected(piece)))
					.toList();

				sendStructureProtectionPacket(player, boundingBoxesData);
				return true;
			}

			sendAllClearPacket(player);
			return false;
		}).orElse(false);
	}

	private void checkForPortalCreation(ServerPlayer player, ServerLevel level, float rangeToCheck, int checkInterval) {
		if (level.dimension().identifier().equals(Identifier.parse(TFCommon.config().getOriginDimension()))
			|| TFDimension.isTwilightPortalDestination(level)
			|| TFCommon.config().getAllowPortalsInOtherDimensions()) {

			List<ItemEntity> itemList = level.getEntitiesOfClass(ItemEntity.class, player.getBoundingBox().inflate(rangeToCheck));
			ItemEntity qualified = null;

			for (ItemEntity entityItem : itemList) {
				if (entityItem.getItem().is(TFItemTags.PORTAL_ACTIVATOR) &&
					TFBlocks.TWILIGHT_PORTAL.value().canFormPortal(level.getBlockState(entityItem.blockPosition())) &&
					Objects.equals(entityItem.getOwner(), player)) {

					qualified = entityItem;
					break;
				}
			}

			if (qualified == null)
				return;

			if (!player.isCreative() && !player.isSpectator() && TFCommon.config().getPortalLockingAdvancement(player) != null) {
				AdvancementHolder requirement = PlayerHelper.getAdvancement(player, Objects.requireNonNull(TFCommon.config().getPortalLockingAdvancement(player)));
				if (requirement != null && !PlayerHelper.doesPlayerHaveRequiredAdvancement(player, requirement)) {
					player.sendOverlayMessage(TFPortalBlock.PORTAL_UNWORTHY);

					if (!TFPortalBlock.isPlayerNotifiedOfRequirement(player)) {
						// .doesPlayerHaveRequiredAdvancement null-checks already, so we can skip null-checking the `requirement`
						DisplayInfo info = requirement.value().display().orElse(null);
						ServerPlayNetworking.send(player, info == null ? new MissingAdvancementToastPacket(net.minecraft.network.chat.Component.translatable("twilightforest.ui.advancement.no_title"), new ItemStackTemplate(TFBlocks.TWILIGHT_PORTAL_MINIATURE_STRUCTURE.value().asItem())) : new MissingAdvancementToastPacket(info.title(), info.icon()));

						TFPortalBlock.playerNotifiedOfRequirement(player);
					}

					return; // Item qualifies, but the player doesn't
				}
			}

			if (TFBlocks.TWILIGHT_PORTAL.value().tryToCreatePortal(level, qualified.blockPosition(), qualified, player)) {
				TFAdvancements.MADE_TF_PORTAL.value().trigger(player);
			} else {
				CreatePortalItemEmitterPacket packet = new CreatePortalItemEmitterPacket(qualified.getId(), checkInterval);
				for (ServerPlayer serverPlayer : PlayerLookup.tracking(qualified))
					ServerPlayNetworking.send(serverPlayer, packet);
			}
		}
	}

	private static boolean isPieceProtected(StructurePiece piece) {
		return !(piece instanceof ProgressionPiece progressionPiece) || progressionPiece.isComponentProtected();
	}

	private static boolean isBlockProtectedFromInteraction(BlockGetter level, BlockPos pos) {
		return level.getBlockState(pos).is(TFBlockTags.STRUCTURE_BANNED_INTERACTIONS);
	}

	private static boolean isBlockProtectedFromBreaking(BlockGetter level, BlockPos pos) {
		return !level.getBlockState(pos).is(TFBlockTags.PROGRESSION_ALLOW_BREAKING);
	}

	private static void sendAreaProtectionPacket(ServerLevel level, BlockPos pos, List<BoundingBox> sbb) {
		int[] entityIds = new int[sbb.size()];
		for (int i = 0; i < entityIds.length; i++)
			entityIds[i] = level.getNextEntityId();
		AreaProtectionPacket packet = new AreaProtectionPacket(sbb, pos, entityIds);
		for (ServerPlayer serverPlayer : PlayerLookup.around(level, new Vec3i(pos.getX(), pos.getY(), pos.getZ()), 64.0D))
			ServerPlayNetworking.send(serverPlayer, packet);
	}

	private static void sendStructureProtectionPacket(Player player, List<Pair<BoundingBox, Boolean>> sbbData) {
		if (player instanceof ServerPlayer sp) {
			ServerPlayNetworking.send(sp, new StructureProtectionPacket(Optional.of(sbbData)));
		}
	}

	private static void sendAllClearPacket(Player player) {
		if (player instanceof ServerPlayer sp) {
			ServerPlayNetworking.send(sp, new StructureProtectionPacket(Optional.empty()));
		}
	}

	/**
	 * TFWeatherRenderer.progressionEnforced defaults to true on the client, so it's up to the server (via this listener) to notify true status when the player logs in
	 */
	private void syncProgressionGameRuleStatus(ServerPlayer player) {
        boolean progressionEnforced = player.level().getServer().getGameRules().get(TFGameRules.ENFORCED_PROGRESSION_RULE.value());
		ServerPlayNetworking.send(player, new EnforceProgressionStatusPacket(progressionEnforced));
	}
}
