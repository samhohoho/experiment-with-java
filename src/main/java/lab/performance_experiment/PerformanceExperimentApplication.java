package lab.performance_experiment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.stream.Collectors;

@SpringBootApplication
public class PerformanceExperimentApplication {

	public static void main(String[] args) {
		SpringApplication.run(PerformanceExperimentApplication.class, args);

//		List<String> cats = List.of("tiger", "cat", "TIGER", "leopard");
//		String search = "tiger";
//		String tigers = cats.stream()
//				.filter(s -> s.equalsIgnoreCase(search))
//				.collect(Collectors.joining(", "));
//		System.out.println(tigers);
	}
}
