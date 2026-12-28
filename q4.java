import java.util.Scanner;

class Employee {
    protected String name;
    protected double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {

    Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary * 1.20;
    }
}

class Intern extends Employee {

    Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary * 0.50;
    }
}

public class q4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        Employee[] employees = new Employee[N];

        double total = 0.0;

        for (int i = 0; i < N; i++) {

            String type = sc.next();
            String name = sc.next();
            double salary = sc.nextDouble();

            if (type.equals("E")) {
                employees[i] = new Employee(name, salary);
            }
            else if (type.equals("M")) {
                employees[i] = new Manager(name, salary);
            }
            else if (type.equals("I")) {
                employees[i] = new Intern(name, salary);
            }
        }

        for (int i = 0; i < N; i++) {

            double s = employees[i].calculateSalary();

            System.out.printf("%s %.2f%n",
                    employees[i].name, s);

            total += s;
        }

        System.out.printf("Total %.2f%n", total);

        sc.close();
    }
}
