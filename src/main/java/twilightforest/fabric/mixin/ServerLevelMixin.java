package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.WritableLevelData;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.asmhooks.EntityHooks;
import twilightforest.fabric.TFCommonHooks;
import twilightforest.fabric.interfaces.extensions.TwilightForestServerLevelExtension;
import twilightforest.fabric.util.PartEntity;

import java.util.Collection;
import java.util.function.Consumer;

@Mixin(ServerLevel.class)
abstract class ServerLevelMixin extends Level implements TwilightForestServerLevelExtension {
	protected ServerLevelMixin(WritableLevelData levelData, ResourceKey<Level> dimension, RegistryAccess registryAccess, Holder<DimensionType> dimensionTypeRegistration, boolean isClientSide, boolean isDebug, long biomeZoomSeed, int maxChainedNeighborUpdates) {
		super(levelData, dimension, registryAccess, dimensionTypeRegistration, isClientSide, isDebug, biomeZoomSeed, maxChainedNeighborUpdates);
	}

	@Unique
	private final Int2ObjectMap<PartEntity<?>> tf$multipartParts = new Int2ObjectOpenHashMap<>();

	@Override
	public Collection<? extends PartEntity<?>> twilightforest$parts() {
		return tf$multipartParts.values();
	}

	@Override
	public void twilightforest$addServerMultipart(PartEntity<?> partEntity) {
		tf$multipartParts.put(partEntity.getId(), partEntity);
	}

	@Override
	public void twilightforest$removeServerMultipart(int id) {
		tf$multipartParts.remove(id);
	}

	@ModifyExpressionValue(
		method = "getEntityOrPart(I)Lnet/minecraft/world/entity/Entity;",
		at = @At(
			value = "INVOKE",
			target = "Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;get(I)Ljava/lang/Object;")
	)
	private Object tf$getEntityOrPart(
		@Nullable Object original,
		@Local(argsOnly = true, name = "id") int id
	) {
		return original != null ? original : tf$multipartParts.get(id);
	}

	@WrapWithCondition(
		method = "lambda$tick$0",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;guardEntityTick(Ljava/util/function/Consumer;Lnet/minecraft/world/entity/Entity;)V"
		)
	)
	private <T extends Entity> boolean tf$tick(
		ServerLevel instance,
		Consumer<T> consumer,
		Entity entity
	) {
		return !entity.isRemoved() && !(entity instanceof PartEntity<?>);
	}

	@WrapOperation(
		method = "tickNonPassenger(Lnet/minecraft/world/entity/Entity;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/Entity;tick()V"
		)
	)
	private void tf$tickNonPassenger(
		Entity instance,
		Operation<Void> original
	) {
		original.call(instance);
		TFCommonHooks.updateShields(instance);
		EntityHooks.preventHostileMountCrouching(instance);
		TFCommonHooks.updateOtherModifiers(instance);
	}
}
