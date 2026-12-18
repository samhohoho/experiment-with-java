package lab.performance_experiment.service;

import lab.performance_experiment.model.Employee;
import lab.performance_experiment.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional(readOnly = true)
    public List<Employee> findBySubsidiaryId(Long subsidiaryId) {
        return employeeRepository.findByIdSubsidiaryId(subsidiaryId);
    }
}
