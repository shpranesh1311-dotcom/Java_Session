import java.io.*;
import java.util.Scanner;
public class exception_final{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int age  = sc.nextInt();
        System.out.println("Enter your age:");
        try{
            if(age < 18){
                throw new Exception("Not eligible to vote");
                
            }
            System.out.println("Eligible to vote");
           
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Condition checked for the voting process");
        }
        System.out.println("Program completed"); 
    }

}
