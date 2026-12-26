package edu.course.lab08;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class BatchProcessor<T, R> {

    private TaskResult<R> executeTask(
            int index, T input, TaskFunction<T, R> function) {

        try {
            return TaskResult.success(index, function.apply(input));
        } catch (Exception e) {
            return TaskResult.failure(index, e);
        }
    }

    public List<TaskResult<R>> processSequentially(
            List<T> inputs,
            TaskFunction<T, R> function) {

        List<TaskResult<R>> results = new ArrayList<>();

        for (int i = 0; i < inputs.size(); i++) {
            results.add(executeTask(i, inputs.get(i), function));
        }

        return results;
    }

    public List<TaskResult<R>> processConcurrently(
            List<T> inputs,
            TaskFunction<T, R> function,
            ExecutorService executor) throws InterruptedException {

        List<Future<TaskResult<R>>> futures = new ArrayList<>();
        List<TaskResult<R>> results = new ArrayList<>();

        try {
            for (int i = 0; i < inputs.size(); i++) {
                int index = i;
                T input = inputs.get(i);

                Callable<TaskResult<R>> task =
                        () -> executeTask(index, input, function);

                futures.add(executor.submit(task));
            }

            for (int i = 0; i < futures.size(); i++) {
                try {
                    results.add(futures.get(i).get());
                } catch (ExecutionException e) {
                    results.add(TaskResult.failure(i, e));
                }
            }

            return results;

        } catch (InterruptedException e) {
            for (Future<TaskResult<R>> future : futures) {
                future.cancel(true);
            }

            throw e;
        }
    }
}