/**
 * Problem 64: Implement Queue using Stacks
 *
 * Implement a queue using two stacks supporting push, pop, peek, and empty operations.
 *
 * Approach:
 * 1. Use two stacks: input for enqueue operations, output for dequeue operations.
 * 2. Transfer elements from input to output when output is empty before dequeueing.
 *
 * Amortized Time Complexity: O(1) per operation
 * Space Complexity: O(n)
 */

import java.util.*;

public class ImplementQueueUsingStacks {
    private final Deque<Integer> input = new ArrayDeque<>();
    private final Deque<Integer> output = new ArrayDeque<>();

    public void push(int x) {
        input.push(x);
    }

    public int pop() {
        moveIfNeeded();
        return output.pop();
    }

    public int peek() {
        moveIfNeeded();
        return output.peek();
    }

    public boolean empty() {
        return input.isEmpty() && output.isEmpty();
    }

    private void moveIfNeeded() {
        if (output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
    }

    public static void main(String[] args) {
        ImplementQueueUsingStacks queue = new ImplementQueueUsingStacks();
        queue.push(1);
        queue.push(2);
        System.out.println(queue.peek()); // 1
        System.out.println(queue.pop());  // 1
        System.out.println(queue.empty()); // false
    }
}
