package de.bohnottensen.mongostore.Model;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

class BookTest {

    @Test
    @DisplayName("Book should support no-arg and all-args constructors and getters/setters")
    void constructorsAndAccessorsWork() {
        // No-arg + setters
        Book b1 = new Book();
        b1.setTitle("Clean Code");
        b1.setAuthor(new Author(null, "Robert C. Martin", null));
        b1.setPrice(42.0);
        b1.setStock(10);
        b1.setIsbn("9780132350884");
        b1.setDescription("A Handbook of Agile Software Craftsmanship");

        assertAll(
                () -> assertEquals("Clean Code", b1.getTitle()),
                () -> assertEquals("Robert C. Martin", b1.getAuthor().getName()),
                () -> assertEquals(42.0, b1.getPrice()),
                () -> assertEquals(10, b1.getStock()),
                () -> assertEquals("9780132350884", b1.getIsbn()),
                () -> assertTrue(b1.getDescription().contains("Agile"))
        );

        // All-args
        Book b2 = new Book("Clean Architecture", new Author(null, "Robert C. Martin", null), 39.9, 5, "9780134494166", "A guide to software architecture");
        assertAll(
                () -> assertEquals("Clean Architecture", b2.getTitle()),
                () -> assertEquals("Robert C. Martin", b2.getAuthor().getName()),
                () -> assertEquals(39.9, b2.getPrice()),
                () -> assertEquals(5, b2.getStock()),
                () -> assertEquals("9780134494166", b2.getIsbn()),
                () -> assertTrue(b2.getDescription().contains("architecture"))
        );
    }

    @Test
    @DisplayName("Lombok-generated equals/hashCode/toString basic behavior")
    void lombokBasics() {
        Book a = new Book("T1", new Author(null, "A1", null), 10.0, 1, "ISBN1", "desc");
        Book b = new Book("T1", new Author(null, "A1", null), 10.0, 1, "ISBN1", "desc");
        Book c = new Book("T2", new Author(null, "A2", null), 12.0, 2, "ISBN2", "desc2");

        assertAll(
                () -> assertEquals(a, b, "Objects with same state should be equal"),
                () -> assertEquals(a.hashCode(), b.hashCode(), "Equal objects must share hashCode"),
                () -> assertNotEquals(a, c),
                () -> assertNotEquals(a.hashCode(), c.hashCode()),
                () -> assertTrue(a.toString().contains("T1"), "toString should include field values")
        );
    }

    @Test
    @DisplayName("Mongo mapping annotations should be present (@Document, @Id)")
    void mongoAnnotationsPresent() throws Exception {
        // Class-level @Document
        Annotation doc = Book.class.getAnnotation(Document.class);
        assertNotNull(doc, "@Document should be present on Book class");

        // Field-level @Id on 'isbn'
        Field isbnField = Book.class.getDeclaredField("isbn");
        Id idAnnotation = isbnField.getAnnotation(Id.class);
        assertNotNull(idAnnotation, "@Id should annotate the isbn field");
    }
}
