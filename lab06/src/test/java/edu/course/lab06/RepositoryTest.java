package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryTest {

    @Test
    void testSaveAndFind() {
        Repository<Integer, String> repository =
                new Repository<>();

        repository.save(1, "First");

        assertEquals("First", repository.findById(1));
        assertEquals(1, repository.size());
    }

    @Test
    void testDelete() {
        Repository<Integer, String> repository =
                new Repository<>();

        repository.save(1, "First");
        repository.delete(1);

        assertNull(repository.findById(1));
        assertEquals(0, repository.size());
    }

    @Test
    void testInsertionOrder() {
        Repository<Integer, String> repository =
                new Repository<>();

        repository.save(3, "A");
        repository.save(1, "B");
        repository.save(2, "C");

        assertEquals(
                List.of("A", "B", "C"),
                repository.findAll()
        );
    }

    @Test
    void testUpdate() {
        Repository<Integer, String> repository =
                new Repository<>();

        repository.save(1, "Old");
        repository.save(1, "New");

        assertEquals("New", repository.findById(1));
        assertEquals(1, repository.size());
    }
}