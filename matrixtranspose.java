import java.util.Scanner;
class matrixtranspose{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter columns: ");
        int cols = sc.nextInt();
         
        int[][] arr1 = new int[rows][cols];
        System.out.println("Enter matrix elements:");
        for (int i=0; i<rows; i++){
            for(int j=0;j<cols;j++){
                arr1[i][j] = sc.nextInt();
            }
            
        }
        System.out.println("Transposed Matrix");
         for (int i=0; i<cols; i++){
            for(int j=0;j<rows;j++){
                System.out.print(arr1[j][i] + " "); 
            }
            System.out.println();
        }

    }
}