package lab.performance_experiment;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

public class ThreadAllocationBenchmark {
    private static final int SAFE_THREAD_LIMIT = 500; // Cap at a safe limit for profiling

    public static void main(String[] args) throws InterruptedException {
        var threadCount = new AtomicInteger(0);
        System.out.println("Spawning " + SAFE_THREAD_LIMIT + " parked threads... Attach JMC now.");

        for (int i = 0; i < SAFE_THREAD_LIMIT; i++) {
            var thread = new Thread(() -> {
                threadCount.incrementAndGet();
                LockSupport.park(); // Parks thread indefinitely
            }, "ParkedWorker-" + i);

            thread.start();
        }

        System.out.println("Successfully spawned and parked " + threadCount.get() + " threads.");

        // Keep main thread alive so you can inspect the process in JMC
        Thread.sleep(300_000); // 5 minutes
    }
}
