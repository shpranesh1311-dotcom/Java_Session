import java.util.Scanner;
class arrayscanner{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter " + n + " numbers: ");
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("The numbers are:");
        for (int i=0; i<n; i++){
            System.out.println(arr[i]);
        }
        sc.close();
    }

}