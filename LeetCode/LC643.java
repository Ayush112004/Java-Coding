package LeetCode;

public class LC643 {
    // static double findMaxAverage(int[] nums, int k) {
        
    //     double maxAvg=0;
    //     for(int i=0;i<=nums.length-k;i++){
    //         double currentSum=0f;
    //         for(int j=i;j<i+k;j++){
    //             currentSum+=nums[j];
                

    //         }
    //         currentSum=currentSum/k;

    //             maxAvg=Math.max(currentSum,maxAvg);

    //     }
    //     return maxAvg;
    // }

    static double findMaxAverage(int[]nums,int k){
        int currentSum=0;
        for(int i=0;i<k;i++){
            currentSum+=nums[i];
        }
        int maxSum=currentSum;

        for(int i=k;i<nums.length;i++){
            currentSum+=nums[i]-nums[i-k];
            maxSum=Math.max(maxSum,currentSum);
        }
        return maxSum/k;
        
    }
    public static void main(String[] args) {
        int[]nums={4433,-7832,-5068,4009,2830,6544,-6119,-7126,-780,-4254,-8249,-9168,9492,402,5789,6808,8953,5810,-7353,7933,4766,5182,-3230,-1989,5786,6922,-4646,4415,-9906,807,-6373,3370,2604,8751,-9173,-2668,-6876,9500,3465,-1900,4134,-1758,-1453,-5201,-9825,4469,-1999,-1108,1836,3923,6796,-5252,9863,-5997,-3251,9596,-3404,-540,2826,-1737,3341,-3623,-9885,2603,-5782,8174,2710,6504,-4128};
        int k=56;
        double ans = findMaxAverage(nums, k);
        System.out.println(ans);
    }
}
