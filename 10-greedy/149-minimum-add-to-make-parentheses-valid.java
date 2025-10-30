/**
 * Problem 149: Minimum Add to Make Parentheses Valid
 *
 * Given parentheses string, return minimum number of insertions needed to make it valid.
 *
 * Approach:
 * 1. Track balance and required insertions; increment additions when encountering unmatched ')'.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class MinimumAddToMakeParenthesesValid {
    public int minAddToMakeValid(String s) {
        int balance = 0;
        int additions = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                balance++;
            } else {
                if (balance == 0) {
                    additions++;
                } else {
                    balance--;
                }
            }
        }
        return additions + balance;
    }
}
