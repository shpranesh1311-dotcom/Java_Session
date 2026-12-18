import java.util.Scanner;
class bank{

    String name;
    long acc_no;
    double bal;
    
    void details(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        name = sc.nextLine();
        System.out.println("Enter your account no:");
        acc_no = sc.nextLong();
        System.out.println("Enter your basic balance:");
        bal  = sc.nextDouble();
    }

    void display(){
        System.out.println("Name:" +name);
        System.out.println("Account No:" +acc_no);
        System.out.println("Basic Balance:" +bal);

    }
     
    public static void main(String[] args){
        bank b1 = new bank();
        b1.details();
        b1.display();


    }
        
    
}
