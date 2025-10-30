/**
 * Problem 119: 0/1 Knapsack Problem
 *
 * Given weights and values, maximize value without exceeding capacity.
 *
 * Approach:
 * 1. Use 2D DP where dp[i][w] is max value using first i items and capacity w.
 * 2. Alternatively optimize to 1D array iterating capacity descending.
 *
 * Time Complexity: O(n * capacity)
 * Space Complexity: O(capacity)
 */

public class ZeroOneKnapsack {
    public int knapSack(int capacity, int[] weights, int[] values) {
        int n = weights.length;
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < n; i++) {
            for (int w = capacity; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], values[i] + dp[w - weights[i]]);
            }
        }
        return dp[capacity];
    }
}
