import java.util.*;
class hashset{
    public static void main(String[] args){
        HashSet<String> course = new HashSet<>();
        course.add("Java");
        course.add("Python");
        course.add("DBMS");
        course.add("R programming");

        System.out.println(course);
        System.out.println("Does Python course available?: "+course.contains("Python"));
        course.remove("DBMS");
        System.out.println(course);
        System.out.println("course count:"+course.size());

        
    }
}