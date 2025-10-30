/**
 * Problem 118: Check if Power of 4
 *
 * Determine if a number is a power of 4.
 *
 * Approach:
 * 1. It's power of two and bit set located at even position: n > 0, n&(n-1)==0, and mask 0x55555555.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

public class CheckIfPowerOf4 {
    public boolean isPowerOfFour(int n) {
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }
}
