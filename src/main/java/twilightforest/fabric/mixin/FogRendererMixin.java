package twilightforest.fabric.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import twilightforest.init.TFBiomes;
import twilightforest.init.TFDimension;

@Mixin(FogRenderer.class)
abstract class FogRendererMixin {

	@Unique
	private static float tf$spookyPercent = 0.0F;

	@ModifyArgs(
		method = "computeFogColor",
		at = @At(
			value = "INVOKE",
			target = "Lorg/joml/Vector4f;set(FFFF)Lorg/joml/Vector4f;"
		),
		allow = 1
	)
	private void tf$computeFogColor(
		Args args,
		@Local(argsOnly = true, name = "camera") Camera camera
	) {
		if (camera.entity() instanceof LocalPlayer player && player.level() instanceof ClientLevel client && client.dimension() == TFDimension.DIMENSION_KEY) {
			float[] colors = new float[]{args.get(0), args.get(1), args.get(2)};
			int spooky = 0x827391;
			float red = ((spooky >> 16) & 0xFF) / 255.0F;
			float green = ((spooky >> 8) & 0xFF) / 255.0F;
			float blue = ((spooky >> 0) & 0xFF) / 255.0F;

			if (client.getBiome(player.blockPosition()).is(TFBiomes.SPOOKY_FOREST)) {
				tf$spookyPercent += 0.005F;
			} else {
				tf$spookyPercent -= 0.005F;
			}
			tf$spookyPercent = Mth.clamp(tf$spookyPercent, 0F, 1F);

			args.set(0, Mth.clampedLerp(tf$spookyPercent, colors[0], red));
			args.set(1, Mth.clampedLerp(tf$spookyPercent, colors[1], green));
			args.set(2, Mth.clampedLerp(tf$spookyPercent, colors[2], blue));
		}
	}
}
