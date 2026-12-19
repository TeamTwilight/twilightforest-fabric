package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.TFCommon;
import twilightforest.datagen.data.reloadable.loot.TFBlockLoot;

import java.util.Iterator;

@Mixin(BlockLootSubProvider.class)
abstract class BlockLootSubProviderMixin {

	@WrapOperation(
		method = "run()V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/DefaultedRegistry;iterator()Ljava/util/Iterator;"
		),
		allow = 1
	)
	private Iterator<Block> tf$run(
		DefaultedRegistry<Block> instance,
		Operation<Iterator<Block>> original
	) {
		BlockLootSubProvider self = (BlockLootSubProvider)(Object) this;
		if (self instanceof TFBlockLoot) {
			return BuiltInRegistries.BLOCK
				.stream()
				.filter(b -> BuiltInRegistries.BLOCK.getKey(b).getNamespace().equals(TFCommon.ID))
				.iterator();
		}
		return original.call(instance);
	}
}
