import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Topo2 {
    static class Graph{
        int vertices;
        List<List<Integer>> adjList;

        Graph(int vertices){
            this.vertices=vertices;
            adjList=new ArrayList<>();
            for(int i=0;i<vertices;i++){
                adjList.add(new ArrayList<>());
            }
        }
        void addEdge(int u,int v){
            adjList.get(u).add(v);
        }
        List<Integer> topologicalSortKahn(){
            int[]inDegree=new int[vertices];
            for(int u=0;u<vertices;u++){
                for(int v:adjList.get(u)){
                    inDegree[v]++;
                }
            }

            Queue<Integer>queue=new LinkedList<>();
            for(int i=0;i<vertices;i++){
                if(inDegree[i]==0){
                    queue.add(i);
                }
            }

            List<Integer>topOrder=new ArrayList<>();
            while(!queue.isEmpty()){
                int node=queue.poll();
                topOrder.add(node);

                for(int neighbour:adjList.get(node)){
                    inDegree[neighbour]--;
                    if(inDegree[neighbour]==0){
                        queue.add(neighbour);
                    }
                }
            }

            System.out.println("Topolgical Sort using bfs:");
            for(int v:topOrder){
                System.out.println(v);
            }
            return topOrder;
        }
    }
    public static void main(String[] args) {
        Graph g= new Graph(4);
        g.addEdge(1, 0);
        g.addEdge(2, 2);
        g.addEdge(3, 1);
        g.addEdge(3, 2);

        g.topologicalSortKahn();
    }
}
