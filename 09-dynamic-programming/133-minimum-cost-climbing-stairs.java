/**
 * Problem 133: Minimum Cost Climbing Stairs
 *
 * Given cost array, each step you can climb 1 or 2 steps and pay cost[i] when stepping on it.
 * Return minimum cost to reach top.
 *
 * Approach:
 * 1. DP: dp[i] = cost[i] + min(dp[i-1], dp[i-2]); answer min of last two.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class MinimumCostClimbingStairs {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int prevTwo = 0;
        int prevOne = 0;
        for (int i = 0; i < n; i++) {
            int current = cost[i] + Math.min(prevOne, prevTwo);
            prevTwo = prevOne;
            prevOne = current;
        }
        return Math.min(prevOne, prevTwo);
    }
}
