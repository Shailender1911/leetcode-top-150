/**
 * Problem 129: Jump Game
 *
 * Determine if you can reach last index given max jump lengths at each position.
 *
 * Approach:
 * 1. Greedy DP maintaining farthest reachable index; if current index exceeds farthest, return false.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class JumpGame {
    public boolean canJump(int[] nums) {
        int farthest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > farthest) {
                return false;
            }
            farthest = Math.max(farthest, i + nums[i]);
        }
        return true;
    }
}
