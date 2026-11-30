//class for student
class Student {
    String name;
    int marks;

    //constructor👇
    public Student(String student_name,int student_marks){
        this.name= student_name;
        this.marks= student_marks;

    }
    void display(){
        System.out.println("name:"+name );
        System.out.println("marks:"+marks );
    }
// class for calculator
}
class Calculator{
    int add(int a, int b){

        return a+b;


    }
}


// main class
public class Main{
    public static void main(String[] args){
//        Student s1 = new Student();
//
//        s1.name="shreyas";
//        s1.marks=43;
//        s1.display();
        Student s1= new Student("shreyas",97);
        s1.display();
        Student s2= new Student("swapnil",88);
        s2.display();
        Student s3= new Student("ram ",90);
        s3.display();



        Calculator s4 = new Calculator();

        int result=s4.add(20,30);
        System.out.println(result);

    }
}


