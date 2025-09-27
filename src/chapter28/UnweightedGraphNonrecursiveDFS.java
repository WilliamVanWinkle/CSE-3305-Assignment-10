//Name:         William VanWinkle
//Class:        CS 3305/W02
//Term:         Fall 2024
//Instructor:   Sharon perry
//Assignment:   10-Part-1-DFS

package chapter28;
import java.util.*;

//Implement Depth First Search (DFS) using a stack. the depth-first search (DFS) algorithm in Listing 28.8 uses recursion.
//Design a new algorithm without using recursion. First, describe it using pseudocode and copy that pseudocode into the
//assignment submittal. State the pseudocode as a separate viewable listing. Implement it by defining a new class named
//UnweightedGraphNonrecursiveDFS that extends UnweightedGraph (shown in listing 28.4) and overrides the dfs method. in
//addition, use your psuedocode as comments in your implementation


public abstract class UnweightedGraphNonrecursiveDFS extends UnweightedGraph{
    public UnweightedGraphNonrecursiveDFS(String[] vertices, int[][] edges) {
        super(vertices, edges);
    }

    @Override
    public Tree dfs(int v){
        //Keeps track of all vertices that have been visited
        boolean[] visited = new boolean[getSize()];
        for (int i =0; i< getSize(); i++){
            visited[i]=false;
        }
        
        //Stack for DFS
        Stack<Integer> stack = new Stack<>();
        stack.push(v);
        while (!stack.isEmpty()){
            v = stack.pop();
            if (!visited[v]){
                System.out.println(v);
                visited[v] = true;
            }

            //Iterates through all adjacent vertices and pushes to stack
            Iterator<Integer> itr = getNeighbors(v).iterator();
            while (itr.hasNext()){
                int u = itr.next();
                if (!visited[u]){
                    stack.push(u);
                }
            }
        }

       return null;
    }

    public static void main(String[] args) {
        String[] vertices = {"Seattle", "San Francisco", "Los Angeles",
                "Denver", "Kansas City", "Chicago", "Boston", "New York",
                "Atlanta", "Miami", "Dallas", "Houston"};

        int[][] edges = {
                {0, 1}, {0, 3}, {0, 5},
                {1, 0}, {1, 2}, {1, 3},
                {2, 1}, {2, 3}, {2, 4}, {2, 10},
                {3, 0}, {3, 1}, {3, 2}, {3, 4}, {3, 5},
                {4, 2}, {4, 3}, {4, 5}, {4, 7}, {4, 8}, {4, 10},
                {5, 0}, {5, 3}, {5, 4}, {5, 6}, {5, 7},
                {6, 5}, {6, 7},
                {7, 4}, {7, 5}, {7, 6}, {7, 8},
                {8, 4}, {8, 7}, {8, 9}, {8, 10}, {8, 11},
                {9, 8}, {9, 11},
                {10, 2}, {10, 4}, {10, 8}, {10, 11},
                {11, 8}, {11, 9}, {11, 10}
        };

        AbstractGraph graph = new UnweightedGraphNonrecursiveDFS(vertices, edges) {
            @Override
            public AbstractGraph.Tree dfs(int v, boolean[] visited) {
                return null;
            }
        };

        graph.dfs(0);
    }
}