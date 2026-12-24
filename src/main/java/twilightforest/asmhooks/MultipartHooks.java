package twilightforest.asmhooks;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jspecify.annotations.Nullable;
import tamaized.beanification.Autowired;
import twilightforest.fabric.util.PartEntity;
import twilightforest.util.multiparts.MultipartEntityUtil;

import java.util.List;
import java.util.function.Predicate;

public final class MultipartHooks {

	@Autowired
	private static MultipartEntityUtil multipartEntityUtil;

	public static Entity sendDirtyEntityData(Entity entity) {
		return multipartEntityUtil.sendDirtyMultipartEntityData(entity);
	}

	public static List<Entity> getMultipartEntities(List<Entity> o, Level level, @Nullable Entity except, AABB bb, Predicate<? super Entity> selector) {
		for (PartEntity<?> partEntity : level.twilightforest$parts())
			if (partEntity != except && partEntity.getParent() != except && selector.test(partEntity) && bb.intersects(partEntity.getBoundingBox()))
				o.add(partEntity);
		return o;
	}

	public static <T extends Entity> void getMultipartEntitiesWithTypeTest(Level level, EntityTypeTest<Entity, T> type, AABB bb, Predicate<? super T> selector, List<? super T> output, int maxResults) {
		for (PartEntity<?> p : level.twilightforest$parts()) {
			T t = type.tryCast(p);
			if (t != null && t.getBoundingBox().intersects(bb) && selector.test(t)) {
				output.add(t);
				if (output.size() >= maxResults)
					break;
			}
		}
	}

	public static <T extends Entity> void hasMultipartEntities(Level level, EntityTypeTest<Entity, T> type, AABB bb, Predicate<? super T> selector, MutableBoolean hasEntities) {
		for (PartEntity<?> partEntity : level.twilightforest$parts()) {
			T t = type.tryCast(partEntity);
			if (t != null && t.getBoundingBox().intersects(bb) && selector.test(t)) {
				hasEntities.setTrue();
				break;
			}
		}
	}
}
