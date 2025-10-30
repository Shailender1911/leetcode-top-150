/**
 * Problem 111: Detect Cycle in a Graph using DFS (Directed)
 *
 * Utilize DFS color marking (0=unvisited,1=visiting,2=visited) to detect cycles.
 *
 * Approach:
 * 1. During DFS, mark node as visiting; if we encounter another visiting node, cycle exists.
 * 2. After exploring neighbors, mark node as visited.
 *
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 */

import java.util.*;

public class DetectCycleUsingDFS {
    public boolean hasCycle(int vertices, List<List<Integer>> adj) {
        int[] state = new int[vertices];
        for (int i = 0; i < vertices; i++) {
            if (state[i] == 0 && dfs(i, adj, state)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfs(int node, List<List<Integer>> adj, int[] state) {
        state[node] = 1;
        for (int neighbor : adj.get(node)) {
            if (state[neighbor] == 0) {
                if (dfs(neighbor, adj, state)) return true;
            } else if (state[neighbor] == 1) {
                return true;
            }
        }
        state[node] = 2;
        return false;
    }
}
