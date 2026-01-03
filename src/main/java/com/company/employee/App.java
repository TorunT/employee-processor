package com.company.employee;

import com.company.employee.model.Employee;
import com.company.employee.service.EmployeeService;
import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Mert", 28, "HR", 48000),
                new Employee("Berry", 35, "IT", 72000),
                new Employee("Charlie", 40, "Finance", 85000),
                new Employee("Diana", 31, "Marketing", 65000),
                new Employee("Ethan", 25, "IT", 50000)
        );

        EmployeeService service = new EmployeeService();

        System.out.println("Employee info list:");
        service.getEmployeeInfoList(employees).forEach(System.out::println);

        System.out.println("\nAverage salary: " + service.getAverageSalary(employees));

        System.out.println("\nEmployees older than 30:");
        service.filterByAge(employees, 30).forEach(System.out::println);
    }
}
