package twilightforest.fabric.injections;

import net.minecraft.core.Holder;

public interface TFHolderExtension<T> {

	default Holder<T> twilightforest$getDelegate() {
		return self();
	}

	private Holder<T> self() {
		return (Holder<T>) this;
	}
}
