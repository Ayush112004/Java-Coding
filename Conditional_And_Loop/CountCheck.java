import java.util.Scanner;

public class CountCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        long number = sc.nextLong();

        System.out.println("Enter the number who want to count:");
        int num = sc.nextInt();

        int count=0;

        while(number>0){
            long rem = number%10;
            if(rem==num){
                count++;
            }
            number=number/10;
        }
        System.out.println(count);

    }
}
