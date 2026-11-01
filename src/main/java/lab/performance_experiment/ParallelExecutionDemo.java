package lab.performance_experiment;

import lab.performance_experiment.service.CreditCalculatorService;
import lab.performance_experiment.util.ExecutionTimer;

/**
 * Modern Concurrency in Java
 * C1.4 - Resource Efficiency in High-Scale Applications
 */
public class ParallelExecutionDemo {
    public static void main(String[] args) throws Exception {
        CreditCalculatorService service = new CreditCalculatorService();

//        System.out.println("=== Sequential Execution ===");
//        ExecutionTimer.measure(() -> service.calculateCredit(1L));

//        System.out.println("\n=== Parallel Execution ===");
//        ExecutionTimer.measure(() -> {
//            try {
//                return service.calculateCreditWithUnboundedThreads(1L);
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//                throw new RuntimeException(e);
//            }
//        });

//        System.out.println("\n=== Parallel Execution With Executors ===");
//        ExecutionTimer.measure(() -> {
//            try {
//                return service.calculateCreditWithExecutor(1L);
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//                throw new RuntimeException(e);
//            }
//        });

        System.out.println("\n=== Parallel Execution With Virtual Threads ===");
        ExecutionTimer.measure(() -> {
            try {
                return service.calculateCreditWithVirtualThread(1L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        });
    }
}
