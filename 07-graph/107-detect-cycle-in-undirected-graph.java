/**
 * Problem 107: Detect Cycle in Undirected Graph
 *
 * Determine if an undirected graph contains a cycle.
 *
 * Approach:
 * 1. Perform DFS tracking parent node; if we reach visited node not equal parent, cycle exists.
 *
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 */

import java.util.*;

public class DetectCycleInUndirectedGraph {
    public boolean hasCycle(int vertices, List<List<Integer>> adj) {
        boolean[] visited = new boolean[vertices];
        for (int i = 0; i < vertices; i++) {
            if (!visited[i] && dfs(i, -1, adj, visited)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfs(int node, int parent, List<List<Integer>> adj, boolean[] visited) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (dfs(neighbor, node, adj, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }
}
