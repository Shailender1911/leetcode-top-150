/**
 * Problem 130: Count Number of Ways to Cover Distance
 *
 * Given distance n and steps {1,2,3}, count number of distinct ways to cover distance.
 *
 * Approach:
 * 1. Classic DP: ways[i] = ways[i-1] + ways[i-2] + ways[i-3].
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n) (can be optimized to O(1))
 */

public class CountNumberOfWaysToCoverDistance {
    public int countWays(int n) {
        if (n < 0) return 0;
        if (n == 0) return 1;
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i - 1];
            if (i >= 2) dp[i] += dp[i - 2];
            if (i >= 3) dp[i] += dp[i - 3];
        }
        return dp[n];
    }
}
