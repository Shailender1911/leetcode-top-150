/**
 * Problem 126: Rod Cutting
 *
 * Given price list for pieces, maximize revenue for rod length n.
 *
 * Approach:
 * 1. dp[i] = max price for rod length i. For each cut length j, dp[i] = max(dp[i], price[j-1] + dp[i-j]).
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(n)
 */

public class RodCutting {
    public int cutRod(int[] price, int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int max = 0;
            for (int j = 1; j <= i; j++) {
                max = Math.max(max, price[j - 1] + dp[i - j]);
            }
            dp[i] = max;
        }
        return dp[n];
    }
}
