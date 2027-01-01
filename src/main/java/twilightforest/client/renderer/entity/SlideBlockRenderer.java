package twilightforest.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import twilightforest.entity.SlideBlock;

public class SlideBlockRenderer extends EntityRenderer<SlideBlock> {

	public SlideBlockRenderer(EntityRendererProvider.Context manager) {
		super(manager);
		this.shadowRadius = 0.0f;
	}

	// [VanillaCopy] RenderFallingBlock, with spin
	@Override
	public void render(SlideBlock entity, float yaw, float partialTicks, PoseStack stack, MultiBufferSource buffer, int light) {
		BlockState blockstate = entity.getBlockState();
		if (blockstate.getRenderShape() == RenderShape.MODEL) {
			Level world = entity.level();
			if (blockstate != world.getBlockState(entity.blockPosition()) && blockstate.getRenderShape() != RenderShape.INVISIBLE) {
				stack.pushPose();
				BlockPos blockpos = BlockPos.containing(entity.getX(), entity.getBoundingBox().maxY, entity.getZ());
				// spin
				if (blockstate.getProperties().contains(RotatedPillarBlock.AXIS)) {
					Direction.Axis axis = blockstate.getValue(RotatedPillarBlock.AXIS);
					float angle = (entity.tickCount + partialTicks) * 60F;
					stack.translate(0.0D, 0.5D, 0.0D);
					if (axis == Direction.Axis.Y) {
						stack.mulPose(Axis.YP.rotationDegrees(angle));
					} else if (axis == Direction.Axis.X) {
						stack.mulPose(Axis.XP.rotationDegrees(angle));
					} else if (axis == Direction.Axis.Z) {
						stack.mulPose(Axis.ZP.rotationDegrees(angle));
					}
					stack.translate(-0.5D, -0.5D, -0.5D);
				}
				BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();
				dispatcher.getModelRenderer().tesselateBlock(world, dispatcher.getBlockModel(blockstate), blockstate, blockpos, stack, buffer.getBuffer(ItemBlockRenderTypes.getMovingBlockRenderType(blockstate)), false, RandomSource.create(), blockstate.getSeed(entity.blockPosition()), OverlayTexture.NO_OVERLAY);
				stack.popPose();
				super.render(entity, yaw, partialTicks, stack, buffer, light);
			}
		}
	}

	@Override
	public ResourceLocation getTextureLocation(SlideBlock entity) {
		return InventoryMenu.BLOCK_ATLAS;
	}
}
