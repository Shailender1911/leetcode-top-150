/**
 * Problem 112: Single Number
 *
 * Every element appears twice except for one. Find that single one using bit manipulation.
 *
 * Approach:
 * 1. XOR all elements; duplicates cancel out leaving single number.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class SingleNumber {
    public int singleNumber(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }
        return xor;
    }
}
