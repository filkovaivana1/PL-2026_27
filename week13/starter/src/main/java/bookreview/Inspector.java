package bookreview;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Week 13, task 1: looks inside any object with reflection.
public final class Inspector {

    private Inspector() {
    }

    // The names of the fields declared in this class, sorted. Static fields are left out.
    // Hints: type.getDeclaredFields(), Modifier.isStatic(field.getModifiers()), field.getName().
    public static List<String> fieldNames(Class<?> type) {
        return List.of(); // TODO
    }

    // The name and the value of every field of the object, sorted by name. Static fields are left out.
    // Fields of the superclasses count too: for a PrintedBook, pages AND title, author, ...
    // Hints: start with object.getClass() and go up with getSuperclass() until it is null.
    //        field.setAccessible(true) lets you read a private field. field.get(object) reads it.
    public static Map<String, Object> values(Object object) throws IllegalAccessException {
        return new TreeMap<>(); // TODO
    }
}
