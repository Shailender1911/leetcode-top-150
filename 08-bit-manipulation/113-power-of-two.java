/**
 * Problem 113: Power of Two
 *
 * Determine whether an integer is a power of two.
 *
 * Approach:
 * 1. Positive number is power of two if n & (n - 1) == 0.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

public class PowerOfTwo {
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
