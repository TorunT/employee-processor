package com.company.employee.service;

import com.company.employee.model.Employee;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class EmployeeService {

    // Function interface: Employee -> "name - department"
    private static final Function<Employee, String> employeeInfo =
            emp -> emp.getName() + " - " + emp.getDepartment();

    public List<String> getEmployeeInfoList(List<Employee> employees) {
        return employees.stream()
                .map(employeeInfo)
                .collect(Collectors.toList());
    }

    public double getAverageSalary(List<Employee> employees) {
        return employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);
    }

    public List<Employee> filterByAge(List<Employee> employees, int ageThreshold) {
        return employees.stream()
                .filter(e -> e.getAge() > ageThreshold)
                .collect(Collectors.toList());
    }
}
