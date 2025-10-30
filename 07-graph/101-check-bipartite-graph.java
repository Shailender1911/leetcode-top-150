/**
 * Problem 101: Check Bipartite Graph
 *
 * Determine if an undirected graph is bipartite.
 *
 * Approach:
 * 1. Use BFS with coloring (two colors represented by 0/1 or -1/1).
 * 2. If adjacent nodes have same color, graph is not bipartite.
 *
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 */

import java.util.*;

public class CheckBipartiteGraph {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);
        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                if (!bfs(graph, i, color)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean bfs(int[][] graph, int start, int[] color) {
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        color[start] = 0;
        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int neighbor : graph[node]) {
                if (color[neighbor] == -1) {
                    color[neighbor] = color[node] ^ 1;
                    queue.offer(neighbor);
                } else if (color[neighbor] == color[node]) {
                    return false;
                }
            }
        }
        return true;
    }
}
