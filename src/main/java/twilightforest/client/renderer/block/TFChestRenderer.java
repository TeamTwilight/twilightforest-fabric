package twilightforest.client.renderer.block;

import com.google.common.collect.ImmutableMap;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.properties.ChestType;
import twilightforest.TFCommon;
import twilightforest.init.TFBlocks;

import java.util.EnumMap;
import java.util.Map;

public class TFChestRenderer<T extends ChestBlockEntity> extends ChestRenderer<T> {
	public static final RenderStateDataKey<SpriteId> CUSTOM_CHEST_SPRITE_KEY = RenderStateDataKey.create(() -> "custom_chest_sprite");
	public static final Map<Block, EnumMap<ChestType, SpriteId>> MATERIALS;

	static {
		ImmutableMap.Builder<Block, EnumMap<ChestType, SpriteId>> builder = ImmutableMap.builder();

		builder.put(TFBlocks.TWILIGHT_OAK_CHEST.value(), chestMaterial("twilight_oak", "normal"));
		builder.put(TFBlocks.CANOPY_CHEST.value(), chestMaterial("canopy", "normal"));
		builder.put(TFBlocks.MANGROVE_CHEST.value(), chestMaterial("mangrove", "normal"));
		builder.put(TFBlocks.DARK_CHEST.value(), chestMaterial("darkwood", "normal"));
		builder.put(TFBlocks.TIME_CHEST.value(), chestMaterial("time", "normal"));
		builder.put(TFBlocks.TRANSFORMATION_CHEST.value(), chestMaterial("transformation", "normal"));
		builder.put(TFBlocks.MINING_CHEST.value(), chestMaterial("mining", "normal"));
		builder.put(TFBlocks.SORTING_CHEST.value(), chestMaterial("sorting", "normal"));

		builder.put(TFBlocks.TWILIGHT_OAK_TRAPPED_CHEST.value(), chestMaterial("twilight_oak", "trapped"));
		builder.put(TFBlocks.CANOPY_TRAPPED_CHEST.value(), chestMaterial("canopy", "trapped"));
		builder.put(TFBlocks.MANGROVE_TRAPPED_CHEST.value(), chestMaterial("mangrove", "trapped"));
		builder.put(TFBlocks.DARK_TRAPPED_CHEST.value(), chestMaterial("darkwood", "trapped"));
		builder.put(TFBlocks.TIME_TRAPPED_CHEST.value(), chestMaterial("time", "trapped"));
		builder.put(TFBlocks.TRANSFORMATION_TRAPPED_CHEST.value(), chestMaterial("transformation", "trapped"));
		builder.put(TFBlocks.MINING_TRAPPED_CHEST.value(), chestMaterial("mining", "trapped"));
		builder.put(TFBlocks.SORTING_TRAPPED_CHEST.value(), chestMaterial("sorting", "trapped"));

		MATERIALS = builder.build();
	}

	public TFChestRenderer(BlockEntityRendererProvider.Context context) {
		super(context);
	}

	private static EnumMap<ChestType, SpriteId> chestMaterial(String type, String suffix) {
		EnumMap<ChestType, SpriteId> map = new EnumMap<>(ChestType.class);
		map.put(ChestType.SINGLE, Sheets.CHEST_MAPPER.apply(TFCommon.prefix(type + "/" + suffix)));
		map.put(ChestType.LEFT, Sheets.CHEST_MAPPER.apply(TFCommon.prefix(type + "/" + suffix + "_left")));
		map.put(ChestType.RIGHT, Sheets.CHEST_MAPPER.apply(TFCommon.prefix(type + "/" + suffix + "_right")));
		return map;
	}
}
