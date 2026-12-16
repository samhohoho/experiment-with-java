package lab.performance_experiment.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, EmployeeId> {

    List<Employee> findByIdSubsidiaryId(Long subsidiaryId);
}
