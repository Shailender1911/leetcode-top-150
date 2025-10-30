/**
 * Problem 91: Top K Frequent Elements
 *
 * Given an integer array nums and integer k, return the k most frequent elements.
 *
 * Approach:
 * 1. Count frequencies using a hash map.
 * 2. Use a min-heap of size k to keep top elements.
 *
 * Time Complexity: O(n log k)
 * Space Complexity: O(n)
 */

import java.util.*;

public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            minHeap.offer(new int[]{entry.getKey(), entry.getValue()});
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = minHeap.poll()[0];
        }
        return result;
    }
}
