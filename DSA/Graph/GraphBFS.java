import java.util.*;

public class GraphBFS {
    int V;
    ArrayList<ArrayList<Integer>> adj;

    GraphBFS(int V){
        this.V=V;
        adj = new ArrayList<>();
        for (int i =0; i<V;i++)
        adj.add(new ArrayList<>());
    }

    void addedge(int u, int v){
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    void BFS(int s){

        boolean visited[]= new boolean[V];

        LinkedList<Integer> queue = new LinkedList();

        visited[s]=true;
        queue.add(s);

        while(queue.size() != 0){
            s=queue.poll();
            System.out.print(s+" ");

            Iterator<Integer> i= adj.get(s).listIterator();
            while(i.hasNext()) {
                int n =i.next();
                if (!visited[n]) {
                    visited[n]=true;
                    queue.add(n);
                }
            }
        }
    }

    public static void main (String[] args) {
        GraphBFS g = new GraphBFS(6);
        g.addedge(0,1);
        g.addedge(0,2);
        g.addedge(1,3);
        g.addedge(2,4);
        g.addedge(3,5);

        System.out.print("BFS Traverse: ");
        g.BFS(0);
    }
}