/**
 * Problem 49: Matrix Block Sum
 *
 * Given a matrix mat and an integer K, return a matrix answer where answer[i][j]
 * is the sum of all elements mat[r][c] for which |r - i| <= K and |c - j| <= K.
 *
 * Approach:
 * 1. Build 2D prefix sum matrix where prefix[i][j] stores sum of elements in rectangle (0,0) to (i-1,j-1).
 * 2. For each cell, compute boundaries clamped to matrix dimensions.
 * 3. Use prefix sums to compute block sum in O(1) for each cell.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n)
 */

public class MatrixBlockSum {
    public int[][] matrixBlockSum(int[][] mat, int K) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] prefix = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                prefix[i][j] = mat[i - 1][j - 1]
                        + prefix[i - 1][j]
                        + prefix[i][j - 1]
                        - prefix[i - 1][j - 1];
            }
        }

        int[][] result = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int r1 = Math.max(0, i - K);
                int c1 = Math.max(0, j - K);
                int r2 = Math.min(m - 1, i + K);
                int c2 = Math.min(n - 1, j + K);

                result[i][j] = getSum(prefix, r1, c1, r2, c2);
            }
        }
        return result;
    }

    private int getSum(int[][] prefix, int r1, int c1, int r2, int c2) {
        int i1 = r1;
        int j1 = c1;
        int i2 = r2 + 1;
        int j2 = c2 + 1;
        return prefix[i2][j2] - prefix[i1][j2] - prefix[i2][j1] + prefix[i1][j1];
    }

    public static void main(String[] args) {
        MatrixBlockSum solution = new MatrixBlockSum();
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int[][] ans = solution.matrixBlockSum(mat, 1);
        // ans should be [[12,21,16],[27,45,33],[24,39,28]]
    }
}
