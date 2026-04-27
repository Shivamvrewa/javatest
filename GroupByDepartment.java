
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByDepartment {

    public static void main(String[] args) {
        List<Employee> Emp = Arrays.asList(
                new Employee("Alice", "HR", 10000.0),
                new Employee("Bob", "Finance", 20000.0),
                new Employee("Charlie", "HR", 30000.0),
                new Employee("David", "IT", 40000.0),
                new Employee("Eve", "Finance", 20000.0),
                new Employee("Frank", "IT", 45000.0)
        );
        Map<String, List<Employee>> data = Emp.stream().collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(data);
    }
}
