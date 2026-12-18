package lab.performance_experiment;

import lab.performance_experiment.controller.EmployeeController;
import lab.performance_experiment.model.Employee;
import lab.performance_experiment.model.EmployeeId;
import lab.performance_experiment.repository.EmployeeRepository;
import lab.performance_experiment.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Full flow: HTTP request -> EmployeeController -> EmployeeService -> EmployeeRepository -> Postgres (Testcontainers).
 * The container is a throwaway Postgres; Hibernate creates the schema in it, so ddl-auto is overridden here
 * (the main config uses "validate", which would fail against an empty database).
 */
@SpringBootTest(
        classes = EmployeeControllerIntegrationTest.EmployeeTestApp.class,
        properties = "spring.jpa.hibernate.ddl-auto=create-drop")
@AutoConfigureMockMvc
class EmployeeControllerIntegrationTest {

    /**
     * This package holds several unrelated Boot apps (WebSimulation, RestConnectionContention, ...),
     * so boot only the employee stack instead of scanning everything.
     */
    @SpringBootConfiguration
    @EnableAutoConfiguration
    @Import({TestcontainersConfiguration.class, EmployeeController.class, EmployeeService.class})
    @EntityScan(basePackageClasses = Employee.class)
    @EnableJpaRepositories(basePackageClasses = EmployeeRepository.class)
    static class EmployeeTestApp {
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void setUp() {
        employeeRepository.deleteAll();
        employeeRepository.saveAll(List.of(
                employee(1L, 10L, "Alice"),
                employee(2L, 10L, "Bob"),
                employee(3L, 20L, "Carol")
        ));
    }

    @Test
    void returnsOnlyEmployeesOfTheRequestedSubsidiary() throws Exception {
        mockMvc.perform(get("/subsidiaries/{subsidiaryId}/employees", 10L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[*].firstName", containsInAnyOrder("Alice", "Bob")))
                .andExpect(jsonPath("$[*].id.subsidiaryId", everyItem(is(10))));
    }

    @Test
    void returnsEmptyListForUnknownSubsidiary() throws Exception {
        mockMvc.perform(get("/subsidiaries/{subsidiaryId}/employees", 999L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    private static Employee employee(long employeeId, long subsidiaryId, String firstName) {
        return new Employee(new EmployeeId(employeeId, subsidiaryId), firstName, "Test",
                LocalDate.of(1990, 1, 1), "0123456789");
    }
}
