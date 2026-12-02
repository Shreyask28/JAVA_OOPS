class Employee2 {
    void work() {
        System.out.println("Employee working");
    }
}

class Developer1 extends Employee2 {
    @Override
    void work() {
        System.out.println("Developer coding");
    }
}

class Manager2 extends Employee2 {
    @Override
    void work() {
        System.out.println("Manager managing");
    }
}






public class ploymorphism {
    public static void main(String[] args) {

        Employee2 e1 = new Developer1();
        Employee2 e2 = new Manager2();

        e1.work();
        e2.work();
    }
}
