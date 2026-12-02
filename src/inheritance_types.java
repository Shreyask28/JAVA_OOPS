//parent class
class Employee1 {
    String name;
    int employeeId;
    double salary;

    Employee1(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }
}

//child class
//single inheritance
class Manager1 extends Employee1 {
    String department;

    Manager1(String name, int employeeId, double salary, String department) {
        super(name, employeeId, salary);
        this.department = department;
    }

    void displayDepartment() {
        System.out.println("Department: " + department);
    }
}

//child class inherits Manager1
//multilevel inheritance
class SeniorManager extends Manager1 {
    String region;

    SeniorManager(String name, int employeeId, double salary,
                  String department, String region) {

        super(name, employeeId, salary, department);
        this.region = region;
    }

    void displayRegion() {
        System.out.println("Region: " + region);
    }
}

//child class inherits Employee1
//hierarchical inheritance
class Developer extends Employee1 {
    String programmingLanguage;

    Developer(String name, int employeeId, double salary,
              String programmingLanguage) {

        super(name, employeeId, salary);
        this.programmingLanguage = programmingLanguage;
    }

    void displayLanguage() {
        System.out.println("Language: " + programmingLanguage);
    }
}

//public class
public class inheritance_types {
    public static void main(String[] args) {

        Manager1 m1 = new Manager1(
                "Shreyas", 101, 80000, "Engineering"
        );

        System.out.println("----- Manager Details -----");
        m1.displayDetails();
        m1.displayDepartment();


        Developer d1 = new Developer(
                "Swapnil", 102, 60000, "Java"
        );

        System.out.println("\n----- Developer Details -----");
        d1.displayDetails();
        d1.displayLanguage();


        SeniorManager s1 = new SeniorManager(
                "Rahul", 103, 100000, "Management", "Asia"
        );

        System.out.println("\n----- Senior Manager Details -----");
        s1.displayDetails();
        s1.displayDepartment();
        s1.displayRegion();
    }
}