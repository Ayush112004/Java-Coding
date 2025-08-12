public class LinearRecusion {
    static int search(int []arr,int i,int key){
        if(i>arr.length-1){
            return -1;
        }
        if(arr[i]==key){
            return i-1;
        }
        return search(arr, i+1, key);
    }
    public static void main(String[] args) {
        int[]arr={1,4,8,6,3,80,2};
        int ans=search(arr, 0, 2);
        System.out.println(ans);
    }
}