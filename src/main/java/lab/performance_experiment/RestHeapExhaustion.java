package lab.performance_experiment;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 -Xlog:gc*:file=./gc-logs/rest-heap-exhaustion.log
 -XX:StartFlightRecording=filename=./recordings/rest-heap-exhaustion.jfr,dumponexit=true
 */
@SpringBootConfiguration
@EnableAutoConfiguration
@RestController
@RequestMapping("/api/heap")
public class RestHeapExhaustion {

    // Retained references prevent GC from reclaiming allocated objects
    private static final List<Product> RETAINED_PRODUCTS = new CopyOnWriteArrayList<>();

    public static void main(String[] args) {
        // No DB needed here: skip DataSource/JPA setup for this launch only
        SpringApplication app = new SpringApplication(RestHeapExhaustion.class);
        app.setDefaultProperties(java.util.Map.of("spring.autoconfigure.exclude",
                "org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration,"
                        + "org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration,"
                        + "org.springframework.boot.data.jpa.autoconfigure.DataJpaRepositoriesAutoConfiguration"));
        app.run(args);
    }

    // Trigger concurrent requests against this endpoint (e.g., via k6, wrk, JMeter, or curl loop)
    @GetMapping("/exhaust")
    public ResponseEntity<String> exhaustHeap(@RequestParam(defaultValue = "200000") int count) {
        Random r = new Random();
        List<Product> batch = new ArrayList<>(count);

        for (int i = 0; i < count; i++) {
            Product p = new Product();
            p.setName("Product " + r.nextInt() + "-" + "x".repeat(64));
            batch.add(p);
        }

        RETAINED_PRODUCTS.addAll(batch);

        long totalAllocated = RETAINED_PRODUCTS.size();
        if (totalAllocated % 100_000 < count) {
            System.out.println("Retained objects: " + totalAllocated);
        }

        return ResponseEntity.ok("Allocated batch of " + count + ". Total retained: " + totalAllocated);
    }

    // Optional helper to clear retained objects between test runs without restarting
    @PostMapping("/reset")
    public ResponseEntity<String> resetHeap() {
        RETAINED_PRODUCTS.clear();
        return ResponseEntity.ok("Cleared retained product list.");
    }

    public static class Product {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}