/**
 * Problem 32: Check Balanced Parentheses
 * 
 * Given a string containing just the characters '(', ')', '{', '}', '[' and ']', 
 * determine if the input string is valid.
 * 
 * Approach:
 * 1. Use stack to track opening brackets
 * 2. When encountering opening bracket, push to stack
 * 3. When encountering closing bracket, check if matches top of stack
 * 4. Stack should be empty at the end if balanced
 * 
 * Time Complexity: O(n) - single pass through the string
 * Space Complexity: O(n) - for the stack in worst case
 */

import java.util.*;

public class CheckBalancedParentheses {
    
    public boolean isValid(String s) {
        if (s == null || s.length() % 2 == 1) {
            return false;
        }
        
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '[');
        
        for (char c : s.toCharArray()) {
            if (map.containsKey(c)) {
                // Closing bracket
                if (stack.isEmpty() || stack.pop() != map.get(c)) {
                    return false;
                }
            } else {
                // Opening bracket
                stack.push(c);
            }
        }
        
        return stack.isEmpty();
    }
    
    // Alternative approach without using HashMap
    public boolean isValidSimple(String s) {
        if (s == null || s.length() % 2 == 1) {
            return false;
        }
        
        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') || 
                    (c == '}' && top != '{') || 
                    (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        
        return stack.isEmpty();
    }
    
    // Check if parentheses can be balanced by removing one character
    public boolean canBalance(String s) {
        if (s == null || s.length() == 0) {
            return true;
        }
        
        // Try removing each character and check if valid
        for (int i = 0; i < s.length(); i++) {
            String candidate = s.substring(0, i) + s.substring(i + 1);
            if (isValid(candidate)) {
                return true;
            }
        }
        
        return false;
    }
    
    // Find minimum removals to make parentheses balanced
    public int minRemovals(String s) {
        if (s == null) {
            return 0;
        }
        
        Stack<Integer> stack = new Stack<>();
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                stack.push(i);
            } else if (c == ')') {
                if (!stack.isEmpty() && s.charAt(stack.peek()) == '(') {
                    stack.pop();
                } else {
                    stack.push(i);
                }
            }
        }
        
        return stack.size();
    }
    
    public static void main(String[] args) {
        CheckBalancedParentheses solution = new CheckBalancedParentheses();
        
        // Test case 1
        String s1 = "()";
        boolean result1 = solution.isValid(s1);
        System.out.println("Test 1: " + result1); // Expected: true
        
        // Test case 2
        String s2 = "()[]{}";
        boolean result2 = solution.isValid(s2);
        System.out.println("Test 2: " + result2); // Expected: true
        
        // Test case 3
        String s3 = "(]";
        boolean result3 = solution.isValid(s3);
        System.out.println("Test 3: " + result3); // Expected: false
    }
}
