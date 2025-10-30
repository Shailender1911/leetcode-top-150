/**
 * Problem 92: Find Median from Data Stream
 *
 * Design a data structure that supports adding numbers and finding median in O(log n) and O(1).
 *
 * Approach:
 * 1. Maintain two heaps: max-heap for lower half, min-heap for upper half.
 * 2. Balance heaps so size difference <= 1.
 *
 * Time Complexity: addNum O(log n), findMedian O(1)
 * Space Complexity: O(n)
 */

import java.util.*;

public class FindMedianFromDataStream {
    private final PriorityQueue<Integer> lower; // max-heap
    private final PriorityQueue<Integer> upper; // min-heap

    public FindMedianFromDataStream() {
        lower = new PriorityQueue<>(Collections.reverseOrder());
        upper = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (lower.isEmpty() || num <= lower.peek()) {
            lower.offer(num);
        } else {
            upper.offer(num);
        }
        balance();
    }

    private void balance() {
        if (lower.size() > upper.size() + 1) {
            upper.offer(lower.poll());
        } else if (upper.size() > lower.size()) {
            lower.offer(upper.poll());
        }
    }

    public double findMedian() {
        if (lower.size() == upper.size()) {
            return (lower.peek() + upper.peek()) / 2.0;
        }
        return lower.peek();
    }
}
