
import java.util.Scanner;

class Employee {
    String name;
    int salary;

    void getDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        name = sc.next();

        System.out.print("Enter salary: ");
        salary = sc.nextInt();
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Main {
    public static void main(String[] args) {

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.getDetails();
        e2.getDetails();
        e3.getDetails();

        if (e1.salary > e2.salary && e1.salary > e3.salary) {
            e1.display();
        }
        else if (e2.salary > e3.salary) {
            e2.display();
        }
        else {
            e3.display();
        }
    }
}
