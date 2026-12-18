import java.util.Comparator;
import java.util.List;

/**
 * Filter employees with salary greater than 50,000 using Streams API.
 */
public class salaries_greater_than_50000 {
    record Employee(int id, String name, String department, double salary) {}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee(101, "Aarav", "Engineering", 72000),
            new Employee(102, "Meera", "QA", 45000),
            new Employee(103, "Rohan", "Engineering", 85000),
            new Employee(104, "Divya", "Support", 39000),
            new Employee(105, "Neha", "Cloud", 64000)
        );

        System.out.println("Employees earning more than 50,000:");
        employees.stream()
                .filter(emp -> emp.salary() > 50_000)
                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .forEach(emp -> System.out.printf("  %s (%s) -> %.2f%n",
                        emp.name(), emp.department(), emp.salary()));
    }
}
