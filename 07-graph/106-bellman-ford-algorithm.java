/**
 * Problem 106: Bellman-Ford Algorithm
 *
 * Compute shortest paths from source in graph with possible negative weights and detect negative cycles.
 *
 * Approach:
 * 1. Relax all edges V-1 times.
 * 2. Perform one more pass to check for negative cycles.
 *
 * Time Complexity: O(V * E)
 * Space Complexity: O(V)
 */

import java.util.*;

public class BellmanFordAlgorithm {
    static class Edge {
        int from;
        int to;
        int weight;
        Edge(int from, int to, int weight) { this.from = from; this.to = to; this.weight = weight; }
    }

    public int[] bellmanFord(int vertices, List<Edge> edges, int source) {
        int[] dist = new int[vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;
        for (int i = 0; i < vertices - 1; i++) {
            for (Edge edge : edges) {
                if (dist[edge.from] != Integer.MAX_VALUE && dist[edge.from] + edge.weight < dist[edge.to]) {
                    dist[edge.to] = dist[edge.from] + edge.weight;
                }
            }
        }
        for (Edge edge : edges) {
            if (dist[edge.from] != Integer.MAX_VALUE && dist[edge.from] + edge.weight < dist[edge.to]) {
                throw new IllegalStateException("Negative weight cycle detected");
            }
        }
        return dist;
    }
}
