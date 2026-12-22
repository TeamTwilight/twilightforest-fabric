package twilightforest.asmhooks;

import net.minecraft.world.entity.Entity;
import tamaized.beanification.Autowired;
import twilightforest.util.multiparts.MultipartEntityUtil;

public final class MultipartHooks {

	@Autowired
	private static MultipartEntityUtil multipartEntityUtil;

	public static Entity sendDirtyEntityData(Entity entity) {
		return multipartEntityUtil.sendDirtyMultipartEntityData(entity);
	}
}
