package org.example.corejava.util;

import java.util.List;

public class Department {
    private final String name;
    private final List<Employee> employees;

    public Department(String name, List<Employee> employees) {
        this.name = name;
        this.employees = List.copyOf(employees);
    }

    public String getName() { return name; }
    public List<Employee> getEmployees() { return employees; }
}