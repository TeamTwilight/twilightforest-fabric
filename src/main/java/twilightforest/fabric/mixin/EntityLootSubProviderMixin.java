package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.TFCommon;
import twilightforest.datagen.data.reloadable.loot.TFEntityLoot;

import java.util.stream.Stream;

@Mixin(EntityLootSubProvider.class)
abstract class EntityLootSubProviderMixin {

	@WrapOperation(
		method = "run()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/data/loot/LootTableSubProvider$Context;listContextElements(Lnet/minecraft/resources/ResourceKey;)Ljava/util/stream/Stream;"
		),
		allow = 1
	)
	private Stream<Holder.Reference<EntityType<?>>> tf$run(
		LootTableSubProvider.Context instance,
		ResourceKey<EntityType<?>> resourceKey,
		Operation<Stream<Holder.Reference<EntityType<?>>>> original
	) {
		Stream<Holder.Reference<EntityType<?>>> stream = original.call(instance, resourceKey);
		EntityLootSubProvider self = (EntityLootSubProvider) (Object) this;
		if (self instanceof TFEntityLoot)
			return stream.filter(e -> e.key().identifier().getNamespace().equals(TFCommon.ID));
		return stream;
	}
}
