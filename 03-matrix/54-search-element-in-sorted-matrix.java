/**
 * Problem 54: Search Element in Sorted Matrix
 *
 * Given an m x n matrix where each row and column is sorted in ascending order,
 * determine whether a target value exists in the matrix.
 *
 * Approach:
 * 1. Start from the top-right corner.
 * 2. If the current value is greater than target, move left; otherwise move down.
 * 3. Continue until the value is found or the indices go out of bounds.
 *
 * Time Complexity: O(m + n)
 * Space Complexity: O(1)
 */

public class SearchElementInSortedMatrix {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }

        int row = 0;
        int col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {
            int value = matrix[row][col];
            if (value == target) {
                return true;
            } else if (value > target) {
                col--;
            } else {
                row++;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        SearchElementInSortedMatrix solution = new SearchElementInSortedMatrix();
        int[][] matrix = {
            {1, 4, 7, 11},
            {2, 5, 8, 12},
            {3, 6, 9, 16},
            {10, 13, 14, 17}
        };
        System.out.println(solution.searchMatrix(matrix, 5));  // true
        System.out.println(solution.searchMatrix(matrix, 15)); // false
    }
}
