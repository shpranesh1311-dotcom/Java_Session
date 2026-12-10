
import java.util.Scanner;

class menu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("--Menu--");
            System.out.println("1.Home");
            System.out.println("2.Profile");
            System.out.println("3.Settings");
            System.out.println("4.Exit");
            System.out.println("Enter your choice:");

            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("You selected Home");
                    break;
                case 2:
                    System.out.println("You selected Profile");
                    break;
                case 3:
                    System.out.println("You selected Settings");
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice != 0);

        System.out.println("Program exited..");
        sc.close();
    }
}
