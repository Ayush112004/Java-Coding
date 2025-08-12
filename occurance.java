public class occurance {
    static int search(int[]arr,int idx,int x){
        if(idx<0){
            return 0;
        }
        if(arr[idx]==x){
            return idx;
        }
        return search(arr, idx-1, x);

               
        
    }
    public static void main(String[] args) {
        int [] arr ={1,3,6,1,0,8,3,1,6,1,4};
        System.out.println(search(arr,0, 3));

    }
}
