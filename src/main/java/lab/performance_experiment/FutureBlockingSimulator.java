package lab.performance_experiment;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureBlockingSimulator {
    private static final int THREAD_COUNT = 20;
    private static final ExecutorService workerPool = Executors.newFixedThreadPool(4);
    private static final ExecutorService submitterPool = Executors.newFixedThreadPool(THREAD_COUNT);

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Starting Future.get() Simulator... Attach JMC now.");

        for (int i = 0; i < THREAD_COUNT; i++) {
            final int threadId = i;
            submitterPool.submit(() -> {
                while (!Thread.currentThread().isInterrupted()) {
                    try {
                        // Submit async work to pool and block on result
                        Future<String> future = workerPool.submit(() -> {
                            Thread.sleep(20); // Simulate asynchronous computation
                            return "Work Complete";
                        });

                        // Caller thread parks here waiting for completion
                        String result = future.get();

                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } catch (ExecutionException e) {
                        e.printStackTrace();
                    }
                }
            });
        }

        Thread.sleep(120_000); // Run for 2 minutes
        submitterPool.shutdownNow();
        workerPool.shutdownNow();
    }
}
