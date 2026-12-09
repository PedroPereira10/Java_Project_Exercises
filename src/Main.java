public class Main {
    public static void main(String[] args){
        EmployeeManager manager = new EmployeeManager();
        manager.addEmployee("Pedro", 26, 72000, "Developer");
        manager.addEmployee("Jenny", 25, 70000, "Marketing");

        System.out.println("-------------All Employees ------------ \n");

        manager.displayEmployees();

        System.out.println("\n -------- Search Employee -----------\n");

        Employee found = manager.findEmployee("Pedro");

        if(found != null){
            System.out.println(found);
        }
        else {
            System.out.println("Employee not found");
            return;
        }

        System.out.println("\n ----------Remove Employee -------------- \n");

        boolean removed = manager.removeEmployee("Pedro");
        System.out.println(removed ? "Employe removed" : "Employee not found");

        System.out.println("\n ---------- Update Employee List ------------ \n");
        manager.displayEmployees();
    }
    
}
