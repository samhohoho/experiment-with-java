package lab.performance_experiment.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@RestController
public class BenchmarkController {
    private final Object lock = new Object();

    @GetMapping("/test")
    public Map<String, String> testEndpoint(@RequestParam(defaultValue = "100") int count) {
        // 1. Force Heap Allocations (Tracked in JMC Memory -> Allocations)
        Map<String, String> data = IntStream.range(0, count)
                .boxed()
                .collect(Collectors.toMap(
                        i -> "key_" + i + "_" + UUID.randomUUID(),
                        i -> "value_" + i
                ));

        // 2. Introduce Mild Thread Contention (Tracked in JMC Threads -> Lock Contention)
        synchronized (lock) {
            try {
                Thread.sleep(2); // Holds lock briefly to force other threads to wait under high TPS
            } catch (InterruptedException ignored) {}
        }

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("itemsProcessed", String.valueOf(data.size()));
        return response; // Spring serializes this to JSON using Jackson (more allocations)
    }

    @GetMapping("/simulate-io")
    public String simulateIo() throws InterruptedException {
        System.out.println("Current thread: " + Thread.currentThread());
        // Simulates unmounting virtual thread for 100ms
        Thread.sleep(Duration.ofMillis(100));
        return "OK";
    }
}
