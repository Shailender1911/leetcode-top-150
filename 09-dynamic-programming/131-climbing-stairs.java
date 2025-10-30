/**
 * Problem 131: Climbing Stairs (Nth Stair Problem)
 *
 * Count ways to climb n steps when you can climb 1 or 2 steps at a time.
 *
 * Approach:
 * 1. Fibonacci DP: dp[i] = dp[i-1] + dp[i-2].
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class ClimbingStairs {
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int a = 1, b = 2;
        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}
