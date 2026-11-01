package lab.performance_experiment;

import lab.performance_experiment.service.CreditCalculatorService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootConfiguration
@EnableAutoConfiguration
@RestController
public class WebSimulation {
    private final CreditCalculatorService service = new CreditCalculatorService();
    private final ExecutorService executor = Executors.newFixedThreadPool(5);

    public static void main(String[] args) {
        SpringApplication.run(WebSimulation.class, args);
    }

    @GetMapping("/simulate-io")
    public String simulateIo() throws InterruptedException {
        System.out.println("Current thread: " + Thread.currentThread());
        // Simulates unmounting virtual thread for 100ms
        Thread.sleep(Duration.ofMillis(100));
        return "OK";
    }

    @GetMapping("/with-executor")
    public String withExecutor() throws ExecutionException, InterruptedException {
        var person = service.getPerson(1L);

        var assetsFuture = executor.submit(() -> service.getAssets(person)); // ②
        var liabilitiesFuture = executor.submit(() -> service.getLiabilities(person)); // ③
        executor.submit(() -> service.importantWork()); // ④
        service.calculateCredits(assetsFuture.get(), liabilitiesFuture.get()); // ⑤
        return "OK";
    }

}
