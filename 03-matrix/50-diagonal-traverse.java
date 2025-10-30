/**
 * Problem 50: Diagonal Traverse
 *
 * Given an m x n matrix, return all elements of the matrix in a diagonal order.
 *
 * Approach:
 * 1. Traverse diagonals by keeping track of sum of indices (r + c).
 * 2. For every diagonal, determine start row and column and direction.
 * 3. Use a flag to alternate between upwards and downwards traversal.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(1) excluding the output array.
 */

public class DiagonalTraverse {
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] result = new int[m * n];
        int index = 0;

        for (int diagonal = 0; diagonal < m + n - 1; diagonal++) {
            int row = diagonal < n ? 0 : diagonal - n + 1;
            int col = diagonal < n ? diagonal : n - 1;

            if (diagonal % 2 == 0) {
                // Traverse upwards
                while (row < m && col >= 0) {
                    result[index++] = mat[row][col];
                    row++;
                    col--;
                }
            } else {
                // Traverse downwards
                row = diagonal < m ? diagonal : m - 1;
                col = diagonal < m ? 0 : diagonal - m + 1;
                while (row >= 0 && col < n) {
                    result[index++] = mat[row][col];
                    row--;
                    col++;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        DiagonalTraverse solution = new DiagonalTraverse();
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int[] order = solution.findDiagonalOrder(mat);
        // order = [1,2,4,7,5,3,6,8,9]
    }
}
