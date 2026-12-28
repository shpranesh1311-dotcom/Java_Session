interface Student {
    void studying();
}

interface Employee {
    void working();
}

class Person implements Student, Employee {

    public void studying() {
        System.out.println("Student is studying");
    }

    public void working() {
        System.out.println("Employee is working");
    }
}

public class occupasion {
    public static void main(String[] args) {

        Person obj = new Person();

        obj.studying();
        obj.working();
    }
}
