package lab.performance_experiment;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class PerformanceExperimentApplicationTests {

	@Test
	void contextLoads() {
	}

}
