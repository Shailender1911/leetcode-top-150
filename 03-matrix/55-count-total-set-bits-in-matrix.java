/**
 * Problem 55: Count Total Set Bits in Matrix
 *
 * Given an m x n matrix of non-negative integers, count the total number of set bits (1s in binary)
 * in the binary representation of all elements.
 *
 * Approach:
 * 1. Iterate through every element and use bit manipulation to count set bits.
 * 2. For each number, repeatedly remove the lowest set bit using n & (n - 1).
 *
 * Time Complexity: O(m * n * B) where B is average number of set bits per value (at most log(maxVal)).
 * Space Complexity: O(1)
 */

public class CountTotalSetBitsInMatrix {
    public int countSetBits(int[][] matrix) {
        int total = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                total += countBits(value);
            }
        }
        return total;
    }

    private int countBits(int num) {
        int count = 0;
        while (num > 0) {
            num &= (num - 1);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        CountTotalSetBitsInMatrix solution = new CountTotalSetBitsInMatrix();
        int[][] matrix = {
            {1, 2},
            {3, 4}
        };
        System.out.println(solution.countSetBits(matrix)); // 5
    }
}
