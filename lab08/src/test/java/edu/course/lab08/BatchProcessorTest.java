package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    private final BatchProcessor<Integer, Integer> processor =
            new BatchProcessor<>();

    @Test
    void emptyInput() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            assertTrue(processor.processSequentially(
                    List.of(), x -> x * 2).isEmpty());

            assertTrue(processor.processConcurrently(
                    List.of(), x -> x * 2, executor).isEmpty());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void sequentialSuccess() {
        var results = processor.processSequentially(
                List.of(1, 2, 3), x -> x * 2);

        assertEquals(3, results.size());
        assertEquals(2, results.get(0).value());
        assertEquals(4, results.get(1).value());
        assertEquals(6, results.get(2).value());
    }

    @Test
    void concurrentSuccess() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            var results = processor.processConcurrently(
                    List.of(1, 2, 3), x -> x * 2, executor);

            assertEquals(3, results.size());
            assertEquals(2, results.get(0).value());
            assertEquals(4, results.get(1).value());
            assertEquals(6, results.get(2).value());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void sequentialFailure() {
        var results = processor.processSequentially(
                List.of(1, 0, 2), x -> 10 / x);

        assertTrue(results.get(0).isSuccess());
        assertFalse(results.get(1).isSuccess());
        assertTrue(results.get(2).isSuccess());
        assertEquals(1, results.get(1).index());
        assertNotNull(results.get(1).error());
    }

    @Test
    void concurrentFailure() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            var results = processor.processConcurrently(
                    List.of(1, 0, 2), x -> 10 / x, executor);

            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertTrue(results.get(2).isSuccess());
            assertEquals(1, results.get(1).index());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void preservesOrder() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch thirdStarted = new CountDownLatch(1);

        try {
            var results = processor.processConcurrently(
                    List.of(1, 2, 3),
                    x -> {
                        if (x == 1) {
                            if (!thirdStarted.await(5, TimeUnit.SECONDS)) {
                                throw new IllegalStateException("Timeout");
                            }
                        }

                        if (x == 3) {
                            thirdStarted.countDown();
                        }

                        return x * 10;
                    },
                    executor);

            assertEquals(10, results.get(0).value());
            assertEquals(20, results.get(1).value());
            assertEquals(30, results.get(2).value());

        } finally {
            executor.shutdown();
        }
    }

    @Test
    void doesNotModifyInput() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        List<Integer> inputs = new ArrayList<>(List.of(1, 2, 3));

        try {
            processor.processSequentially(inputs, x -> x * 2);
            assertEquals(List.of(1, 2, 3), inputs);

            processor.processConcurrently(inputs, x -> x * 2, executor);
            assertEquals(List.of(1, 2, 3), inputs);
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void executorOwnership() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            processor.processConcurrently(
                    List.of(1, 2), x -> x * 2, executor);

            assertFalse(executor.isShutdown());
        } finally {
            executor.shutdown();
        }

        assertTrue(executor.isShutdown());
    }

    @Test
    void processesDatasetParts() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        BatchProcessor<double[], ArrayStatistics> batch =
                new BatchProcessor<>();

        DatasetProcessor dataset = new DatasetProcessor();

        try {
            var results = batch.processConcurrently(
                    List.of(
                            new double[]{10, 20, 30},
                            new double[]{},
                            new double[]{2, 4, 6}
                    ),
                    dataset::calculate,
                    executor);

            assertTrue(results.get(0).isSuccess());
            assertEquals(60.0, results.get(0).value().sum());
            assertEquals(20.0, results.get(0).value().average());

            assertFalse(results.get(1).isSuccess());

            assertTrue(results.get(2).isSuccess());
            assertEquals(12.0, results.get(2).value().sum());
            assertEquals(4.0, results.get(2).value().average());

        } finally {
            executor.shutdown();
        }
    }
    @Test
    void cancelsTasksOnInterruption() throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        CountDownLatch started = new CountDownLatch(1);
        CountDownLatch cancelled = new CountDownLatch(1);
        CountDownLatch blocker = new CountDownLatch(1);

        var error = new java.util.concurrent.atomic.AtomicReference<Throwable>();

        Thread caller = new Thread(() -> {
            try {
                processor.processConcurrently(
                        List.of(1),
                        x -> {
                            started.countDown();

                            try {
                                blocker.await();
                            } catch (InterruptedException e) {
                                cancelled.countDown();
                                throw e;
                            }

                            return x;
                        },
                        executor);

            } catch (Throwable e) {
                error.set(e);
            }
        });

        try {
            caller.start();

            assertTrue(started.await(5, TimeUnit.SECONDS));

            caller.interrupt();
            caller.join(5000);

            assertFalse(caller.isAlive());
            assertInstanceOf(InterruptedException.class, error.get());
            assertTrue(cancelled.await(5, TimeUnit.SECONDS));
            assertFalse(executor.isShutdown());

        } finally {
            caller.interrupt();
            blocker.countDown();
            executor.shutdownNow();
        }
    }
}