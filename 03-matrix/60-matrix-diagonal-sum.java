/**
 * Problem 60: Matrix Diagonal Sum
 *
 * Given a square matrix, return the sum of the primary and secondary diagonals.
 * If an element belongs to both diagonals (center element in odd-sized matrix), count it only once.
 *
 * Approach:
 * 1. Iterate through rows and add primary diagonal elements (matrix[i][i]).
 * 2. Add secondary diagonal elements (matrix[i][n - i - 1]).
 * 3. Avoid double-counting the center element.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class MatrixDiagonalSum {
    public int diagonalSum(int[][] matrix) {
        int n = matrix.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += matrix[i][i];
            sum += matrix[i][n - i - 1];
        }
        if (n % 2 == 1) {
            sum -= matrix[n / 2][n / 2];
        }
        return sum;
    }

    public static void main(String[] args) {
        MatrixDiagonalSum solution = new MatrixDiagonalSum();
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println(solution.diagonalSum(matrix)); // 25
    }
}
