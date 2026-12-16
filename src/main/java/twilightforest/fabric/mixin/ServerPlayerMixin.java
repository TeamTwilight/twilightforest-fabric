package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.jspecify.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.util.PartEntity;
import twilightforest.init.TFDataComponents;
import twilightforest.init.custom.TravellersModifiersManager;

@Mixin(ServerPlayer.class)
abstract class ServerPlayerMixin {

	@Shadow
	private @Nullable Entity camera;

	@Shadow
	public abstract ServerLevel level();

	@Inject(
		method = "setCamera(Lnet/minecraft/world/entity/Entity;)V",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/server/level/ServerPlayer;camera:Lnet/minecraft/world/entity/Entity;",
			opcode = Opcodes.PUTFIELD,
			ordinal = 0
		),
		allow = 1
	)
	private void tf$setCamera(
		Entity newCamera,
		CallbackInfo ci
	) {
		while (this.camera instanceof PartEntity<?> partEntity)
			this.camera = partEntity.getParent();
	}

	@ModifyExpressionValue(
		method = "synchronizeSpecialItemUpdates(Lnet/minecraft/world/item/ItemStack;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/item/MapItem;getSavedData(Lnet/minecraft/world/level/saveddata/maps/MapId;Lnet/minecraft/world/level/Level;)Lnet/minecraft/world/level/saveddata/maps/MapItemSavedData;"
		),
		allow = 1
	)
	private @Nullable MapItemSavedData tf$synchronizeSpecialItemUpdates(
		MapItemSavedData original,
		@Local(argsOnly = true, name = "itemStack") ItemStack itemStack
	) {
		return MapItem.getSavedData(itemStack, this.level());
	}

	@ModifyArg(
		method = {
			"checkMovementStatistics(DDD)V",
			"jumpFromGround()V"
		},
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerPlayer;causeFoodExhaustion(F)V"
		),
		allow = 8
	)
	private float tf$checkMovementStatistics$jumpFromGround(float amount) {
		ServerPlayer self = (ServerPlayer) (Object) this;
		ItemStack chestStack = self.getItemBySlot(EquipmentSlot.CHEST);
		Float divisor = chestStack.get(TFDataComponents.EFFICIENT_EATER.value());
		if (!TravellersModifiersManager.isModifierActive(self, chestStack, TravellersModifiersManager.EFFICIENT_EATER_MODIFIER) || divisor == null)
			return amount;
		return amount * (1 / divisor);
	}
}
