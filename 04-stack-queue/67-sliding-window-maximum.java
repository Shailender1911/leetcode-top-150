/**
 * Problem 67: Sliding Window Maximum
 *
 * Given an array and an integer k, return the maximum for each sliding window of size k.
 *
 * Approach:
 * 1. Use a deque storing indices of elements in decreasing order of values.
 * 2. Remove indices outside the current window and maintain the monotonic property.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(k)
 */

import java.util.*;

public class SlidingWindowMaximum {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        SlidingWindowMaximum solution = new SlidingWindowMaximum();
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println(Arrays.toString(solution.maxSlidingWindow(nums, 3))); // [3,3,5,5,6,7]
    }
}
