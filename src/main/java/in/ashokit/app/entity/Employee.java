package in.ashokit.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "emp")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Employee {
    @Id
    @NotNull(message = "{Employee.empno.notNull}")
    @Positive(message = "{Employee.empno.positive}")
    private Integer empno;

    @NotBlank(message = "{Employee.ename.notBlank}")
    private String ename;

    @NotNull(message = "{Employee.sal.notNull}")
    @Positive(message = "{Employee.sal.positive}")
    private Double sal;

    @NotBlank(message = "{Employee.department.notBlank}")
    private String department;
}
