import java.util.Scanner;
class maxarray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows: ");
        int r = sc.nextInt();
        System.out.println("Enter columns: ");
        int c = sc.nextInt();
        int[][] arr = new int[r][c];
        System.out.println("Enter matrix elements: ");
        for(int i=0; i<r; i++){
            for(int j=0; j<r; j++){
                arr[i][j] =  sc.nextInt();
            }
        }
        int max = arr[0][0];
        for (int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(arr[i][j] > max){
                    max = arr[i][j];
                }
            }
        }
        int max2 = arr[0][0];
         for (int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(arr[i][j] > max2 && arr[i][j] < max){
                    max2 = arr[i][j];
                }
            }
        }
        System.out.println("Largest element: "+max);
        System.out.println("Second Largest element: "+max2);
    }
}