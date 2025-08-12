import java.util.Scanner;

public class Sum {

    static int sum(int a,int b){
        return a+b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value of a:");
        int a=sc.nextInt();
        System.out.print("Enter the value of b:");
        int b=sc.nextInt();
        int ans=sum(a, b);
        System.out.println("Sum is:" + ans);
    }
}
