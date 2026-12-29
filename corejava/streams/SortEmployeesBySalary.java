package org.example.corejava.streams;

import org.example.corejava.util.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortEmployeesBySalary {
    public static void main(String[] args) {
        List<Employee> employeeList = Arrays.asList(new Employee(100,"raj",20000),
                new Employee(103,"ram",25000),
                new Employee(102,"yes",22000));

        List<Employee> result = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary)).toList();
        System.out.println(result);
    }


}
