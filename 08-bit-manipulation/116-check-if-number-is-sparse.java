/**
 * Problem 116: Check if a Number is Sparse
 *
 * A number is sparse if in its binary representation no two or more consecutive bits are set.
 *
 * Approach:
 * 1. Use bitwise AND of n and n>>1. If result is zero, number is sparse.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

public class CheckIfNumberIsSparse {
    public boolean isSparse(int n) {
        return (n & (n >> 1)) == 0;
    }
}
