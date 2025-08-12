import java.util.*;
public class PrintArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows:");
        int row = sc.nextInt();
        System.out.print("Enter the number of column:");
        int col = sc.nextInt();
        int [][] arr = new int[row][col];
        System.out.print("Enter the elemets:");
        for(row=0;row<arr.length;row++){
            for(col=0;col<arr[row].length;col++){
                arr[row][col]=sc.nextInt();
            }
        }

        for(row=0;row<arr.length;row++){
            for(col=0;col<arr[row].length;col++){
                System.out.print(arr[row][col] + ",");
            }
            System.out.println();
        }
        
    }
}
