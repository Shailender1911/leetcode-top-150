/**
 * Problem 109: Minimum Spanning Tree (Prim's)
 *
 * Compute total weight of MST using Prim's algorithm for connected weighted graph.
 *
 * Approach:
 * 1. Use min-heap storing (weight, vertex) and boolean visited array.
 * 2. Expand MST by always choosing smallest edge to unvisited vertex.
 *
 * Time Complexity: O((V + E) log V)
 * Space Complexity: O(V + E)
 */

import java.util.*;

public class MinimumSpanningTreePrims {
    static class Edge {
        int to;
        int weight;
        Edge(int to, int weight) { this.to = to; this.weight = weight; }
    }

    public int primMST(int vertices, List<List<Edge>> graph) {
        boolean[] visited = new boolean[vertices];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, 0});
        int totalWeight = 0;
        int visitedCount = 0;
        while (!pq.isEmpty() && visitedCount < vertices) {
            int[] current = pq.poll();
            int weight = current[0];
            int node = current[1];
            if (visited[node]) continue;
            visited[node] = true;
            visitedCount++;
            totalWeight += weight;
            for (Edge edge : graph.get(node)) {
                if (!visited[edge.to]) {
                    pq.offer(new int[]{edge.weight, edge.to});
                }
            }
        }
        return visitedCount == vertices ? totalWeight : -1;
    }
}
