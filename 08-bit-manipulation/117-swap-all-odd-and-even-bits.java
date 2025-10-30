/**
 * Problem 117: Swap All Odd and Even Bits
 *
 * Swap every pair of adjacent bits in integer.
 *
 * Approach:
 * 1. Use masks 0xAAAAAAAA for even bits and 0x55555555 for odd bits.
 * 2. Shift even bits right and odd bits left, combine.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

public class SwapAllOddAndEvenBits {
    public int swapBits(int n) {
        int evenBits = (n & 0xAAAAAAAA) >>> 1;
        int oddBits = (n & 0x55555555) << 1;
        return evenBits | oddBits;
    }
}
