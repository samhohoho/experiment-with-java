package lab.performance_experiment.controller;

import lab.performance_experiment.model.Employee;
import lab.performance_experiment.service.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/subsidiaries/{subsidiaryId}/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> findBySubsidiaryId(@PathVariable Long subsidiaryId) {
        return employeeService.findBySubsidiaryId(subsidiaryId);
    }
}
