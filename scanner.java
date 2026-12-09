import java.util.Scanner;
class scanner{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name:");
        String name = sc.nextLine();
        System.out.print("Enter your age:");
        int age = sc.nextInt();
        System.out.print("Enter your mark:");
        int mark = sc.nextInt();
        System.out.println(name);
        System.out.println(age);
        System.out.println(mark);
        

    }
}