# Employee Processor

Java programming exercise using the Function interface and Stream API to transform employee records, calculate average salary (including an empty-list guard), and filter employees by age.

## Structure
- `model/Employee.java`: employee data model.
- `service/EmployeeService.java`: transformations and aggregations.
- `App.java`: application entry point.
- `EmployeeServiceTest.java`: assertion-based smoke test for the employee information list.

## Run from repository root (JDK 8+; Bash)
```bash
mkdir -p build
find src -name '*.java' > build/sources.txt
javac -d build @build/sources.txt
java -cp build com.company.employee.App
java -ea -cp build com.company.employee.EmployeeServiceTest
```

Assertions must be enabled with `-ea`. The existing smoke test does not cover every service method. Build outputs should not be committed.
