import java.util.Scanner;
class scanner{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Age:");
        int age = sc.nextInt();
        
        System.out.println("Enter Your Citizenship");
        String citizenship = sc.next();
        if(age>=18){
            System.out.println("Eligible");
            if(citizenship.equals("India")){
                System.out.println("Eligible to vote");
            }
            else{
                System.out.println("You're not the citizen of India and not eligible to vote");
            }
        }
        else{
            System.out.println("Not eligible to vote");
        }

    }
}
