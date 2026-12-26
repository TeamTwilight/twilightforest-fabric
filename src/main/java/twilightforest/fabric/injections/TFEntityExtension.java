package twilightforest.fabric.injections;

import org.jetbrains.annotations.Nullable;
import twilightforest.fabric.common.PartEntity;

public interface TFEntityExtension {

	default boolean twilightforest$isMultipartEntity() {
		return false;
	}

	default PartEntity<?> @Nullable [] twilightforest$getParts() {
		return null;
	}
}
