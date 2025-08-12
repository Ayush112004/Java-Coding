import java.util.Arrays;
import java.util.Scanner;

public class PrefixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = new int[5];
        System.out.print("Enter the elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int[]prefix = new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        System.out.print("Enter the number of query:");
        int query = sc.nextInt();
        while(query>=0){
        System.out.println("Enter left and right:");
        int left=sc.nextInt();
        int right=sc.nextInt();
        if(left==0){
            prefix[right];
        }

        }
        // for(int i = 0;i<prefix.length;i++){
        //     System.out.print(prefix[i] + " ");
        // }
    }
}
