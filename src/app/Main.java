
package app;

import model.Employee;
import service.EmployeeManager;
import java.util.Scanner;

public class Main {

    public static void clearTerminal() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void pause(Scanner scanner) {
        System.out.println("\nPress ENTER to continue...");
        scanner.nextLine();
        clearTerminal();
    }

    public static void main(String[] args) {

        EmployeeManager manager = new EmployeeManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("Welcome to the FEE" + "\n");


            System.out.println("=======================");
            System.out.println(" EMPLOYEE MANAGEMENT ");
            System.out.println("=======================" + "\n");

            System.out.print("Total Employees: " + manager.getEmployeeCount() + "\n");

            System.out.println("\n1. Add an Employee");
            System.out.println("2. Remove an Employee");
            System.out.println("3. Find an Employee");
            System.out.println("4. Display All Employees");
            System.out.println("0. Exit");

            System.out.print("\nChoose an option: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                clearTerminal();
                System.out.println("Invalid input! Please enter a number.\n");
                continue;
            }

            switch (choice) {

                case 1:
                    clearTerminal();

                    System.out.println("=== ADD EMPLOYEE ===\n");

                    System.out.print("Employee name: ");
                    String name = scanner.nextLine();

                    System.out.print("Employee age: ");
                    int age;
                    try {
                        age = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age!");
                        pause(scanner);
                        continue;
                    }

                    System.out.print("Employee position: ");
                    String position = scanner.nextLine();

                    System.out.print("Employee salary: ");
                    double salary;
                    try {
                        salary = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid salary!");
                        pause(scanner);
                        continue;
                    }

                    boolean added = manager.addEmployee(
                        name, age, salary, position
                    );

                    if (added) {
                        System.out.println(
                        "\nEmployee added successfully! ID: "
                        + manager.getLastEmployeeId()
                    );
                    } else {
                        System.out.println("\nInvalid employee information!");
                    }

                    pause(scanner);
                    break;

                
                case 2:
                    clearTerminal();

                    System.out.println("=== REMOVE EMPLOYEE ===\n");

                    System.out.print("Employee ID: ");

                    try {
                        int id = Integer.parseInt(scanner.nextLine());

                        boolean removed = manager.removeEmployee(id);

                        System.out.println(
                            removed
                                ? "\nEmployee removed successfully!"
                                : "\nEmployee not found!"
                        );

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID!");
                    }

                    pause(scanner);
                    break;


                case 3:
                    clearTerminal();

                    System.out.println("=== FIND EMPLOYEE ===\n");

                    System.out.print("Employee ID: ");

                    try {
                        int id = Integer.parseInt(scanner.nextLine());

                        Employee found = manager.findEmployee(id);

                        if (found != null) {
                            System.out.println("\nEmployee found:");
                            System.out.println(found);
                        } else {
                            System.out.println("\nEmployee not found!");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID!");
                    }

                    pause(scanner);
                    break;


                    case 4:
                        clearTerminal();

                        System.out.println("=== ALL EMPLOYEES ===\n");

                        manager.displayEmployees();

                        pause(scanner);
                        break;

                    case 0:
                        clearTerminal();
                        System.out.println("Goodbye!");
                        scanner.close();
                        return;

                    default:
                        clearTerminal();
                        System.out.println("Invalid option!");
                        pause(scanner);
                        break;
            }
        }
    }
}
