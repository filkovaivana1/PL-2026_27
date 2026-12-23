package bookreview;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// Week 13 stretch: the heart of JUnit in one method.
// Runs every method marked with @Check, each on a new object, and reports the result.
public final class MiniRunner {

    private MiniRunner() {
    }

    // One line per check, sorted by the name of the method: "passed name" or "FAILED name: message".
    public static List<String> run(Class<?> checks) {
        Method[] methods = checks.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));
        List<String> results = new ArrayList<>();
        for (Method method : methods) {
            if (!method.isAnnotationPresent(Check.class)) {
                continue;
            }
            try {
                Object fresh = checks.getDeclaredConstructor().newInstance();
                method.invoke(fresh);
                results.add("passed " + method.getName());
            } catch (InvocationTargetException e) {
                results.add("FAILED " + method.getName() + ": " + e.getCause().getMessage());
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException("Cannot run " + method.getName(), e);
            }
        }
        return results;
    }
}
