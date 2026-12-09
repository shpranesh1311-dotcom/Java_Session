import java.util.Scanner;
class scanner{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Mark:");
        int mark = sc.nextInt();
        if (mark>=35){
            System.out.println("Pass");
            if(mark>=75){
                System.out.println("You have passed with Distinction");
            }
            else{
                System.out.println("You have passed with First Class");
            }
        }
        else{
            System.out.println("Fail");

        }
        sc.close();
    }
}
