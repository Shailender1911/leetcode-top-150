/**
 * Problem 99: Pacific Atlantic Water Flow
 *
 * Determine coordinates where water can flow to both the Pacific and Atlantic oceans.
 *
 * Approach:
 * 1. Perform DFS/BFS from ocean borders inward (reverse flow) marking reachable cells.
 * 2. Intersection of cells reachable from both oceans forms the answer.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n)
 */

import java.util.*;

public class PacificAtlanticWaterFlow {
    private static final int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            dfs(heights, pacific, i, 0, heights[i][0]);
            dfs(heights, atlantic, i, n - 1, heights[i][n - 1]);
        }
        for (int j = 0; j < n; j++) {
            dfs(heights, pacific, 0, j, heights[0][j]);
            dfs(heights, atlantic, m - 1, j, heights[m - 1][j]);
        }
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }
        return result;
    }

    private void dfs(int[][] heights, boolean[][] visited, int row, int col, int prevHeight) {
        if (row < 0 || row >= heights.length || col < 0 || col >= heights[0].length) {
            return;
        }
        if (visited[row][col] || heights[row][col] < prevHeight) {
            return;
        }
        visited[row][col] = true;
        for (int[] dir : DIRS) {
            dfs(heights, visited, row + dir[0], col + dir[1], heights[row][col]);
        }
    }
}
