package bookreview;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Week 13, task 1: looks inside any object with reflection.
public final class Inspector {

    private Inspector() {
    }

    // The names of the fields declared in this class, sorted. Static fields are left out.
    public static List<String> fieldNames(Class<?> type) {
        return Arrays.stream(type.getDeclaredFields())
                .filter(f -> !Modifier.isStatic(f.getModifiers()))
                .map(Field::getName)
                .sorted()
                .toList();
    }

    // The name and the value of every field of the object, sorted by name. Static fields are left out.
    // Fields of the superclasses count too: for a PrintedBook, pages AND title, author, ...
    public static Map<String, Object> values(Object object) throws IllegalAccessException {
        Map<String, Object> result = new TreeMap<>();
        for (Class<?> type = object.getClass(); type != null; type = type.getSuperclass()) {
            for (Field field : type.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers())) {
                    continue;
                }
                field.setAccessible(true);
                result.put(field.getName(), field.get(object));
            }
        }
        return result;
    }
}
