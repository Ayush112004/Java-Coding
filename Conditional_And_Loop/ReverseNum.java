import java.util.Scanner;

public class ReverseNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number= sc.nextInt();
        int ans=0;

        // while(number>0){
        //     int rem = number%10;
        //     System.out.print(rem);
        //     number = number/10;
        // }

        while(number>0){
            int rem = number%10;
            number = number/10;

            ans = (ans*10)+rem;
        }
        System.out.println(ans);
    }
}
