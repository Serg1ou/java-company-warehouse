package h11;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;
import static org.tudalgo.algoutils.student.Student.crash;
import java.util.List;

/**
 * A {@link Department} manages a list of {@link Employee}s and provides methods to query information about them.
 *
 * @param employees The employees of this department.
 */
public record Department(@DoNotTouch List<Employee> employees) {

    /**
     * Returns the employees of this department.
     *
     * @return the employees
     */
    @Override
    public List<Employee> employees() {
        return this.employees;
    }

    @StudentImplementationRequired
    public List<Position> getListOfPositionsInDepartment() {
        return this.employees().stream().map(Employee::getPosition).distinct().toList();
    }

    @StudentImplementationRequired
    public List<Employee> filterEmployeeByPosition(Position position) {
        return this.employees().stream().filter(employee -> employee.getPosition() == position).toList();
    }

    @StudentImplementationRequired
    public long getNumberOfEmployeesBySalary(double salary) {
        return this.employees().stream().filter(employee -> employee.getSalary() >= salary).toList().size();
    }

    @StudentImplementationRequired
    public void adjustSalary(double amount, boolean increase) {
        this.employees().forEach(employee -> {employee.setSalary(employee.getSalary() + (increase ? +amount : -amount));
        });
    }
}
