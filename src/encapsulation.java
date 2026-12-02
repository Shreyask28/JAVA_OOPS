class Student1{

    private String name;
    private int marks;


    //setter
    public void setMarks(int marks){
        this.marks =marks;

    }

    //getter
    public int getMarks(){
        return marks;
    }

}


public class encapsulation {

    public static void main(String[] args){
        Student1 s1= new Student1();

        s1.setMarks(95);
        System.out.println(s1.getMarks());


    }
}
