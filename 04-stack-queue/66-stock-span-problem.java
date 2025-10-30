/**
 * Problem 66: Stock Span Problem
 *
 * For each day's price, calculate the span (number of consecutive days before it including today
 * where the price was less than or equal to today's price).
 *
 * Approach:
 * 1. Maintain a stack of pairs (price, span) in decreasing order.
 * 2. For each new price, pop while stack top price <= current price and add their spans.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class StockSpanProblem {
    public int[] calculateSpan(int[] prices) {
        int n = prices.length;
        int[] span = new int[n];
        Deque<int[]> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int currentSpan = 1;
            while (!stack.isEmpty() && stack.peek()[0] <= prices[i]) {
                currentSpan += stack.pop()[1];
            }
            stack.push(new int[]{prices[i], currentSpan});
            span[i] = currentSpan;
        }
        return span;
    }

    public static void main(String[] args) {
        StockSpanProblem solution = new StockSpanProblem();
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        System.out.println(Arrays.toString(solution.calculateSpan(prices))); // [1,1,1,2,1,4,6]
    }
}
