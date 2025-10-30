/**
 * Problem 100: Detect Cycle in Directed Graph
 *
 * Determine if a directed graph contains a cycle.
 *
 * Approach:
 * 1. DFS with recursion stack (visited and pathVisited arrays).
 * 2. If we revisit a node currently in recursion stack, there is a cycle.
 *
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 */

import java.util.*;

public class DetectCycleInDirectedGraph {
    public boolean hasCycle(int vertices, List<List<Integer>> adj) {
        boolean[] visited = new boolean[vertices];
        boolean[] path = new boolean[vertices];
        for (int i = 0; i < vertices; i++) {
            if (!visited[i] && dfs(i, adj, visited, path)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfs(int node, List<List<Integer>> adj, boolean[] visited, boolean[] path) {
        visited[node] = true;
        path[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (dfs(neighbor, adj, visited, path)) {
                    return true;
                }
            } else if (path[neighbor]) {
                return true;
            }
        }
        path[node] = false;
        return false;
    }
}
