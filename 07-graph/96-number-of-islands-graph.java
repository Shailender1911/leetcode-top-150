/**
 * Problem 96: Number of Islands (Graph)
 *
 * Treat the grid as an implicit graph and count connected components of land.
 *
 * Approach:
 * 1. Traverse grid; for each unvisited land cell start DFS to mark the island.
 * 2. Count the number of DFS invocations.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n)
 */

public class NumberOfIslandsGraph {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    dfs(grid, visited, i, j);
                    count++;
                }
            }
        }
        return count;
    }

    private void dfs(char[][] grid, boolean[][] visited, int row, int col) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) {
            return;
        }
        if (grid[row][col] != '1' || visited[row][col]) {
            return;
        }
        visited[row][col] = true;
        for (int[] dir : DIRS) {
            dfs(grid, visited, row + dir[0], col + dir[1]);
        }
    }
}
