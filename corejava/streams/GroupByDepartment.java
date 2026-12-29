package org.example.corejava.streams;

import org.example.corejava.util.Department;
import org.example.corejava.util.Employee;

import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class GroupByDepartment {
    public static void main(String[] args) {
        List<Department> departments = List.of(
                new Department("IT", List.of(
                        new Employee(1, "Asha", 90000),
                        new Employee(2, "Ravi", 75000))),
                new Department("HR", List.of(
                        new Employee(3, "Meena", 60000),
                        new Employee(4, "John", 65000))));

        Map<String, OptionalDouble> result = departments.stream().collect(
                Collectors.toMap(
                        Department::getName,
                        t -> t.getEmployees().stream().mapToDouble(Employee::getSalary).average()
                )
        );

        System.out.println(result);
    }
}
