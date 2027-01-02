package twilightforest.fabric.asm.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.data.BlockLootTables;
import twilightforest.fabric.registry.LazyHolder;
import twilightforest.init.TFBlocks;

import java.util.Iterator;

@Mixin(BlockLootSubProvider.class)
abstract class BlockLootSubProviderMixin {

	@WrapOperation(
		method = "generate(Lnet/minecraft/core/HolderLookup$Provider;Ljava/util/function/BiConsumer;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/core/DefaultedRegistry;iterator()Ljava/util/Iterator;"
		)
	)
	private Iterator<Block> tf$generate(
		DefaultedRegistry<Block> instance,
		Operation<Iterator<Block>> original
	) {
		return ((BlockLootSubProvider) (Object) this) instanceof BlockLootTables
			? TFBlocks.BLOCKS.getEntries().stream().<Block>map(LazyHolder::value).iterator()
			: original.call(instance);
	}
}
