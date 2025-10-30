/**
 * Problem 140: Dijkstra's Algorithm (Greedy + Graph)
 *
 * Re-implementation emphasising greedy choice of minimal tentative distance.
 *
 * Approach:
 * 1. Maintain min-heap of (distance, vertex) and expand greedily.
 *
 * Time Complexity: O((V + E) log V)
 * Space Complexity: O(V + E)
 */

import java.util.*;

public class DijkstraGreedy {
    static class Edge {
        int to;
        int weight;
        Edge(int to, int weight) { this.to = to; this.weight = weight; }
    }

    public int[] shortestPath(int vertices, List<List<Edge>> graph, int source) {
        int[] dist = new int[vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{source, 0});
        boolean[] visited = new boolean[vertices];
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int node = curr[0];
            if (visited[node]) continue;
            visited[node] = true;
            for (Edge edge : graph.get(node)) {
                if (dist[node] + edge.weight < dist[edge.to]) {
                    dist[edge.to] = dist[node] + edge.weight;
                    pq.offer(new int[]{edge.to, dist[edge.to]});
                }
            }
        }
        return dist;
    }
}
