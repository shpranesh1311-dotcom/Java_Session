class Student{
    private int marks=90;
    public void displaymarks(){
        System.out.println("Student mark:" + marks);
    }
}
public class encapsulation_eg2{
    public static void main(String[] args){
        Student s1 = new Student();
        //s1.marks = 80;
        s1.displaymarks();
    }
}
    
