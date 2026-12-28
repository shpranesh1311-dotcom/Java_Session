import java.util.Scanner;

public class EmployeeSalary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            double basic = 0, bonus = 0;

            try {
                System.out.print("Enter Basic Salary: ");
                basic = sc.nextDouble();

                System.out.print("Enter Bonus: ");
                bonus = sc.nextDouble();

            } catch (Exception e) {
                System.out.println("Inner Catch: Invalid numeric input!");
            }

            double total = basic + bonus;

            System.out.println("\nEmployee Details");
            System.out.println("Name: " + name);
            System.out.println("ID: " + id);
            System.out.println("Basic Salary: " + basic);
            System.out.println("Bonus: " + bonus);
            System.out.println("Final Salary: " + total);

        } catch (Exception e) {
            System.out.println("Outer Catch: Invalid employee details!");
        }

        sc.close();
    }
}