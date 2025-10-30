/**
 * Problem 52: Boolean Matrix Problem
 *
 * Given a boolean matrix mat of size m x n, if mat[i][j] is 1 then set all elements
 * of row i and column j to 1. Do the transformation in-place if possible.
 *
 * Approach:
 * 1. Use first row and first column to store markers indicating which rows/columns need to be set to 1.
 * 2. Track whether the first row and first column originally contained a 1 to restore them at the end.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(1)
 */

public class BooleanMatrixProblem {
    public void modifyMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        boolean firstRowHasOne = false;
        boolean firstColHasOne = false;

        for (int j = 0; j < n; j++) {
            if (mat[0][j] == 1) {
                firstRowHasOne = true;
                break;
            }
        }
        for (int i = 0; i < m; i++) {
            if (mat[i][0] == 1) {
                firstColHasOne = true;
                break;
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (mat[i][j] == 1) {
                    mat[i][0] = 1;
                    mat[0][j] = 1;
                }
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (mat[i][0] == 1 || mat[0][j] == 1) {
                    mat[i][j] = 1;
                }
            }
        }

        if (firstRowHasOne) {
            for (int j = 0; j < n; j++) {
                mat[0][j] = 1;
            }
        }
        if (firstColHasOne) {
            for (int i = 0; i < m; i++) {
                mat[i][0] = 1;
            }
        }
    }

    public static void main(String[] args) {
        BooleanMatrixProblem solution = new BooleanMatrixProblem();
        int[][] mat = {
            {1, 0, 0},
            {0, 0, 0},
            {0, 0, 1}
        };
        solution.modifyMatrix(mat);
        // mat becomes all ones in rows 0 and 2, and columns 0 and 2.
    }
}
