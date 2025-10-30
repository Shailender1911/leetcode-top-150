/**
 * Problem 61: Next Greater Element
 *
 * Given an array, for each element find the first greater element to its right.
 * If no such element exists, set result to -1 for that position.
 *
 * Approach:
 * 1. Traverse from right to left maintaining a monotonic decreasing stack.
 * 2. Pop elements smaller or equal to current; the top of stack is the next greater element.
 * 3. Push current element onto the stack and continue.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class NextGreaterElement {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= nums[i]) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                result[i] = stack.peek();
            }
            stack.push(nums[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        NextGreaterElement solution = new NextGreaterElement();
        int[] nums = {4, 5, 2, 25};
        System.out.println(Arrays.toString(solution.nextGreaterElements(nums))); // [5, 25, 25, -1]
    }
}
