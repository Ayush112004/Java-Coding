package LinearSearch;

import java.util.Arrays;

public class PrefixSum {

    static void sum(int [] arr,int [] prefixSum){
        prefixSum[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefixSum[i]=prefixSum[i-1]+arr[i];
        }
        System.out.println(Arrays.toString(prefixSum));
    }
    public static void main(String[] args) {
        int arr[] = {10, 20, 10, 5, 15};
        int [] prefixSum= new int[arr.length];
        sum(arr,prefixSum);
    }
}
