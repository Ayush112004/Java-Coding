package LinearSearch;

// public class LC1295{

//     static int EvenCheck(int [] nums){
//         int count=0;
//         for(int i=0;i<nums.length;i++){
//             int num=nums[i];
//             int digit=0;
//             while(num>0){
//                 digit++;
//                 num=num/10;
//             }
//             if(digit%2==0){
//                 count++;
//             }
//         }
//         return count;
//     }
//     public static void main(String[] args) {
//         int[]nums = {12,345,2,6,7896};
//         int ans=EvenCheck(nums);
//         System.out.println(ans);
//     }
// }


public class LC1295{

    static int EvenCheck(int []nums){
        int count=0;
        for(int i=0;i<nums.length;i++){
            int digit =(int)Math.log10(nums[i])+1;
            if(digit%2==0){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[]nums = {12,345,2,6,7896};
        int ans=EvenCheck(nums);
        System.out.println(ans);
    }
}