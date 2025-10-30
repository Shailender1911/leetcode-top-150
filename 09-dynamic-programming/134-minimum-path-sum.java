/**
 * Problem 134: Minimum Path Sum
 *
 * Find minimum cost path from top-left to bottom-right moving only down or right.
 *
 * Approach:
 * 1. dp[i][j] = grid[i][j] + min(dp[i-1][j], dp[i][j-1]).
 * 2. Use 1D array to optimize space.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(n)
 */

public class MinimumPathSum {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] dp = new int[n];
        dp[0] = grid[0][0];
        for (int j = 1; j < n; j++) {
            dp[j] = dp[j - 1] + grid[0][j];
        }
        for (int i = 1; i < m; i++) {
            dp[0] += grid[i][0];
            for (int j = 1; j < n; j++) {
                dp[j] = Math.min(dp[j], dp[j - 1]) + grid[i][j];
            }
        }
        return dp[n - 1];
    }
}
