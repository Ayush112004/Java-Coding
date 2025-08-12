import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Topo1 {
    static class Graph{
        int vertices;
        List<List<Integer>> preRequisites;

        Graph(int vertices){
            this.vertices=vertices;
            preRequisites=new ArrayList<>();
            for(int i=0;i<vertices;i++){
                preRequisites.add(new ArrayList<>());
            }
        }
        void addEdge(int u,int v){
            preRequisites.get(u).add(v);
        }
        boolean topologicalSortKahn(){
            int count=0;
            int[]inDegree=new int[vertices];
            for(int u=0;u<vertices;u++){
                for(int v:preRequisites.get(u)){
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
                count++;

                for(int neighbour:preRequisites.get(node)){
                    inDegree[neighbour]--;
                    if(inDegree[neighbour]==0){
                        queue.add(neighbour);
                    }
                }
                
            }
            

            System.out.println("Topolgical Sort using bfs:");
            for(int v:topOrder){
                System.out.println(v+" ");
            }

            if(count==vertices){
                return true;
            }
            else{
                return false;
            }
        }
    }
    public static void main(String[] args) {
        Graph g= new Graph(2);
        g.addEdge(0, 1);
        g.addEdge(1, 0);

        boolean ans=g.topologicalSortKahn();
        System.out.println(ans);
    }
}
