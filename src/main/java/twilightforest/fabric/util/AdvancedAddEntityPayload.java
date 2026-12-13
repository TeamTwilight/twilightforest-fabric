package twilightforest.fabric.util;

import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.Entity;
import twilightforest.TFCommon;
import twilightforest.fabric.interfaces.EntityWithComplexSpawn;
import twilightforest.fabric.interfaces.PayloadContext;

public record AdvancedAddEntityPayload(int entityId, byte[] customPayload) implements CustomPacketPayload {

	public static final Type<AdvancedAddEntityPayload> TYPE = new Type<>(TFCommon.prefix("advanced_add_entity"));

	public static final StreamCodec<FriendlyByteBuf, AdvancedAddEntityPayload> STREAM_CODEC = StreamCodec.composite(
		ByteBufCodecs.VAR_INT,
		AdvancedAddEntityPayload::entityId,
		new StreamCodec<>() {
			public byte[] decode(FriendlyByteBuf buf) {
				return buf.readByteArray();
			}

			public void encode(FriendlyByteBuf buf, byte[] data) {
				buf.writeByteArray(data);
			}
		},
		AdvancedAddEntityPayload::customPayload,
		AdvancedAddEntityPayload::new
	);

	public AdvancedAddEntityPayload(Entity e) {
		this(e.getId(), writeCustomData(e));
	}

	public static void handle(AdvancedAddEntityPayload advancedAddEntityPayload, PayloadContext context) {
		try {
			Entity entity = context.player().level().getEntity(advancedAddEntityPayload.entityId());
			if (entity instanceof EntityWithComplexSpawn entityAdditionalSpawnData) {
				final RegistryFriendlyByteBuf buf = new RegistryFriendlyByteBuf(Unpooled.wrappedBuffer(advancedAddEntityPayload.customPayload()), entity.registryAccess());
				try {
					entityAdditionalSpawnData.readSpawnData(buf);
				} finally {
					buf.release();
				}
			}
		} catch (Throwable t) {
			TFCommon.LOGGER.error("Failed to handle advanced add entity from server.", t);
			context.sender().disconnect(Component.literal(t.toString()));
		}
	}

	private static byte[] writeCustomData(final Entity entity) {
		if (!(entity instanceof EntityWithComplexSpawn additionalSpawnData))
			return new byte[0];
		final RegistryFriendlyByteBuf buf = new RegistryFriendlyByteBuf(Unpooled.buffer(), entity.registryAccess());
		try {
			additionalSpawnData.writeSpawnData(buf);
			buf.readerIndex(0);
			final byte[] data = new byte[buf.readableBytes()];
			buf.readBytes(data);
			return data;
		} finally {
			buf.release();
		}
	}

	@Override
	public Type<AdvancedAddEntityPayload> type() {
		return TYPE;
	}
}
