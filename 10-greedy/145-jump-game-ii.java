/**
 * Problem 145: Jump Game II
 *
 * Compute minimum number of jumps to reach last index.
 *
 * Approach:
 * 1. Greedy BFS-like: maintain current ladder (farthest reach) and current steps.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class JumpGameII {
    public int jump(int[] nums) {
        if (nums.length <= 1) return 0;
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }
}
