/**
 * Problem 45: Rotate Image (Matrix)
 *
 * Given an n x n 2D matrix representing an image, rotate the image by 90 degrees clockwise in-place.
 *
 * Approach:
 * 1. Transpose the matrix (swap across diagonal).
 * 2. Reverse each row to complete the rotation.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 */

public class RotateImageMatrix {
    public void rotate(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix.length != matrix[0].length) {
            return;
        }

        int n = matrix.length;
        // Transpose
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Reverse each row
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        RotateImageMatrix solution = new RotateImageMatrix();
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        solution.rotate(matrix);
        // matrix becomes [[7,4,1],[8,5,2],[9,6,3]]
    }
}
