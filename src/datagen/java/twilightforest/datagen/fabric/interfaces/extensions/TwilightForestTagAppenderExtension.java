package twilightforest.datagen.fabric.interfaces.extensions;

import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;

import java.util.Arrays;
import java.util.Collection;

@SuppressWarnings("unchecked")
public interface TwilightForestTagAppenderExtension<T> {

	default TagAppender<T> twilightforest$add(ResourceKey<? extends T> element) {
		return self().add(castKey(element));
	}

	default TagAppender<T> twilightforest$add(ResourceKey<? extends T>... elements) {
		Arrays.stream(elements).forEach(key -> self().add(castKey(key)));
		return self();
	}

	default TagAppender<T> twilightforest$addAll(Collection<ResourceKey<? extends T>> elements) {
		elements.forEach(key -> self().add(castKey(key)));
		return self();
	}

	default TagAppender<T> twilightforest$addTags(TagKey<T>... tags) {
		Arrays.stream(tags).forEach(tag -> self().addTag(tag));
		return self();
	}

	private ResourceKey<T> castKey(ResourceKey<? extends T> element) {
		return (ResourceKey<T>) element;
	}

	private TagAppender<T> self() {
		return (TagAppender<T>) this;
	}
}
