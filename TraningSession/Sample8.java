import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Sample8 {

    static int minJumps(int n,int x,int y,int[]a){
        boolean[]visited=new boolean[n];
        Queue<int[]>q=new LinkedList<>();
        x--;
        y--;
        q.add(new int[]{x,0});
        visited[x]=true;
        while(!q.isEmpty()){
            int[]current=q.poll();
            int pos=current[0];
            int jump=current[1];
            if(pos==y){
                return jump;
            }
            int right=(pos+a[pos])%n;
            int left=(pos-a[pos]+n)%n;
            if(!visited[right]){
                visited[right]=true;
                q.add(new int[]{right,jump+1});
            }
            if(!visited[left]){
                visited[left]=true;
                q.add(new int[]{left,jump+1});
            }


        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int x=sc.nextInt();
        int y=sc.nextInt();
        int[]a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println(minJumps(n,x,y,a));
        sc.close();
    }
}
