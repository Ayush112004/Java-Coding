import java.util.HashMap;

public class LC560 {
    static int subArraySum(int[]nums,int k){
        int[]preSum = new int[nums.length];
        for(int i=1;i<nums.length;i++){
            preSum[i]+=preSum[i-1]+nums[i-1];
        } 
        HashMap<Integer,Integer> map = new HashMap<>();
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(preSum[i]-k)){
                count+=map.get(preSum[i]-k);
            }
            map.put(preSum[i],map.getOrDefault(preSum[i],0)+1);
        }
        return count;
    }
    public static void main(String[] args) {
        int[]nums = {1,1,1};
        int  k = 2;
        System.out.println(subArraySum(nums, k));
    }
}
