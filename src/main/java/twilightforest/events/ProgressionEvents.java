package twilightforest.events;

import net.fabricmc.fabric.api.entity.FakePlayer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.player.BlockEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleEvents;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Vec3i;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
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
import twilightforest.init.TFGameRules;
import twilightforest.network.AreaProtectionPacket;
import twilightforest.network.EnforceProgressionStatusPacket;
import twilightforest.tags.TFBlockTags;
import twilightforest.tags.TFEntityTypeTags;
import twilightforest.util.landmarks.LandmarkUtil;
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
		UseBlockCallback.EVENT.register(this::preventLockedAreaBlockPlacing);
		BlockEvents.USE_ITEM_ON.register(this::preventLockedAreaBlockInteracting);
		ServerLivingEntityEvents.ALLOW_DAMAGE.register(this::preventLockedAreaEntityDamage);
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
	private InteractionResult preventLockedAreaBlockPlacing(Player player, Level level, InteractionHand hand, BlockHitResult hitResult) {
		if (player.isSpectator() || !(level instanceof ServerLevel serverLevel))
			return InteractionResult.PASS;

		if (isAreaProtected(serverLevel, player, hitResult.getBlockPos())) {
			player.inventoryMenu.sendAllDataToRemote();
			return InteractionResult.FAIL;
		}

		return InteractionResult.PASS;
	}

	/**
	 * Stop the player from interacting with blocks that could produce treasure or open doors in a protected area
	 */
	private @Nullable InteractionResult preventLockedAreaBlockInteracting(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
		if (!level.isClientSide() && level instanceof ServerLevel serverLevel && isBlockProtectedFromInteraction(level, blockPos) && isAreaProtected(serverLevel, player, blockPos)) {
			return InteractionResult.FAIL;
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


	public static boolean isPieceProtected(StructurePiece piece) {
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

	/**
	 * TFWeatherRenderer.progressionEnforced defaults to true on the client, so it's up to the server (via this listener) to notify true status when the player logs in
	 */
	private void syncProgressionGameRuleStatus(ServerPlayer player) {
        boolean progressionEnforced = player.level().getServer().getGameRules().get(TFGameRules.ENFORCED_PROGRESSION_RULE.value());
		ServerPlayNetworking.send(player, new EnforceProgressionStatusPacket(progressionEnforced));
	}
}
