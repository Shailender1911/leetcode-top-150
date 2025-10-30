/**
 * Problem 68: Implement Stack using Queues
 *
 * Implement a stack using two queues (or a single queue) supporting push, pop, top, and empty.
 *
 * Approach:
 * 1. Use a single queue; for push, enqueue and rotate existing elements behind it.
 * 2. Pop/peek operate on front of the queue.
 *
 * Time Complexity: push O(n), others O(1)
 * Space Complexity: O(n)
 */

import java.util.*;

public class ImplementStackUsingQueues {
    private final Deque<Integer> queue = new ArrayDeque<>();

    public void push(int x) {
        queue.offerLast(x);
        int size = queue.size();
        for (int i = 0; i < size - 1; i++) {
            queue.offerLast(queue.pollFirst());
        }
    }

    public int pop() {
        return queue.pollFirst();
    }

    public int top() {
        return queue.peekFirst();
    }

    public boolean empty() {
        return queue.isEmpty();
    }

    public static void main(String[] args) {
        ImplementStackUsingQueues stack = new ImplementStackUsingQueues();
        stack.push(1);
        stack.push(2);
        System.out.println(stack.top()); // 2
        System.out.println(stack.pop()); // 2
        System.out.println(stack.empty()); // false
    }
}
