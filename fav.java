import java.util.Scanner;
class scanner{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your favorite color:");
        String color = sc.nextLine();
        
        System.out.println("Enter your favorite food:");
        String food = sc.nextLine();

        System.out.println("My favorite color is " +color);
        System.out.println("My favorite food is " +food);

    }
}