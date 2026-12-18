package twilightforest.fabric.mixin;

import net.minecraft.world.level.biome.BiomeSpecialEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import twilightforest.fabric.util.BeanAccess;
import twilightforest.world.components.BiomeColorAlgorithms;

@Mixin(BiomeSpecialEffects.GrassColorModifier.class)
enum BiomeSpecialEffects$GrassColorModifierMixin {
	TWILIGHTFOREST_ENCHANTED_FOREST("twilightforest:enchanted_forest") {
		@Override
		public int modifyColor(double x, double z, int baseColor) {
			return BeanAccess.biomeColorAlgorithms.enchanted(baseColor, (int) x, (int) z);
		}
	},
	TWILIGHTFOREST_SWAMP("twilightforest:swamp") {
		@Override
		public int modifyColor(double x, double z, int baseColor) {
			return BeanAccess.biomeColorAlgorithms.swamp(BiomeColorAlgorithms.Type.Grass);
		}
	},
	TWILIGHTFOREST_DARK_FOREST("twilightforest:dark_forest") {
		@Override
		public int modifyColor(double x, double z, int baseColor) {
			return BeanAccess.biomeColorAlgorithms.darkForest(BiomeColorAlgorithms.Type.Grass);
		}
	},
	TWILIGHTFOREST_DARK_FOREST_CENTER("twilightforest:dark_forest_center") {
		@Override
		public int modifyColor(double x, double z, int baseColor) {
			return BeanAccess.biomeColorAlgorithms.darkForestCenterGrass(x, z);
		}
	},
	TWILIGHTFOREST_SPOOKY_FOREST("twilightforest:spooky_forest") {
		@Override
		public int modifyColor(double x, double z, int baseColor) {
			return BeanAccess.biomeColorAlgorithms.spookyGrass(x, z);
		}
	};

	@Shadow
	public abstract int modifyColor(double x, double z, int baseColor);

	@Shadow
	BiomeSpecialEffects$GrassColorModifierMixin(String name) {
	}
}
