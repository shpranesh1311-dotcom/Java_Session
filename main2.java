class Student{
    String name;
}
public class main2 {
    static void change(Student s){
        s.name = "xyz";
    }
    public static void main(String[] args){
        Student s1 = new Student();
        s1.name = "ABC";
        System.out.println("Before :" + s1.name);
        change(s1);
        System.out.println("After :" + s1.name);
    }
    
}
