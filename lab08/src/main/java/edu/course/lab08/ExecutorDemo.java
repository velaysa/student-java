package edu.course.lab08;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ExecutorDemo {

    public List<Integer> execute() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<Callable<Integer>> tasks = List.of(
                    () -> 10,
                    () -> 20,
                    () -> 30
            );

            List<Future<Integer>> futures = new ArrayList<>();

            for (Callable<Integer> task : tasks) {
                futures.add(executor.submit(task));
            }

            List<Integer> results = new ArrayList<>();

            for (Future<Integer> future : futures) {
                results.add(future.get());
            }

            return results;
        } finally {
            executor.shutdown();
        }
    }
}