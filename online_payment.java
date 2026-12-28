import java.util.Scanner;

abstract class Payment {

    double amount;

    // Constructor
    Payment(double amount) {
        this.amount = amount;
    }

    // Abstract method
    abstract void pay();
}

class UPIPayment extends Payment {

    UPIPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("\nUPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using UPI");
    }
}

class CreditCard extends Payment {

    CreditCard(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("\nCredit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Credit Card");
    }
}

class CashPayment extends Payment {

    CashPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("\nCash Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Cash");
    }
}

class online_payment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Payment p;

        // UPI Payment
        System.out.print("Enter UPI Amount: ");
        double a1 = sc.nextDouble();

        p = new UPIPayment(a1);
        p.pay();

        // Credit Card Payment
        System.out.print("\nEnter Credit Card Amount: ");
        double a2 = sc.nextDouble();

        p = new CreditCard(a2);
        p.pay();

        // Cash Payment
        System.out.print("\nEnter Cash Amount: ");
        double a3 = sc.nextDouble();

        p = new CashPayment(a3);
        p.pay();

        sc.close();
    }
}