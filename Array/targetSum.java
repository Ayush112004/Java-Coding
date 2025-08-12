public class targetSum{
    public static void main(String[] args) {
        int[]arr={4,6,3,5,8,2};
        int target =7;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println("Target sum found at indices: " + i + ","+j);
                }
            }
        }
    }
}