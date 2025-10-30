/**
 * Problem 53: Find Row with Max 1s
 *
 * Given a binary matrix where each row is sorted in non-decreasing order (0s followed by 1s),
 * find the index of the row that contains the maximum number of 1s. If multiple rows have the
 * same number of 1s, return the smallest index. If no 1s are present, return -1.
 *
 * Approach:
 * 1. Start from the top-right corner of the matrix.
 * 2. Move left while encountering 1s to count them and track the row index.
 * 3. Move down when encountering 0s to explore next row without re-counting columns.
 *
 * Time Complexity: O(m + n)
 * Space Complexity: O(1)
 */

public class FindRowWithMaxOnes {
    public int rowWithMax1s(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int rowIndex = -1;
        int col = n - 1;

        for (int row = 0; row < m; row++) {
            while (col >= 0 && matrix[row][col] == 1) {
                col--;
                rowIndex = row;
            }
        }
        return rowIndex;
    }

    public static void main(String[] args) {
        FindRowWithMaxOnes solution = new FindRowWithMaxOnes();
        int[][] matrix = {
            {0, 0, 0, 1},
            {0, 1, 1, 1},
            {1, 1, 1, 1},
            {0, 0, 0, 0}
        };
        System.out.println(solution.rowWithMax1s(matrix)); // 2
    }
}
