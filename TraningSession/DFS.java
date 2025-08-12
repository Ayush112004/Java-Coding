import java.util.*;
public class DFS {
    static void dfs(ArrayList<ArrayList<Integer>>adj,boolean[]visited,int s,ArrayList<Integer>res){
        visited[s]=true;
        res.add(s);
        for(int i:adj.get(s)){
            if(!visited[i]){
                dfs(adj,visited,i,res);
            }
        }
    }
    public static void main(String[] args) {
        
    }
}
