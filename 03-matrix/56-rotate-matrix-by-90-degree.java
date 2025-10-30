/**
 * Problem 56: Rotate Matrix by 90 Degree
 *
 * Rotate a square matrix by 90 degrees clockwise in-place.
 *
 * Approach:
 * 1. Process the matrix layer by layer from outermost to innermost.
 * 2. For each layer, perform four-way swaps of elements corresponding to rotation.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 */

public class RotateMatrixBy90Degree {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int layer = 0; layer < n / 2; layer++) {
            int first = layer;
            int last = n - layer - 1;
            for (int i = first; i < last; i++) {
                int offset = i - first;
                int top = matrix[first][i];

                matrix[first][i] = matrix[last - offset][first];
                matrix[last - offset][first] = matrix[last][last - offset];
                matrix[last][last - offset] = matrix[i][last];
                matrix[i][last] = top;
            }
        }
    }

    public static void main(String[] args) {
        RotateMatrixBy90Degree solution = new RotateMatrixBy90Degree();
        int[][] matrix = {
            {1, 2},
            {3, 4}
        };
        solution.rotate(matrix);
        // matrix becomes [[3,1],[4,2]]
    }
}
