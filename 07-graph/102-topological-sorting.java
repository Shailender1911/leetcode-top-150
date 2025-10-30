/**
 * Problem 102: Topological Sorting
 *
 * Return topological ordering of a DAG using Kahn's algorithm.
 *
 * Approach:
 * 1. Compute indegrees and adjacency list.
 * 2. Use queue to process nodes with indegree 0.
 * 3. Add nodes to result and reduce indegrees of neighbors.
 *
 * Time Complexity: O(V + E)
 * Space Complexity: O(V + E)
 */

import java.util.*;

public class TopologicalSorting {
    public int[] topoSort(int vertices, List<List<Integer>> adj) {
        int[] indegree = new int[vertices];
        for (int u = 0; u < vertices; u++) {
            for (int v : adj.get(u)) {
                indegree[v]++;
            }
        }
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < vertices; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        int[] order = new int[vertices];
        int index = 0;
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order[index++] = node;
            for (int neighbor : adj.get(node)) {
                if (--indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        if (index != vertices) {
            return new int[0]; // graph has cycle
        }
        return order;
    }
}
