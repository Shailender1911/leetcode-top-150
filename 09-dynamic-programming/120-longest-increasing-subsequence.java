/**
 * Problem 120: Longest Increasing Subsequence
 *
 * Find length of LIS in array.
 *
 * Approach:
 * 1. Use patience sorting with binary search on tails array.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class LongestIncreasingSubsequence {
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int num : nums) {
            int i = Arrays.binarySearch(tails, 0, size, num);
            if (i < 0) {
                i = -(i + 1);
            }
            tails[i] = num;
            if (i == size) size++;
        }
        return size;
    }
}
