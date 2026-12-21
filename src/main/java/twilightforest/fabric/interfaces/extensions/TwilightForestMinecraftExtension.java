package twilightforest.fabric.interfaces.extensions;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.block.BlockModelResolver;
import org.jspecify.annotations.Nullable;
import twilightforest.fabric.util.ExtensionUtil;

@Environment(EnvType.CLIENT)
public interface TwilightForestMinecraftExtension {

	default @Nullable BlockModelResolver twilightforest$getBlockModelResolver() {
		throw ExtensionUtil.createInjectionError(this.getClass(), TwilightForestMinecraftExtension.class);
	}
}
