package LinearSearch;
import java.util.Scanner;

public class minElement {

    static int minimumElement(int[]arr){
        int min=arr[0];

        for(int i=1;i<arr.length;i++){
            if(min>arr[i]){
                min=arr[i];
            }
        }
        return min;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = new int[5];
        System.out.print("Enter the elements of array:");
        for(int i = 0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        int ans=minimumElement(arr);
        System.out.println("Minimum Element is:" + ans);
        sc.close();
    }
}
