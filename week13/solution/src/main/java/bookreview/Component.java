package bookreview;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Week 13: marks a class that the Container may create.
// RUNTIME: the annotation stays in the class file and can be read with reflection while the program runs.
// TYPE: it can be written on a class, not on a method or a field.
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Component {
}
