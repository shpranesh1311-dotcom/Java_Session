
import java.util.Scanner;

class InsufficientException extends Exception {
    InsufficientException(String message) {
        super(message);
    }
}

public class exception3 {

    static void get_balance(double withdrawal, double balance) throws InsufficientException {

        if (withdrawal > balance || withdrawal <= 0) {
            throw new InsufficientException("Invalid Withdrawal");
        }

        balance = balance - withdrawal;

        System.out.println("Withdrawal Amount: " + withdrawal);
        System.out.println("Balance Amount: " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;

        System.out.print("Enter withdrawal amount: ");
        double withdrawal = sc.nextDouble();

        try {
            get_balance(withdrawal, balance);
        }
        catch (InsufficientException e) {
            System.out.println(e.getMessage());
        }
    }
}
