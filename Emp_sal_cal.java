import java.util.Scanner;

class Employee {

    String employeeName;

    Employee(String name) {
        employeeName = name;
    }

    void calculateSalary() {
        System.out.println("Salary Calculation");
    }
}

class FullTimeEmployee extends Employee {

    double basicSalary, bonus;

    FullTimeEmployee(String name, double salary, double bonus) {
        super(name);
        basicSalary = salary;
        this.bonus = bonus;
    }

    @Override
    void calculateSalary() {
        double total = basicSalary + bonus;

        System.out.println("\nEmployee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + total);
    }
}

class PartTimeEmployee extends Employee {

    double hoursWorked, hourlyRate;

    PartTimeEmployee(String name, double hours, double rate) {
        super(name);
        hoursWorked = hours;
        hourlyRate = rate;
    }

    @Override
    void calculateSalary() {
        double total = hoursWorked * hourlyRate;

        System.out.println("\nEmployee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + total);
    }
}

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee e;

        // Full Time Employee
        System.out.println("Enter Full Time Employee Details:");

        System.out.print("Enter Name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter Bonus: ");
        double bonus = sc.nextDouble();

        e = new FullTimeEmployee(name1, salary, bonus);
        e.calculateSalary();

        sc.nextLine();

        // Part Time Employee
        System.out.println("\nEnter Part Time Employee Details:");

        System.out.print("Enter Name: ");
        String name2 = sc.nextLine();

        System.out.print("Enter Hours Worked: ");
        double hours = sc.nextDouble();

        System.out.print("Enter Hourly Rate: ");
        double rate = sc.nextDouble();

        e = new PartTimeEmployee(name2, hours, rate);
        e.calculateSalary();

        sc.close();
    }
}