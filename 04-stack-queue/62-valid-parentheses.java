/**
 * Problem 62: Valid Parentheses
 *
 * Given a string containing only '(', ')', '{', '}', '[' and ']', determine if the string is valid.
 *
 * Approach:
 * 1. Use a stack to store opening brackets.
 * 2. For each closing bracket, check whether it matches the top of the stack.
 * 3. The string is valid if the stack is empty at the end and all matches were correct.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class ValidParenthesesStack {
    public boolean isValid(String s) {
        if (s == null || s.length() % 2 == 1) {
            return false;
        }
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '[');

        for (char c : s.toCharArray()) {
            if (map.containsKey(c)) {
                if (stack.isEmpty() || stack.pop() != map.get(c)) {
                    return false;
                }
            } else {
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        ValidParenthesesStack solution = new ValidParenthesesStack();
        System.out.println(solution.isValid("()[]{}")); // true
        System.out.println(solution.isValid("(]"));     // false
    }
}
