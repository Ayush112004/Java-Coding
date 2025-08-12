import java.util.*;
public class TopologicalSortKahn {
    static class Graph{
        int count=0;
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
        int topologicalSortKahn(){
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
                        count++;
                        return count;
                        
                    }
                }
                
                
            }
            

            System.out.println("Topolgical Sort using bfs:");
            for(int v:topOrder){
                System.out.println(v+" ");
            }
            return count;
        }
    }
    public static void main(String[] args) {
        Graph g= new Graph(3);
        g.addEdge(1, 3);
        g.addEdge(2, 3);
        // g.addEdge(4, 0);
        // g.addEdge(4, 1);
        // g.addEdge(2, 3);
        // g.addEdge(3, 1);

        g.topologicalSortKahn();
    }
}
