package twilightforest.fabric.util;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ExtensionUtil {

	private static final ClassValue<Map<MethodKey, Boolean>> OVERRIDE_CACHE = new OverrideCache();

	public static boolean overridesMethod(Object instance, Class<?> extension, String methodName, Class<?>... parameterTypes) {
		MethodKey key = new MethodKey(extension, methodName, List.of(parameterTypes));
		return OVERRIDE_CACHE.get(instance.getClass()).computeIfAbsent(key, k -> {
			try {
				Method method = k.extension().getMethod(k.name(), k.parameterTypes().toArray(Class<?>[]::new));
				return instance.getClass().getMethod(method.getName(), method.getParameterTypes()).getDeclaringClass() != method.getDeclaringClass();
			} catch (NoSuchMethodException e) {
				throw new IllegalArgumentException("Invalid extension method: " + methodName, e);
			}
		});
	}

	public static AssertionError createInjectionError(Class<?> current, Class<?> extension) {
		return new AssertionError("Class " + current.getName() + " does not implement all required extension methods declared in " + extension.getName() + "!");
	}

	private record MethodKey(Class<?> extension, String name, List<Class<?>> parameterTypes) {
	}

	private static final class OverrideCache extends ClassValue<Map<MethodKey, Boolean>> {
		@Override
		protected Map<MethodKey, Boolean> computeValue(Class<?> type) {
			return new ConcurrentHashMap<>();
		}
	}
}
