import java.util.Scanner;

class Employee {
    // Data members
    String name;
    int empId;
    String designation;

    // Method to accept employee details
    void acceptData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        empId = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter Designation: ");
        designation = sc.nextLine();
    }

    // Method to display employee details
    void displayData() {
        System.out.println("\n--- Employee Details ---");
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + empId);
        System.out.println("Designation: " + designation);
    }

    // Main method
    public static void main(String[] args) {
        Employee e1 = new Employee(); // create object
        e1.acceptData();              // accept details
        e1.displayData();             // display details
    }
}
