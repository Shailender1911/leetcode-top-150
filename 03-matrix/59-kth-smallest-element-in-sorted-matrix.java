/**
 * Problem 59: Kth Smallest Element in Sorted Matrix
 *
 * Given an n x n matrix where each row and column is sorted in ascending order,
 * return the kth smallest element.
 *
 * Approach:
 * 1. Binary search on the value range between smallest and largest elements in the matrix.
 * 2. For each mid value, count how many elements are <= mid using upper bound per row.
 * 3. Adjust search space until convergence.
 *
 * Time Complexity: O(n * log(maxVal-minVal))
 * Space Complexity: O(1)
 */

public class KthSmallestElementInSortedMatrix {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int low = matrix[0][0];
        int high = matrix[n - 1][n - 1];

        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = countLessEqual(matrix, mid);
            if (count < k) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    private int countLessEqual(int[][] matrix, int target) {
        int count = 0;
        int n = matrix.length;
        int row = n - 1;
        int col = 0;

        while (row >= 0 && col < n) {
            if (matrix[row][col] <= target) {
                count += row + 1;
                col++;
            } else {
                row--;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        KthSmallestElementInSortedMatrix solution = new KthSmallestElementInSortedMatrix();
        int[][] matrix = {
            {1, 5, 9},
            {10, 11, 13},
            {12, 13, 15}
        };
        System.out.println(solution.kthSmallest(matrix, 8)); // 13
    }
}
