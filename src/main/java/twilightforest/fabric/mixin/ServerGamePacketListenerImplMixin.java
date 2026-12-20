package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.block.KeepsakeCasketBlock;
import twilightforest.init.TFBlocks;
import twilightforest.init.TFDataComponents;

@Mixin(ServerGamePacketListenerImpl.class)
abstract class ServerGamePacketListenerImplMixin {

	@Shadow
	public ServerPlayer player;

	@ModifyExpressionValue(
		method = "handlePickItemFromBlock(Lnet/minecraft/network/protocol/game/ServerboundPickItemFromBlockPacket;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;getCloneItemStack(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Z)Lnet/minecraft/world/item/ItemStack;"
		)
	)
	private ItemStack tf$handlePickItemFromBlock(
		ItemStack original,
		@Local(name = "blockState") BlockState blockState
	) {
		if (blockState.is(TFBlocks.KEEPSAKE_CASKET) && blockState.getValue(KeepsakeCasketBlock.BREAKAGE) > 0) {
			ItemStack itemstack = new ItemStack(blockState.getBlock());
			itemstack.applyComponents(DataComponentPatch.builder().set(TFDataComponents.CASKET_DAMAGE.value(), blockState.getValue(KeepsakeCasketBlock.BREAKAGE)).build());
			return itemstack;
		}
		return original;
	}
}
