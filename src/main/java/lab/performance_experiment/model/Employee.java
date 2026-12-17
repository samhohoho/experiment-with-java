package lab.performance_experiment.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

    @EmbeddedId
    private EmployeeId id;

    @Column(name = "first_name", nullable = false, length = 1000)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 1000)
    private String lastName;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "phone_number", nullable = false, length = 1000)
    private String phoneNumber;

    /** CHAR(1000) filler column that widens each row; Postgres pads it with spaces. */
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "junk", columnDefinition = "CHAR(1000)")
    private String junk;

    protected Employee() {
        // for JPA
    }

    public Employee(EmployeeId id, String firstName, String lastName,
                    LocalDate dateOfBirth, String phoneNumber) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
    }

    public EmployeeId getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getJunk() { return junk; }

    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", firstName='" + firstName + "', lastName='" + lastName
                + "', dateOfBirth=" + dateOfBirth + ", phoneNumber='" + phoneNumber + "'}";
    }
}
