/**
 * Problem 51: Transpose of a Matrix
 *
 * Given an m x n matrix, return the transpose of the matrix.
 *
 * Approach:
 * 1. Create a new matrix of size n x m.
 * 2. Set transpose[j][i] = matrix[i][j] for all valid indices.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n)
 */

public class TransposeOfAMatrix {
    public int[][] transpose(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] result = new int[n][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                result[j][i] = matrix[i][j];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        TransposeOfAMatrix solution = new TransposeOfAMatrix();
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };
        int[][] transposed = solution.transpose(matrix);
        // transposed = [[1,4],[2,5],[3,6]]
    }
}
