package twilightforest.fabric.injections;

import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.tags.TagKey;

import java.util.Arrays;

@SuppressWarnings("unchecked")
public interface TFIntrinsicTagAppender<T> {

	default IntrinsicHolderTagsProvider.IntrinsicTagAppender<T> twilightforest$addTags(TagKey<T>... tags) {
		Arrays.stream(tags).forEach(tag -> self().addTag(tag));
		return self();
	}

	private IntrinsicHolderTagsProvider.IntrinsicTagAppender<T> self() {
		return (IntrinsicHolderTagsProvider.IntrinsicTagAppender<T>) this;
	}
}
