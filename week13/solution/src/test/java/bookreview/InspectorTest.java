package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

// Task 1. Inspector reads fields with reflection, also private ones.
class InspectorTest {

    @Test
    void fieldNamesOfUser() {
        assertEquals(List.of("email", "username"), Inspector.fieldNames(User.class));
    }

    @Test
    void fieldNamesLeaveOutStaticFields() {
        // Book also has the static fields NEXT_ID and serialVersionUID.
        assertEquals(List.of("author", "genre", "id", "title", "year"), Inspector.fieldNames(Book.class));
    }

    @Test
    void valuesOfUser() throws IllegalAccessException {
        User ana = new User("ana", "ana@uacs.edu.mk");
        assertEquals(Map.of("email", "ana@uacs.edu.mk", "username", "ana"), Inspector.values(ana));
    }

    @Test
    void valuesIncludeTheFieldsOfTheSuperclass() throws IllegalAccessException {
        Book emma = new PrintedBook("Emma", "Jane Austen", "Classic", 1815, 474);
        Map<String, Object> values = Inspector.values(emma);
        assertEquals(List.of("author", "genre", "id", "pages", "title", "year"), List.copyOf(values.keySet()));
        assertEquals(474, values.get("pages"));
        assertEquals("Emma", values.get("title"));
        assertEquals(emma.getId(), values.get("id"));
    }
}
