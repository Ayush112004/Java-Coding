// public class ConSum{
//     public static void main(String[] args) {
//         int [] arr={2,3,4,1,5};
//         int k=3;
//         int n=arr.length;
//         int maxSum=0;
//         for(int i=0;i<=n-k;i++){
//             int currentSum=0;
//             for(int j=i;j<i+k;j++){
//                 currentSum+=arr[j];
//                 maxSum=Math.max(maxSum, currentSum);
//             }
//         }
//         System.out.println(maxSum);
//     }
// }


public class ConSum{
    public static void main(String[] args) {
        int[]arr={2,3,4,1,5};
        int k=3;
        int maxSum=0;
        int windowSum=0;
        for(int i =0;i<k;i++){
            windowSum += arr[i];
        }
        maxSum=windowSum;
        for(int i=k;i<arr.length;i++){
            windowSum+=arr[i]-arr[i-k];
            maxSum=Math.max(maxSum,windowSum);
        }
        System.out.println(maxSum);
    }
}