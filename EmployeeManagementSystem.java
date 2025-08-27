package Mini_Project;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}

public class EmployeeManagementSystem {
    private static List<Employee> employees = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    // Some initial employee data
    static {
        employees.add(new Employee(1, "Arjun", "IT", 50000));
        employees.add(new Employee(2, "Meena", "HR", 40000));
        employees.add(new Employee(3, "Karthik", "Finance", 55000));
        employees.add(new Employee(4, "Priya", "IT", 60000));
        employees.add(new Employee(5, "Vikram", "Marketing", 45000));
    }

    public static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        
        boolean exists = employees.stream().anyMatch(e -> e.id == id);
        if (exists) {
            System.out.println(" Employee ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String department = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        employees.add(new Employee(id, name, department, salary));
        System.out.println(" Employee Added Successfully!");
    }

    public static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees available.");
        } else {
            System.out.printf("%-5s %-15s %-15s %-10s%n", "ID", "Name", "Department", "Salary");
            System.out.println("------------------------------------------------------");
            for (Employee e : employees) {
                System.out.printf("%-5d %-15s %-15s %-10.2f%n", e.id, e.name, e.department, e.salary);
            }
        }
    }

    public static void searchEmployee() {
        System.out.print("Enter Employee Name to Search: ");
        sc.nextLine(); // consume newline
        String name = sc.nextLine();

        List<Employee> result = employees.stream()
                .filter(e -> e.name.equalsIgnoreCase(name))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println(" Employee Not Found!\n");
        } else {
            for (Employee e : result) {
                System.out.printf(" Found: ID=%d, Name=%s, Dept=%s, Salary=%.2f%n",
                        e.id, e.name, e.department, e.salary);
            }
        }
    }

    public static void deleteEmployee() {
        System.out.print("Enter Employee ID to Delete: ");
        int id = sc.nextInt();

        boolean removed = employees.removeIf(e -> e.id == id);

        if (removed) {
            System.out.println(" Employee Deleted!");
        } else {
            System.out.println(" Employee Not Found!");
        }
    }

    public static void sortEmployees() {
        System.out.println("Sort by: 1.ID  2.Name  3.Salary");
        int choice = sc.nextInt();

        List<Employee> sortedList = null;
        switch (choice) {
            case 1:
                sortedList = employees.stream().sorted(Comparator.comparingInt(e -> e.id)).collect(Collectors.toList());
                break;
            case 2:
                sortedList = employees.stream().sorted(Comparator.comparing(e -> e.name)).collect(Collectors.toList());
                break;
            case 3:
                sortedList = employees.stream().sorted(Comparator.comparingDouble(e -> e.salary)).collect(Collectors.toList());
                break;
            default:
                System.out.println(" Invalid Choice!");
                return;
        }

        for (Employee e : sortedList) {
            System.out.printf("%-5d %-15s %-15s %-10.2f%n", e.id, e.name, e.department, e.salary);
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("===== Employee Menu =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Sort Employees");
            System.out.println("6. Exit");
            System.out.print("Choose Option: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    searchEmployee();
                    break;
                case 4:
                    deleteEmployee();
                    break;
                case 5:
                    sortEmployees();
                    break;
                case 6:
                    System.out.println(" Exiting Employee System...");
                    return;
                default:
                    System.out.println(" Invalid Choice!");
            }
        }
    }
}




