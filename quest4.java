import java.util.Scanner;

class Employee {
    protected String name;
    protected double baseSalary;

    // Parameterized constructor
    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Method to calculate salary
    public double calculateSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {

    Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }

    // Overriding calculateSalary()
    @Override
    public double calculateSalary() {
        return baseSalary * 1.20;
    }
}

class Intern extends Employee {

    Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    // Overriding calculateSalary()
    @Override
    public double calculateSalary() {
        return baseSalary * 0.50;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        Employee[] employees = new Employee[N];

        double totalPayroll = 0;

        for (int i = 0; i < N; i++) {

            String type = sc.next();
            String name = sc.next();
            double salary = sc.nextDouble();

            if (type.equals("Manager")) {
                employees[i] = new Manager(name, salary);
            }
            else if (type.equals("Intern")) {
                employees[i] = new Intern(name, salary);
            }
        }

        System.out.println("Employee Salaries:");

        for (int i = 0; i < N; i++) {

            double salary = employees[i].calculateSalary();

            System.out.printf("%s: %.2f%n",
                    employees[i].name, salary);

            totalPayroll += salary;
        }

        System.out.printf("Total Payroll: %.2f%n", totalPayroll);

        sc.close();
    }
}