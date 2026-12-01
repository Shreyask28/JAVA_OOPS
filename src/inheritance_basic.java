class Employee {

    String name;
    int employeeId;
    double salary;

    Employee() {
        // Default initialization
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {

    String department;

    void displayDepartment() {
        System.out.println("Department: " + department);
    }
}

public class inheritance_basic {

    public static void main(String[] args) {

        Manager m1 = new Manager();

        m1.name = "Shreyas";
        m1.employeeId = 97;
        m1.salary = 50000;
        m1.department = "IT";

        m1.displayDetails();
        m1.displayDepartment();
    }
}