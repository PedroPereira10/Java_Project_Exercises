package service;
import java.util.ArrayList;

import model.Employee;


public class EmployeeManager {

    private ArrayList<Employee> employees = new ArrayList<>();

    public boolean addEmployee(String name, int age, double salary, String position){
        if( name == null || name.isBlank() || age <= 0 || salary < 0) {
            return false;
        }
        Employee employee = new Employee(name, age, salary, position);
        employees.add(employee);

        return true;
    }

    public boolean removeEmployee(String name){
        for (int i = 0; i < employees.size(); i++){
            if( employees.get(i).getEmployeeName().equalsIgnoreCase(name)){
                employees.remove(i);
                return true;
            }
        }
        return false;
    }

    public void displayEmployees(){
        if (employees.isEmpty()){
            System.out.println("No employees to display");
            return;
        }

        for(Employee e: employees){
            System.out.println(e + "\n");
        }
    }

    public Employee findEmployee(String name){
        for (Employee e : employees){
            if (e.getEmployeeName().equalsIgnoreCase(name)){
                return e;
            }
        }
        return null;
    }
    
}
