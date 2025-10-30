/**
 * Problem 43: Search a 2D Matrix
 *
 * You are given an m x n matrix where each row is sorted ascendingly and the first
 * integer of each row is greater than the last integer of the previous row.
 * Determine if a target value exists in the matrix.
 *
 * Approach:
 * 1. Treat the matrix as a flattened sorted array.
 * 2. Use binary search over the range [0, m * n - 1].
 * 3. Map the 1D index back to 2D coordinates during search.
 *
 * Time Complexity: O(log(m * n))
 * Space Complexity: O(1)
 */

public class SearchA2DMatrix {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        int left = 0;
        int right = rows * cols - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int row = mid / cols;
            int col = mid % cols;
            int value = matrix[row][col];

            if (value == target) {
                return true;
            } else if (value < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        SearchA2DMatrix solution = new SearchA2DMatrix();
        int[][] matrix = {
            {1, 3, 5, 7},
            {10, 11, 16, 20},
            {23, 30, 34, 60}
        };
        System.out.println(solution.searchMatrix(matrix, 3)); // true
        System.out.println(solution.searchMatrix(matrix, 13)); // false
    }
}
