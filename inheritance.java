class Collage{
    String collage = "NGP";
    void display(){
        System.out.println(collage);
    }
}
class Student extends Collage{

}
class Teacher extends Collage{

}
public class inheritance{
    public static void main(String[] args){
        Student s = new Student();
        Teacher t =  new Teacher();
        s.display();
        t.display();
    }
}