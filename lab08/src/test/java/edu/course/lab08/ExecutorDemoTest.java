package edu.course.lab08;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutorDemoTest {

    @Test
    void shouldReturnResultsInOrder() throws Exception {
        ExecutorDemo demo = new ExecutorDemo();

        assertEquals(List.of(10, 20, 30), demo.execute());
    }
}