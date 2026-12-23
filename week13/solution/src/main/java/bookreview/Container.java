package bookreview;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Week 13: a tiny container. It creates your objects and gives each one what its constructor needs.
// This is what Spring does for you in the next course, in a few lines.
public class Container {
    private final List<Class<?>> components = new ArrayList<>();
    private final Map<Class<?>, Object> created = new HashMap<>();

    // Task 2: remember a class that the container may create. Only classes marked with @Component.
    public void register(Class<?> type) {
        if (!type.isAnnotationPresent(Component.class)) {
            throw new IllegalArgumentException("Not a component: " + type.getSimpleName());
        }
        components.add(type);
    }

    // Task 3: the one object of the given type, created the first time it is asked for.
    public <T> T get(Class<T> type) {
        List<Class<?>> candidates = components.stream()
                .filter(type::isAssignableFrom)
                .toList();
        if (candidates.isEmpty()) {
            throw new IllegalStateException("No component for " + type.getSimpleName());
        }
        if (candidates.size() > 1) {
            throw new IllegalStateException("More than one component for " + type.getSimpleName());
        }
        Class<?> candidate = candidates.get(0);
        Object object = created.get(candidate);
        if (object == null) {
            object = create(candidate);
            created.put(candidate, object);
        }
        return type.cast(object);
    }

    // Calls the public constructor, and asks get for every parameter first.
    private Object create(Class<?> candidate) {
        Constructor<?> constructor = candidate.getConstructors()[0];
        Class<?>[] needs = constructor.getParameterTypes();
        Object[] arguments = new Object[needs.length];
        for (int i = 0; i < needs.length; i++) {
            arguments[i] = get(needs[i]);
        }
        try {
            return constructor.newInstance(arguments);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot create " + candidate.getSimpleName(), e);
        }
    }
}
