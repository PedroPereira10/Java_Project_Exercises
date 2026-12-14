
package service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Employee;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeStorage {

    private static final String FILE_PATH = "employees.json";

    private final ObjectMapper mapper = new ObjectMapper();

    // Save employees to JSON
    public void saveEmployees(HashMap<Integer, Employee> employees) {

        try {
            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(new File(FILE_PATH), employees.values());

            System.out.println("Employees saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving employees: " + e.getMessage());
        }
    }

    // Load employees from JSON
    public HashMap<Integer, Employee> loadEmployees() {

        File file = new File(FILE_PATH);

        if (!file.exists() || file.length() == 0) {
            return new HashMap<>();
        }

        try {
            List<Employee> employeeList = mapper.readValue(
                file,
                new TypeReference<List<Employee>>() {}
            );

            HashMap<Integer, Employee> employees = new HashMap<>();

            for (Employee employee : employeeList) {
                employees.put(employee.getEmployeeId(), employee);
            }

            return employees;

        } catch (IOException e) {
            System.out.println("Error loading employees: " + e.getMessage());
            return new HashMap<>();
        }
    }
}
