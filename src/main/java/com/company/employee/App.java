package com.company.employee;

import com.company.employee.model.Employee;S
import com.company.employee.service.EmployeeService;
import java.util.*;

public class App {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();

        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 28, "HR", 48000),
                new Employee("Bob", 35, "IT", 72000),
                new Employee("Charlie", 40, "Finance", 85000),
                new Employee("Diana", 31, "Marketing", 65000),
                new Employee("Ethan", 25, "IT", 48000)
        );

        System.out.println("=== Employee Names and Departments ===");
        service.getEmployeeInfoList(employees).forEach(System.out::println);

        System.out.println("\nAverage Salary: $" + service.getAverageSalary(employees));

        System.out.println("\n=== Employees Older Than 30 ===");
        service.filterByAge(employees, 30).forEach(System.out::println);
    }
}
