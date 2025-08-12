import java.util.Arrays;

public class TwoSum {
    static int[] twoSum(int[]nums,int target){
        for(int i=0;i<nums.length;i++){
            for(int j=1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{0,0};


    }
    public static void main(String[] args) {
        int [] nums={3,2,4};
        int target=6;
        System.out.println(Arrays.toString(twoSum(nums,target)));
    }
}
