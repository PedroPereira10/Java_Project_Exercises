package model;
public class Employee {


    private int employeeId;
    private String employeeName;
    private int employeeAge;
    private double employeeSalary;
    private String employeePosition;

    public Employee(){

    }


    // Constructor
    public Employee(int id, String name, int age, double salary, String position) {
        this.employeeId = id;
        this.employeeName = name;
        this.employeeAge = age;
        this.employeeSalary = salary;
        this.employeePosition = position;
    }

    //Getters

    public int getEmployeeId(){
        return employeeId;
    }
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

    // Setters

    public void setEmployeeId(int employeeId){
        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName){
        this.employeeName = employeeName;
    }

    public void setEmployeeAge(int employeeAge){
        this.employeeAge = employeeAge;
    }

    public void setEmployeeSalary(double employeeSalary){
        this.employeeSalary = employeeSalary;
    }

    public void setEmployeePosition(String employeePosition){
        this.employeePosition = employeePosition;
    }

    @Override
    public String toString(){
        return employeeName + " | " 
        + employeeAge + " years old | " 
        + employeeSalary + " $ | " 
        + employeePosition;
    }

    
}
