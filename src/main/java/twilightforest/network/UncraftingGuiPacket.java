package twilightforest.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.inventory.AbstractContainerMenu;
import twilightforest.TFCommon;
import twilightforest.config.ConfigProxy;
import twilightforest.fabric.interfaces.PayloadContext;
import twilightforest.inventory.UncraftingMenu;

public record UncraftingGuiPacket(int operationType) implements CustomPacketPayload {

	public static final Type<UncraftingGuiPacket> TYPE = new Type<>(TFCommon.prefix("switch_uncrafting_operation"));
	public static final StreamCodec<RegistryFriendlyByteBuf, UncraftingGuiPacket> STREAM_CODEC = CustomPacketPayload.codec(UncraftingGuiPacket::write, UncraftingGuiPacket::new);

	public UncraftingGuiPacket(FriendlyByteBuf buf) {
		this(buf.readInt());
	}

	public void write(FriendlyByteBuf buf) {
		buf.writeInt(this.operationType());
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static void handle(UncraftingGuiPacket message, PayloadContext ctx) {
		if (ctx.flow().isServerbound()) {
			ctx.enqueueWork(() -> {
				AbstractContainerMenu container = ctx.player().containerMenu;

				if (container instanceof UncraftingMenu uncrafting) {
					switch (message.operationType()) {
						case 0 -> uncrafting.unrecipeInCycle++;
						case 1 -> uncrafting.unrecipeInCycle--;
						case 2 -> {
							if (!ConfigProxy.CONFIG.getDisableIngredientSwitching()) {
								uncrafting.ingredientsInCycle++;
							}
						}
						case 3 -> {
							if (!ConfigProxy.CONFIG.getDisableIngredientSwitching()) {
								uncrafting.ingredientsInCycle--;
							}
						}
						case 4 -> uncrafting.recipeInCycle++;
						case 5 -> uncrafting.recipeInCycle--;
					}

					if (message.operationType() < 4)
						uncrafting.slotsChanged(uncrafting.tinkerInput);

					if (message.operationType() >= 4)
						uncrafting.slotsChanged(uncrafting.getCraftSlots());
				}
			});
		}
	}
}
