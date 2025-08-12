import java.util.Scanner;

public class Sample3 {
    static int minimumDist(int N,int C,int[]A){
        int  minDist=0;
        int prefixSum=A[0];
        for(int i=1;i<A.length;i++){
            prefixSum=prefixSum+A[i];
            minDist=Math.min(prefixSum, minDist);
        }
        return minDist;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the no. of people:");
        int N=sc.nextInt();
        System.out.println("Enter the capacity:");
        int C=sc.nextInt();
        int[]A=new int[N];
        for(int i=0;i<N;i++){
            A[i]=sc.nextInt();
        }
        int ans=minimumDist(N, C,A);
        System.out.println(ans);
        sc.close();
    }
}
