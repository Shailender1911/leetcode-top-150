/**
 * Problem 93: Kth Largest Element in an Array
 *
 * Return the k-th largest element using a min-heap of size k.
 *
 * Approach:
 * 1. Iterate over numbers, adding to min-heap and trimming to size k.
 *
 * Time Complexity: O(n log k)
 * Space Complexity: O(k)
 */

import java.util.*;

public class KthLargestElementHeap {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }
}
