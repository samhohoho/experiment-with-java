package lab.performance_experiment;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 -Xlog:gc*:file=./gc-logs/rest-conn-contention/rest-conn-contention.log
 -XX:StartFlightRecording=filename=./recordings/rest-conn-contention.jfr,dumponexit=true
 */
@SpringBootConfiguration
@EnableAutoConfiguration
@RestController
@RequestMapping("/api/pool")
@PropertySource("classpath:conn-contention.properties")
public class RestConnectionContention {

//    private final ContentionService contentionService;
    private final EntityManager entityManager;

    public RestConnectionContention(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public static void main(String[] args) {
        SpringApplication.run(RestConnectionContention.class, args);
    }

//    @Bean
//    public org.springframework.boot.CommandLineRunner seedData(WorkItemRepository repo) {
//        return args -> {
//            if (repo.count() == 0) {
//                for (int i = 1; i <= 10; i++) {
//                    WorkItem item = new WorkItem();
//                    item.setLabel("Item-" + i);
//                    repo.save(item);
//                }
//            }
//        };
//    }

    // Example: GET /api/pool/contend/1?holdMs=2000&usePgSleep=false
    @GetMapping("/contend")
    public ResponseEntity<Map<String, Object>> contend(
            @RequestParam(defaultValue = "2000") long holdMs,
            @RequestParam(defaultValue = "false") boolean usePgSleep) {
        long start = System.currentTimeMillis();
        try {
            double seconds = Math.max(0.0, holdMs / 1000.0);
            entityManager.createNativeQuery("SELECT pg_sleep(:sec)")
                    .setParameter("sec", seconds)
                    .getSingleResult();
//            WorkItem updated = contentionService.holdConnection(id, holdMs, usePgSleep);
            long elapsed = System.currentTimeMillis() - start;
//            return ResponseEntity.ok(Map.of(
//                    "id", updated.getId(),
//                    "elapsedMs", elapsed,
//                    "updatedAt", updated.getUpdatedAt().toString()
//            ));
            return ResponseEntity.ok(Map.of(
                    "elapsedMs", elapsed
            ));
        } catch (Exception ex) {
            long elapsed = System.currentTimeMillis() - start;
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of(
                    "error", ex.getClass().getSimpleName(),
                    "message", String.valueOf(ex.getMessage()),
                    "elapsedMs", elapsed
            ));
        }
    }

//    @Service
//    public static class ContentionService {
//
//        private final WorkItemRepository repository;
//        private final jakarta.persistence.EntityManager entityManager;
//
//        public ContentionService(WorkItemRepository repository, jakarta.persistence.EntityManager entityManager) {
//            this.repository = repository;
//            this.entityManager = entityManager;
//        }
//
//        @Transactional
//        public WorkItem holdConnection(Long id, long holdMs, boolean usePgSleep) {
//            // 1. Acquires & binds a JDBC connection to this @Transactional thread
//            WorkItem item = repository.findById(id)
//                    .orElseThrow(() -> new IllegalArgumentException("WorkItem not found: " + id));
//
//            // 2. Keep the connection busy so concurrent callers queue up or time out
//            if (usePgSleep) {
//                double seconds = Math.max(0.0, holdMs / 1000.0);
//                entityManager.createNativeQuery("SELECT pg_sleep(:sec)")
//                        .setParameter("sec", seconds)
//                        .getSingleResult();
//            } else if (holdMs > 0) {
//                try {
//                    Thread.sleep(holdMs);
//                } catch (InterruptedException ie) {
//                    Thread.currentThread().interrupt();
//                    throw new IllegalStateException("Interrupted while holding connection", ie);
//                }
//            }
//
//            item.setUpdatedAt(Instant.now());
//            return repository.save(item);
//        }
//    }

//    public interface WorkItemRepository extends JpaRepository<WorkItem, Long> {
//    }

//    @Entity
//    @Table(name = "work_item")
//    public static class WorkItem {
//        @Id
//        @GeneratedValue(strategy = GenerationType.IDENTITY)
//        private Long id;
//
//        private String label;
//        private Instant updatedAt = Instant.now();
//
//        public Long getId() {
//            return id;
//        }
//
//        public String getLabel() {
//            return label;
//        }
//
//        public void setLabel(String label) {
//            this.label = label;
//        }
//
//        public Instant getUpdatedAt() {
//            return updatedAt;
//        }
//
//        public void setUpdatedAt(Instant updatedAt) {
//            this.updatedAt = updatedAt;
//        }
//    }
}