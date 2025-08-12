public class LC34 {
    static int[] findFirstAndLastIndexOfElement(int[]nums,int target){
        int start=-1;
        int end=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                if(start==-1){
                    start=i;
                }
                end=i;

            }
        }
        return new int[]{start,end};
        
    }
    public static void main(String[] args) {
        int[]nums={5,7,7,8,8,10};
        System.out.println(findFirstAndLastIndexOfElement(nums, 6));
    }
}
