package LinearSearch;

import java.util.Scanner;

public class minElementIn2D {

    static int minElement(int[][]arr){
        int min=Integer.MAX_VALUE;

        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                if(arr[row][col]<min){
                    min=arr[row][col];
                }
            }
        }
        return min;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int [4][4];
        System.out.print("Enter the elements of the array:");
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                arr[row][col]=sc.nextInt();
            }
        }

        int ans = minElement(arr);
        System.out.println(ans);
        sc.close();
    }
}
