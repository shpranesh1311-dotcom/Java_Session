class Bank {

    // Private variables (Encapsulation)
    private String name;
    private int accountNo;
    private double balance;

    // Static variable
    static String bankName;

    // Static block
    static {
        bankName = "SBI Bank";
        System.out.println("Welcome to SBI Bank");
    }

    // Constructor
    Bank(String name, int accountNo, double balance) {
        this.name = name;
        this.accountNo = accountNo;
        this.balance = balance;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public double getBalance() {
        return balance;
    }

    // Setter method
    public void setName(String name) {
        this.name = name;
    }

    // Static method
    static void displayBank() {
        System.out.println("Bank Name: " + bankName);
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    // Check balance method
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Display account details
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Account No: " + accountNo);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {

        // Static method call
        Bank.displayBank();

        // Creating object
        Bank b1 = new Bank("Arun", 101, 5000);

        // Display details
        System.out.println("\nAccount Details:");
        b1.display();

        // Deposit
        System.out.println("\nDeposit:");
        b1.deposit(2000);

        // Withdraw
        System.out.println("\nWithdraw:");
        b1.withdraw(1000);

        // Check balance
        System.out.println("\nBalance:");
        b1.checkBalance();
    }
}