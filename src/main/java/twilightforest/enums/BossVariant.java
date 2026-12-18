package twilightforest.enums;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jspecify.annotations.Nullable;
import twilightforest.block.entity.spawner.BossSpawnerBlockEntity;
import twilightforest.init.TFBlockEntities;

import java.util.Locale;
import java.util.function.Supplier;

public enum BossVariant implements StringRepresentable {

	NAGA(TrophyType.GOLD, () -> TFBlockEntities.NAGA_SPAWNER.value()),
	LICH(TrophyType.GOLD, () -> TFBlockEntities.LICH_SPAWNER.value()),
	HYDRA(TrophyType.GOLD, () -> TFBlockEntities.HYDRA_SPAWNER.value()),
	UR_GHAST(TrophyType.GOLD, () -> TFBlockEntities.UR_GHAST_SPAWNER.value()),
	KNIGHT_PHANTOM(TrophyType.IRON, () -> TFBlockEntities.KNIGHT_PHANTOM_SPAWNER.value()),
	SNOW_QUEEN(TrophyType.GOLD, () -> TFBlockEntities.SNOW_QUEEN_SPAWNER.value()),
	MINOSHROOM(TrophyType.IRON, () -> TFBlockEntities.MINOSHROOM_SPAWNER.value()),
	ALPHA_YETI(TrophyType.IRON, () -> TFBlockEntities.ALPHA_YETI_SPAWNER.value()),
	QUEST_RAM(TrophyType.IRONWOOD, null),
	FINAL_BOSS(TrophyType.GOLD, () -> TFBlockEntities.FINAL_BOSS_SPAWNER.value());

	public static final EnumCodec<BossVariant> CODEC = StringRepresentable.fromEnum(BossVariant::values);
	private final TrophyType trophyType;
	private final @Nullable Supplier<BlockEntityType<? extends BossSpawnerBlockEntity<?>>> blockEntityType;

	BossVariant(TrophyType trophyType, @Nullable Supplier<BlockEntityType<? extends BossSpawnerBlockEntity<?>>> blockEntityType) {
		this.trophyType = trophyType;
		this.blockEntityType = blockEntityType;
	}

	@Override
	public String getSerializedName() {
		return name().toLowerCase(Locale.ROOT);
	}

	public TrophyType getTrophyType() {
		return this.trophyType;
	}

	public @Nullable BlockEntityType<? extends BossSpawnerBlockEntity<?>> getType() {
		return blockEntityType != null ? blockEntityType.get() : null;
	}

	public enum TrophyType {
		GOLD("trophy"),
		IRON("trophy_minor"),
		IRONWOOD("trophy_quest");

		private final String modelName;

		TrophyType(String modelName) {
			this.modelName = modelName;
		}

		public String getModelName() {
			return this.modelName;
		}
	}
}
