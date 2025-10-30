/**
 * Problem 125: Unique Paths with Obstacles
 *
 * Count number of unique paths from top-left to bottom-right in grid containing obstacles.
 *
 * Approach:
 * 1. dp[i][j] = paths to cell (i,j). If obstacle, dp[i][j] = 0.
 * 2. Otherwise dp[i][j] = dp[i-1][j] + dp[i][j-1].
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(n)
 */

public class UniquePathsWithObstacles {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[] dp = new int[n];
        dp[0] = obstacleGrid[0][0] == 1 ? 0 : 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (obstacleGrid[i][j] == 1) {
                    dp[j] = 0;
                } else if (j > 0) {
                    dp[j] += dp[j - 1];
                }
            }
        }
        return dp[n - 1];
    }
}
