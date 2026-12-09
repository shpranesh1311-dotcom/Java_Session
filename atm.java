import java.util.Scanner;
class atm{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your choice:\n1. Check Balance\n2. Withdraw Cash\n3. Deposit Cash\n4. Change Pin");
        int choice = sc.nextInt();
        int balance = 10000;
        switch(choice){
            case 1:
                System.out.println("Balance:"+balance);
                break;
            case 2:
                System.out.println("Enter Amount to Withdraw:");
                int withdraw = sc.nextInt();
                if(withdraw <= balance){
                    balance = balance - withdraw;
                    System.out.println("Amount Withdrawn:"+withdraw);
                    System.out.println("Remaining Balance:"+balance);
                }
                else{
                    System.out.println("Insufficient Balance");
                }
                break;
            case 3:
                System.out.println("Enter Amount to Deposit:");
                int deposit = sc.nextInt();
                balance = balance + deposit;
                System.out.println("Amount Deposited:"+deposit);
                System.out.println("New Balance:"+balance);
                break;
            case 4:
                System.out.println("Enter New Pin:");
                int newPin = sc.nextInt();
                System.out.println("Pin Changed Successfully");
                break;
            default:
                System.out.println("Invalid Choice");
                break;

        }
        sc.close();
    }
}