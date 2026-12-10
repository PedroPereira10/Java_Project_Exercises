package model;
public class Employee {

    private String employeeName;
    private int employeeAge;
    private double employeeSalary;
    private String employeePosition;


    // Constructor
    public Employee(String name, int age, double salary, String position) {
        this.employeeName = name;
        this.employeeAge = age;
        this.employeeSalary = salary;
        this.employeePosition = position;
    }

    //Getters
    public String getEmployeeName (){
        return employeeName;
    }

    public int getEmployeeAge() {
        return employeeAge;
    }

    public double getEmployeeSalary() {
        return employeeSalary;
    }

    public String getEmployeePosition() {
        return employeePosition;
    }

    @Override
    public String toString(){
        return employeeName + " | " + employeeAge + " years old | " + employeeSalary + " $ | " + employeePosition;
    }

    
}
