/**
 * Problem 110: Kruskal's Algorithm
 *
 * Build MST by sorting edges and using Union-Find to avoid cycles.
 *
 * Approach:
 * 1. Sort edges by weight.
 * 2. Iterate edges, union endpoints if they belong to different sets, accumulating weight.
 *
 * Time Complexity: O(E log E)
 * Space Complexity: O(V)
 */

import java.util.*;

public class KruskalsAlgorithm {
    static class Edge {
        int u;
        int v;
        int weight;
        Edge(int u, int v, int weight) { this.u = u; this.v = v; this.weight = weight; }
    }

    static class DSU {
        int[] parent;
        int[] rank;
        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }
        boolean union(int a, int b) {
            int pa = find(a);
            int pb = find(b);
            if (pa == pb) return false;
            if (rank[pa] < rank[pb]) parent[pa] = pb;
            else if (rank[pb] < rank[pa]) parent[pb] = pa;
            else {
                parent[pb] = pa;
                rank[pa]++;
            }
            return true;
        }
    }

    public int kruskalMST(int vertices, List<Edge> edges) {
        edges.sort(Comparator.comparingInt(e -> e.weight));
        DSU dsu = new DSU(vertices);
        int total = 0;
        int count = 0;
        for (Edge edge : edges) {
            if (dsu.union(edge.u, edge.v)) {
                total += edge.weight;
                if (++count == vertices - 1) break;
            }
        }
        return count == vertices - 1 ? total : -1;
    }
}
