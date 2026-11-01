package lab.performance_experiment;

import org.springframework.boot.SpringApplication;

public class TestPerformanceExperimentApplication {

	public static void main(String[] args) {
		SpringApplication.from(PerformanceExperimentApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
