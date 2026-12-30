import java.util.*;
class Employee implements Comparable<Employee>{
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary){
        this.id = id;
        this.name=name;
        this.salary=salary;
    }
    public int compareTo(Employee s){
        return this.salary - s.salary;
    }
}

public class comparable2{
    public static void main(String[] args){
        ArrayList<Employee> std = new ArrayList<>();
        std.add(new Employee(101,"Abc",9700));
        std.add(new Employee(102,"Pqr",9600));
        std.add(new Employee(103,"Uvw",9000));
        std.add(new Employee(104,"Xyz",10000));

        Collections.sort(std);
        System.out.println("Employee sorted according to their salary");
        for (Employee s:std){
            System.out.println(s.id+" "+s.name+" "+s.salary);

        }

    }
}