package twilightforest.fabric.interfaces.extensions;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;

public interface TwilightForestBlockEntityRendererExtension<T extends BlockEntity> {

	default AABB twilightforest$getRenderBoundingBox(T blockEntity) {
		return new AABB(blockEntity.getBlockPos());
	}
}
