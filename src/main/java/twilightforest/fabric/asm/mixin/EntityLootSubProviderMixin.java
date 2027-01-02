package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.data.EntityLootTables;
import twilightforest.fabric.registry.LazyHolder;
import twilightforest.init.TFEntities;

import java.util.stream.Stream;

@Mixin(EntityLootSubProvider.class)
abstract class EntityLootSubProviderMixin {

	@WrapOperation(
		method = "generate(Lnet/minecraft/core/HolderLookup$Provider;Ljava/util/function/BiConsumer;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/DefaultedRegistry;holders()Ljava/util/stream/Stream;"
		)
	)
	private Stream<?> tf$generate(
		DefaultedRegistry<?> instance,
		Operation<Stream<?>> original
	) {
		return ((EntityLootSubProvider) (Object) this) instanceof EntityLootTables
			? TFEntities.ENTITIES.getEntries().stream().map(LazyHolder::value).map(EntityType::builtInRegistryHolder)
			: original.call(instance);
	}
}
