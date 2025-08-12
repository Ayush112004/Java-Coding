import java.util.*;
public class ArrayOper{

    static void addAtEnd(int[]arr,int num){
        System.out.println(Arrays.toString(arr));
        arr = Arrays.copyOf(arr, arr.length + 1);
        arr[arr.length-1]=num;
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int[]arr={1,2,5};
        addAtEnd(arr, 4);
    }
}
