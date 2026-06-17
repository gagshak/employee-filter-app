import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        // Step 1 — Create a list of employees
        List<Employee> employees = Arrays.asList(
                new Employee("Gagan", "Engineering", 75000),
                new Employee("Rahul", "Marketing", 45000),
                new Employee("Priya", "Engineering", 90000),
                new Employee("Amit", "HR", 38000),
                new Employee("Sneha", "Engineering", 62000),
                new Employee("Rohit", "Marketing", 52000),
                new Employee("Neha", "HR", 41000),
                new Employee("Arjun", "Engineering", 85000),
                new Employee("Pooja", "Marketing", 48000),
                new Employee("Vikram", "HR", 35000)
        );

        // Step 2 — Filter employees with salary above 50,000
        System.out.println("=== Employees with salary above 50,000 ===");
        employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .forEach(e -> System.out.println(e));

        // Step 3 — Sort all employees by name
        System.out.println("\n=== Employees sorted by name ===");
        employees.stream()
                .sorted((e1, e2) -> e1.getName().compareTo(e2.getName()))
                .forEach(e -> System.out.println(e));

        // Step 4 — Find highest paid employee
        System.out.println("\n=== Highest paid employee ===");
        Optional<Employee> highestPaid = employees.stream()
                .max((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()));
        highestPaid.ifPresent(e -> System.out.println(e));

        // Step 5 — Filter by department using Lambda
        System.out.println("\n=== Engineering department only ===");
        employees.stream()
                .filter(e -> e.getDepartment().equals("Engineering"))
                .forEach(e -> System.out.println(e));

        // Step 6 — Optional example — find employee named "Amit"
        System.out.println("\n=== Find employee named Amit ===");
        Optional<Employee> found = employees.stream()
                .filter(e -> e.getName().equals("Amit"))
                .findFirst();
        if (found.isPresent()) {
            System.out.println("Found: " + found.get());
        } else {
            System.out.println("Employee not found");
        }
    }
}