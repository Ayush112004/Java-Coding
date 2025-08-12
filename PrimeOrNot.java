import java.util.*;
public class PrimeOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int init=2;
        while(init*init<=num){
            if(num%init==0){
                System.out.println("Not Prime number");
                return;
            }
            init++;

        }
        System.out.println("Prime number");
        sc.close();
    }
}
