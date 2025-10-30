/**
 * Problem 108: Union-Find Cycle Detection
 *
 * Use Disjoint Set Union (Union-Find) to detect cycle in an undirected graph.
 *
 * Approach:
 * 1. For each edge (u, v), find representatives; if same, cycle exists.
 * 2. Otherwise union the sets.
 *
 * Time Complexity: O(E α(V))
 * Space Complexity: O(V)
 */

public class UnionFindCycleDetection {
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
        boolean union(int x, int y) {
            int px = find(x);
            int py = find(y);
            if (px == py) return false;
            if (rank[px] < rank[py]) parent[px] = py;
            else if (rank[py] < rank[px]) parent[py] = px;
            else {
                parent[py] = px;
                rank[px]++;
            }
            return true;
        }
    }

    public boolean hasCycle(int vertices, int[][] edges) {
        DSU dsu = new DSU(vertices);
        for (int[] edge : edges) {
            if (!dsu.union(edge[0], edge[1])) {
                return true;
            }
        }
        return false;
    }
}
