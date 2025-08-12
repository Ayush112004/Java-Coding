public class r4 {
    static int fun(int[] arr,int index){
        if(index>arr.length){
            return arr[index];
        }
        int m=fun(arr,index+1);
        int ans=Math.max(fun(arr, index),m);
        return ans;
    }
    public static void main(String[] args) {
        int[]arr={22,34,5,20,6};
        int index=arr.length;
        int ans=fun(arr,index);
        System.out.println(ans);
    }
}
