import java.util.Scanner;
class scanner{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Age:");
        int age = sc.nextInt();
        if(age>=18){
            System.out.println("You Are Eligible To Vote.");
        }
        else{
            System.out.println("Sorry.....!!! You Are Not Eliglible To Vote.");
        }
        sc.close();
    }
}
