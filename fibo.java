// public class fibo {
//     static int fib(int n){
//         if(n<3){
//             return n;
//         }
//         return fib(n-1)+fib(n-2)+(n-3);
//     }
//     public static void main(String[] args) {
//         int ans=fib(10);
//         System.out.println(ans);
//     }
// }

import java.util.*;
class fibo{
static int f(int n, int[] dp){
    if(n<=1) return n;
    
    if(dp[n]!= -1) return dp[n];
    return dp[n]= f(n-1,dp) + f(n-2,dp)+f(n-3,dp);
}


public static void main(String args[]) {

  int n=10;
  int dp[]=new int[n+1];
  Arrays.fill(dp,-1);
  System.out.println(f(n,dp));
  
}
}