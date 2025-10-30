/**
 * Problem 127: Subset Sum Problem
 *
 * Determine if there is a subset of given set with sum equal to target.
 *
 * Approach:
 * 1. Use boolean DP array dp[s] indicating achievable sums.
 * 2. Iterate numbers, update dp in reverse.
 *
 * Time Complexity: O(n * sum)
 * Space Complexity: O(sum)
 */

public class SubsetSumProblem {
    public boolean isSubsetSum(int[] nums, int target) {
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int s = target; s >= num; s--) {
                dp[s] = dp[s] || dp[s - num];
            }
        }
        return dp[target];
    }
}
