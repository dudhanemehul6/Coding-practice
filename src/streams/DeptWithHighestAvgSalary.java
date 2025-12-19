package streams;

import java.util.*;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;

public class DeptWithHighestAvgSalary {

    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
                new Employee(101L, "Alice", "IT", 75000.0),
                new Employee(102L, "Bob", "Finance", 65000.0),
                new Employee(103L, "Charlie", "HR", 55000.0),
                new Employee(104L, "David", "IT", 80000.0),
                new Employee(105L, "Eve", "Finance", 90000.0),
                new Employee(106L, "Frank", "Sales", 60000.0),
                new Employee(107L, "Grace", "Sales", 72000.0),
                new Employee(108L, "Hannah", "HR", 50000.0),
                new Employee(109L, "Ivy", "IT", 95000.0),
                new Employee(110L, "Jack", "Finance", 70000.0),
                new Employee(111L, "Mehul", "Mech", 45000.0)
        );

        Map.Entry<String, Double> stringDoubleEntry = list.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.averagingDouble(Employee::getSalary)))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get();


        System.out.println(stringDoubleEntry);

    }
}
