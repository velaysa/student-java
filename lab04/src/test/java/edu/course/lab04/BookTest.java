package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void findBookByEqualKey() {
        Book book1 = new Book("123", "Java");
        Book book2 = new Book("123", "Programming");

        HashMap<Book, String> map = new HashMap<>();
        map.put(book1, "Found");

        assertEquals("Found", map.get(book2));
        assertEquals(book1.hashCode(), book2.hashCode());
    }

    @Test
    void differentIsbn() {
        Book book1 = new Book("123", "Java");
        Book book2 = new Book("456", "Java");

        assertNotEquals(book1, book2);
    }
}