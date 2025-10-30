/**
 * Problem 58: Count Squares in Binary Matrix
 *
 * Given an m x n binary matrix, count the total number of square submatrices that contain all 1s.
 *
 * Approach:
 * 1. Use dynamic programming where dp[i][j] represents the size of the largest square ending at (i, j).
 * 2. If matrix[i][j] is 1, dp[i][j] = 1 + min(dp[i-1][j], dp[i][j-1], dp[i-1][j-1]); otherwise 0.
 * 3. Sum all dp values to get total number of squares.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n) (can be optimized to O(n)).
 */

public class CountSquaresInBinaryMatrix {
    public int countSquares(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        int total = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) {
                    if (i == 0 || j == 0) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
                    }
                    total += dp[i][j];
                }
            }
        }
        return total;
    }

    public static void main(String[] args) {
        CountSquaresInBinaryMatrix solution = new CountSquaresInBinaryMatrix();
        int[][] matrix = {
            {0, 1, 1, 1},
            {1, 1, 1, 1},
            {0, 1, 1, 1}
        };
        System.out.println(solution.countSquares(matrix)); // 15
    }
}
