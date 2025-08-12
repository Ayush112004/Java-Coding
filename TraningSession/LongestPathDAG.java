import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class LongestPathDAG {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N=sc.nextInt();//node
        int M=sc.nextInt();//edges
        List<List<Integer>>graph=new ArrayList<>();
        for(int i=0;i<=N;i++){
            graph.add(new ArrayList<>());

        }
        int []inDegree=new int[N+1];
        for(int i=0;i<M;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            graph.get(u).add(v);
            inDegree[v]++;
        }
        Queue<Integer>queue=new LinkedList<>();
        for(int i=1;i<=N;i++){
            if(inDegree[i]==0){
                queue.add(i);
            }
        }
        int[]dp=new int[N+1];//dp[i]=length of the longest path ending at i.
        while(!queue.isEmpty()){
            int u=queue.poll();
            for(int v:graph.get(u)){
                dp[v]=Math.max(dp[v],dp[u]+1);
                inDegree[v]--;
                if(inDegree[v]==0){
                    queue.add(v);
                }
            }
        }
        int max=0;
        for(int i=1;i<=N;i++){
            max=Math.max(max,dp[i]);
        }
        System.out.println(max+1);

    }
}
