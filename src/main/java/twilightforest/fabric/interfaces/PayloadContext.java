package twilightforest.fabric.interfaces;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.world.entity.player.Player;

public interface PayloadContext {

	Player player();

	void enqueueWork(Runnable runnable);

	Flow flow();

	PacketSender sender();

	enum Flow {
		CLIENTBOUND,
		SERVERBOUND;

		public boolean isClientbound() {
			return this == CLIENTBOUND;
		}

		public boolean isServerbound() {
			return this == SERVERBOUND;
		}
	}

	@Environment(EnvType.CLIENT)
	static PayloadContext ofClient(ClientPlayNetworking.Context context) {
		return new PayloadContext() {

			@Override
			public Player player() {
				return context.player();
			}

			@Override
			public void enqueueWork(Runnable runnable) {
				if (context.client().isSameThread())
					runnable.run();
				else
					context.client().execute(runnable);
			}

			@Override
			public Flow flow() {
				return Flow.CLIENTBOUND;
			}

			@Override
			public PacketSender sender() {
				return context.responseSender();
			}
		};
	}

	static PayloadContext ofServer(ServerPlayNetworking.Context context) {
		return new PayloadContext() {

			@Override
			public Player player() {
				return context.player();
			}

			@Override
			public void enqueueWork(Runnable runnable) {
				if (context.server().isSameThread())
					runnable.run();
				else
					context.server().execute(runnable);
			}

			@Override
			public Flow flow() {
				return Flow.SERVERBOUND;
			}

			@Override
			public PacketSender sender() {
				return context.responseSender();
			}
		};
	}
}
