package com.company.employee;

import com.company.employee.model.Employee;
import com.company.employee.service.EmployeeService;
import java.util.*;

public class EmployeeServiceTest {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 28, "HR", 48000),
                new Employee("Bob", 35, "IT", 72000)
        );

        assert service.getEmployeeInfoList(employees).size() == 2 : "List size error";
        System.out.println("Test passed ✅");
    }
}
