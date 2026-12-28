import java.io.*;
import java.util.Scanner;
public class exception_final{
    static void checkage(int age) throws Exception{
        if(age < 18){
                throw new Exception("Not eligible to vote");
                
        }
        System.out.println("Eligible to vote"); 
    
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age:");
        int age = sc.nextInt();
        try{
            checkage(age);
        }
       
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }

}
