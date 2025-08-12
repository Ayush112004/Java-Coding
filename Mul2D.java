import java.util.Arrays;
import java.util.Scanner;

public class Mul2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows of A martix A:");
        int rowA=sc.nextInt();
        System.out.print("Enter the column of matrix A:");
        int colA=sc.nextInt();
        System.out.print("Enter the row of matrix B:");
        int rowB = sc.nextInt();
        System.out.println("Enter the column of matrix B:");
        int colB = sc.nextInt();
        if(colA!=rowB){
            return;
        }
        int[][] arr = new int[rowA][colA];
        int[][] arr2 = new int[rowB][colB];
        int [][] arr3 = new int [colA][rowB];
        System.out.println("Enter the elements of A martix:");

        for(rowA=0;rowA<arr.length;rowA++){
            for(colA=0;colA<arr[rowA].length;colA++){
                arr[rowA][colA]=sc.nextInt();
            }
        }

        System.out.println("Enter the elements of B matrix:");
        for(rowB=0;rowB<arr.length;rowB++){
            for(colB=0;colB<arr[rowB].length;colB++){
                arr[rowB][colB]=sc.nextInt();
            }
        }

        for(int i=0;i<rowA;i++){
            for(int j=0;j<colB;j++){
                arr3[i][j]=0;
                for(int k=0;k<rowA;k++){
                    arr3[i][j]+=arr[i][k]+arr2[k][j];
                }
            }
        }
        System.out.println(Arrays.toString(arr3));
    }
}
