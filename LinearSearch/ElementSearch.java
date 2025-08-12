package LinearSearch;

import java.util.Scanner;
public class ElementSearch {
    static void searchElement(int[]arr,int key){
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]==key){
        //         System.out.println("Element found at index:" + i);
        //     }
            
        // }

        for(int element:arr){
            if(element==key){
                System.out.println("Element found at index:" + element);
            }
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[]arr = new int[5];
        System.out.print("Enter the elements of the array:");

        for(int i =0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the element to be find:");
        int key= sc.nextInt();

        searchElement(arr,key);
        sc.close();
    }
}
