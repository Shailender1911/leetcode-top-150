/**
 * Problem 132: House Robber (Max Stolen Value)
 *
 * Maximize loot without robbing adjacent houses.
 *
 * Approach:
 * 1. dp[i] = max of robbing current + dp[i-2] or skipping current + dp[i-1].
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class HouseRobber {
    public int rob(int[] nums) {
        int prevTwo = 0;
        int prevOne = 0;
        for (int num : nums) {
            int current = Math.max(prevOne, prevTwo + num);
            prevTwo = prevOne;
            prevOne = current;
        }
        return prevOne;
    }
}
