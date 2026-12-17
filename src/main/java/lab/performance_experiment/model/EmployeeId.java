package lab.performance_experiment.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;

/** Composite primary key of the employees table: (employee_id, subsidiary_id). */
@Embeddable
public record EmployeeId(
        @Column(name = "employee_id", nullable = false, columnDefinition = "NUMERIC") Long employeeId,
        @Column(name = "subsidiary_id", nullable = false, columnDefinition = "NUMERIC") Long subsidiaryId
) implements Serializable {
}
