package lab.performance_experiment;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class QueueContention {
    public static void main(String[] args) throws InterruptedException {
        int threadCount = 4; // Small pool to force high contention
        int taskCount = 1_000_000;

        // Bounded queue shared across worker threads
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                threadCount, threadCount,
                0L, TimeUnit.MILLISECONDS,
                new ArrayBlockingQueue<>(1000)
        );

        long start = System.currentTimeMillis();

        for (int i = 0; i < taskCount; i++) {
            executor.submit(() -> {
                // Extremely short task to highlight queue overhead vs actual work
                Math.sqrt(123.45);
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        long duration = System.currentTimeMillis() - start;
        System.out.println("Processed " + taskCount + " tasks in " + duration + " ms");
    }
}
