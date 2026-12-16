package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.jspecify.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tamaized.beanification.Autowired;
import twilightforest.util.multiparts.MultipartEntityUtil;

import java.util.function.Consumer;

@Mixin(ServerEntity.class)
abstract class ServerEntityMixin {

	@Unique
	@Autowired
	private static MultipartEntityUtil tf$multipartEntityUtil;

	@Shadow
	@Final
	private ServerLevel level;

	@Shadow
	@Final
	private Entity entity;

	@ModifyExpressionValue(
		method = "sendChanges()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/MapItem;getSavedData(Lnet/minecraft/world/level/saveddata/maps/MapId;Lnet/minecraft/world/level/Level;)Lnet/minecraft/world/level/saveddata/maps/MapItemSavedData;"
		),
		allow = 1
	)
	private @Nullable MapItemSavedData tf$sendChanges(
		MapItemSavedData original,
		@Local(name = "itemStack") ItemStack itemStack
	) {
		return MapItem.getSavedData(itemStack, this.level);
	}

	@Inject(
		method = "sendPairingData(Lnet/minecraft/server/level/ServerPlayer;Ljava/util/function/Consumer;)V",
		at = @At(
			value = "INVOKE",
			target = "Ljava/util/function/Consumer;accept(Ljava/lang/Object;)V",
			shift = At.Shift.AFTER,
			ordinal = 0
		),
		allow = 1
	)
	private void tf$sendPairingData(
		ServerPlayer player,
		Consumer<Packet<? super ClientGamePacketListener>> broadcast,
		CallbackInfo ci
	) {
		this.entity.twilightforest$sendPairingData(player, payload -> broadcast.accept(new ClientboundCustomPayloadPacket(payload)));
	}

	@ModifyExpressionValue(
		method = "sendDirtyEntityData()V",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/server/level/ServerEntity;entity:Lnet/minecraft/world/entity/Entity;",
			opcode = Opcodes.GETFIELD,
			ordinal = 0
		),
		allow = 1
	)
	private Entity tf$sendDirtyEntityData(Entity original) {
		return tf$multipartEntityUtil.sendDirtyMultipartEntityData(entity);
	}
}
