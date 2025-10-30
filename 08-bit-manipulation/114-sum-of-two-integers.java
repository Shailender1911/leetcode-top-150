/**
 * Problem 114: Sum of Two Integers (No + or -)
 *
 * Use bit operations to compute sum.
 *
 * Approach:
 * 1. Use XOR for sum without carry and AND<<1 for carry. Repeat until carry is zero.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

public class SumOfTwoIntegers {
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }
        return a;
    }
}
