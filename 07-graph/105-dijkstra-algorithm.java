/**
 * Problem 105: Dijkstra's Algorithm
 *
 * Find shortest paths from source to all vertices in weighted graph with non-negative weights.
 *
 * Approach:
 * 1. Use adjacency list; apply Dijkstra using min-priority queue of (distance, vertex).
 * 2. Relax edges when shorter path found.
 *
 * Time Complexity: O((V + E) log V)
 * Space Complexity: O(V + E)
 */

import java.util.*;

public class DijkstraAlgorithm {
    static class Edge {
        int to;
        int weight;
        Edge(int to, int weight) { this.to = to; this.weight = weight; }
    }

    public int[] dijkstra(int vertices, List<List<Edge>> graph, int source) {
        int[] dist = new int[vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{source, 0});
        boolean[] visited = new boolean[vertices];

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int node = current[0];
            if (visited[node]) continue;
            visited[node] = true;
            for (Edge edge : graph.get(node)) {
                int next = edge.to;
                int newDist = dist[node] + edge.weight;
                if (newDist < dist[next]) {
                    dist[next] = newDist;
                    pq.offer(new int[]{next, newDist});
                }
            }
        }
        return dist;
    }
}
