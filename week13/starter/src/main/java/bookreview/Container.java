package bookreview;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Week 13: a tiny container. It creates your objects and gives each one what its constructor needs.
// This is what Spring does for you in the next course, in a few lines.
public class Container {
    private final List<Class<?>> components = new ArrayList<>();
    private final Map<Class<?>, Object> created = new HashMap<>();

    // Task 2: remember a class that the container may create.
    // TODO refuse a class without the annotation @Component: throw an IllegalArgumentException.
    // Hint: type.isAnnotationPresent(Component.class)
    public void register(Class<?> type) {
        components.add(type);
    }

    // Task 3: the one object of the given type, created the first time it is asked for.
    // TODO
    // 1. Find the registered classes that can be used as this type: type.isAssignableFrom(candidate).
    //    None: IllegalStateException. More than one: IllegalStateException.
    // 2. If this class was created before, return the same object (look in the map created).
    // 3. Otherwise take its public constructor: candidate.getConstructors()[0].
    //    For every parameter type of the constructor, call get(parameterType). This is recursion.
    //    Then constructor.newInstance(arguments), and put the new object in the map created.
    // 4. Return type.cast(object).
    // A ReflectiveOperationException can happen: wrap it in an IllegalStateException.
    public <T> T get(Class<T> type) {
        throw new UnsupportedOperationException("TODO task 3: Container.get");
    }
}
