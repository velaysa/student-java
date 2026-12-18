package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoxTest {

    @Test
    void testStringBox() {
        Box<String> box = new Box<>("Hello");

        assertEquals("Hello", box.get());

        box.set("World");

        assertEquals("World", box.get());

        // box.set(123); — не компилируется
    }

    @Test
    void testIntegerBox() {
        Box<Integer> box = new Box<>(10);

        assertEquals(10, box.get());

        box.set(20);

        assertEquals(20, box.get());
    }
}