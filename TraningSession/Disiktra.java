import java.util.*;

import javax.xml.transform.Source;
public class Disiktra {
    static class Edge{
        int to,weight;
        Edge(int t,int w){
            to=t;
            weight=w;
        }
    }
    static class Pair implements Comparable<Pair>{
        int node,dist;
        Pair(int n,int d){
            node=n;
            dist=d;
        }
        public int compareTo(Pair other){
            return Integer.compare(this.dist, other.dist);
        }
    }
    static int[] dijkstra(int n,List<List<Edge>>graph,int source){
        int[]dist=new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[source]=0;
        PriorityQueue<Pair>pq=new PriorityQueue<>();
        pq.add(new Pair(source, 0));
        while(!pq.isEmpty()){
            Pair current = pq.poll();
            int u=current.node;
            int d=current.dist;
            if(d>dist[u]){
                continue;
            }
            // if(u==dest){
            //     return d;
            // }
            for(Edge edge:graph.get(u)){
                int v=edge.to;
                int weight=edge.weight;
                if(dist[u]+weight<dist[v]){
                    dist[v]=dist[u]+weight;
                    pq.add(new Pair(v,dist[v]));
                }
            }
        }
        return dist;
    }
    public static void main(String[] args) {
        int n=5;
        List<List<Edge>>graph=new ArrayList<>();
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        graph.get(0).add(new Edge(1, 10));
        graph.get(0).add(new Edge(4, 5));
        graph.get(1).add(new Edge(2, 1));
        graph.get(1).add(new Edge(4, 2));
        graph.get(2).add(new Edge(3, 4));
        graph.get(3).add(new Edge(2, 6));
        graph.get(3).add(new Edge(0, 7));
        graph.get(4).add(new Edge(1,3));
        graph.get(4).add(new Edge(2, 9));
        graph.get(4).add(new Edge(3, 2));
        
        int source=0;
        int[]distance=dijkstra(n, graph, source);
        System.out.println("Shortest Distance from"+source+":");
        for(int i=0;i<n;i++){
            System.out.println("To node"+ i+ "="+distance[i]);
        }
    }
}
