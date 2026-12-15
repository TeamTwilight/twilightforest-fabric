package twilightforest.fabric.mixin.enums;

import net.minecraft.ChatFormatting;
import net.minecraft.world.item.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Rarity.class)
enum RarityMixin {
	TWILIGHTFOREST_TWILIGHT(4, "twilightforest:twilight", ChatFormatting.DARK_GREEN);

	@Shadow
	RarityMixin(int id, String name, ChatFormatting color) {
	}
}
