import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class sample_main {
    public static void main (String[] args){

        List<Employee> employee = Arrays.asList(
                new Employee("Gagan", "Engineering", 80000),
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

        employee.stream().filter(e->e.getSalary()>50000).forEach(e->System.out.println(e));
        System.out.println("\n");
        employee.stream().sorted((e1,e2)->e1.getName().compareTo(e2.getName())).forEach(System.out::println);
        System.out.println("\n");

        Optional<Employee> highestPaid = employee.stream().max((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()));
        highestPaid.ifPresent(e -> System.out.println(e));

        System.out.println("\n");
        employee.stream().filter(e -> e.getDepartment().equals("Engineering")).forEach(e -> System.out.println(e));

        System.out.println("\n");
        Optional<Employee> found = employee.stream().filter(e -> e.getName().equals("Amit")).findFirst();
        if (found.isPresent()) {
            System.out.println("Found: " + found.get());
        } else {
            System.out.println("Employee not found");
        }

    }

}
