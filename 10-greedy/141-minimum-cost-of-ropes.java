/**
 * Problem 141: Minimum Cost of Ropes
 *
 * Connect ropes with minimal total cost by always joining two shortest ropes.
 *
 * Approach:
 * 1. Use min-heap; repeatedly pop two ropes, sum cost, push back combined length.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class MinimumCostOfRopes {
    public int minCost(int[] ropes) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int rope : ropes) {
            minHeap.offer(rope);
        }
        int cost = 0;
        while (minHeap.size() > 1) {
            int a = minHeap.poll();
            int b = minHeap.poll();
            int sum = a + b;
            cost += sum;
            minHeap.offer(sum);
        }
        return cost;
    }
}
