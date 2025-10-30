/**
 * Problem 57: Find Median in Row-wise Sorted Matrix
 *
 * Given an m x n matrix where each row is sorted, find the median of the matrix.
 * The total number of elements (m * n) is always odd.
 *
 * Approach:
 * 1. Use binary search on the value range between the global minimum and maximum.
 * 2. For each mid value, count how many elements are less than or equal to mid using upper bound per row.
 * 3. Adjust search range based on the count until the median is found.
 *
 * Time Complexity: O(m * log(maxVal) * log n)
 * Space Complexity: O(1)
 */

import java.util.*;

public class FindMedianInRowWiseSortedMatrix {
    public int findMedian(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        int minVal = matrix[0][0];
        int maxVal = matrix[0][n - 1];
        for (int i = 1; i < m; i++) {
            minVal = Math.min(minVal, matrix[i][0]);
            maxVal = Math.max(maxVal, matrix[i][n - 1]);
        }

        int desired = (m * n + 1) / 2;
        while (minVal < maxVal) {
            int mid = minVal + (maxVal - minVal) / 2;
            int count = 0;
            for (int[] row : matrix) {
                count += upperBound(row, mid);
            }
            if (count < desired) {
                minVal = mid + 1;
            } else {
                maxVal = mid;
            }
        }
        return minVal;
    }

    private int upperBound(int[] row, int target) {
        int left = 0;
        int right = row.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (row[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        FindMedianInRowWiseSortedMatrix solution = new FindMedianInRowWiseSortedMatrix();
        int[][] matrix = {
            {1, 3, 5},
            {2, 6, 9},
            {3, 6, 9}
        };
        System.out.println(solution.findMedian(matrix)); // 5
    }
}
