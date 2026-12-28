import java.io.*;
public class exception{
    public static void main(String[] args){
        int a = 10;
        int b = 0;
        int arr[] = {1,2,3,4};
        try{
            int c = a / b;
            System.out.println(c);
           
        }
        catch(ArithmeticException e){
            System.out.println("Error");
        }
        try{
             System.out.println(arr[4]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Index invaild");
        }
        System.out.println("Completed");
    }
}