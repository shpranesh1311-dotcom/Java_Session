import java.util.Scanner;
class add_three_dim_arr{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter columns: ");
        int cols = sc.nextInt();
         
        int[][] arr1 = new int[rows][cols];
        System.out.println("Enter first matrix:");
        for (int i=0; i<rows; i++){
            for(int j=0;j<cols;j++){
                arr1[i][j] = sc.nextInt();
            }
            
        }
        int[][] arr2 = new int[rows][cols];
        System.out.println("Enter second matrix:");
        for (int i=0; i<rows; i++){
            for(int j=0;j<cols;j++){
                arr2[i][j] = sc.nextInt();
            }
            
        }

        int[][] arr3 = new int[rows][cols];
        for (int i=0; i<rows; i++){
            for(int j=0;j<cols;j++){
                arr3[i][j] = arr1[i][j]+arr2[i][j];
            }
        }
        System.out.println("The added arrays are:");
        for (int i=0; i<rows; i++){
            for(int j=0;j<cols;j++){
                System.out.print(arr3[i][j] + " ");
            }
            System.out.println();
        }
    }
}