package service;

import java.util.HashMap;

import model.Employee;


public class EmployeeManager {

    private HashMap<Integer, Employee> employees = new HashMap<>();
    private int nextId = 1;
    private EmployeeStorage storage = new EmployeeStorage();

    public EmployeeManager(){
        employees = storage.loadEmployees();

        for(int id: employees.keySet() ){
            if(id >= nextId){
                nextId = id + 1;
            }
        }

        System.out.println(employees.size() + " Employee(s) loaded \n");
    }


    public boolean addEmployee(String name, int age, double salary, String position){
        if( name == null || name.isBlank() || age <= 0 || salary < 0) {
            return false;
        }
        Employee employee = new Employee(nextId, name, age, salary, position);
        employees.put(nextId, employee);
        nextId ++;

        storage.saveEmployees(employees);
        return true;


    }

    public boolean removeEmployee(int id){
    Employee removed = employees.remove(id);
    return removed != null;
   }

    public void displayEmployees(){
        if (employees.isEmpty()){
            System.out.println("No employees to display");
            return;
        }

        for(Employee e: employees.values()){
            System.out.println(e + "\n");
        }
    }

    public Employee findEmployee(int id) {
        return employees.get(id);
    }

    public int getLastEmployeeId() {
        
        return nextId - 1;
    }

    public int getEmployeeCount() {
    return employees.size();
}
}
