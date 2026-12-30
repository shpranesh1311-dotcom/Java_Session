import java.util.*;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

class NameComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

public class comparator {
    public static void main(String[] args) {

        ArrayList<Student> std = new ArrayList<>();

        std.add(new Student(101, "Abc", 97));
        std.add(new Student(102, "Pqr", 96));
        std.add(new Student(103, "Uvw", 90));
        std.add(new Student(104, "Xyz", 100));

        Collections.sort(std, new NameComparator());

        System.out.println("Students sorted according to their names");

        for (Student s : std) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}