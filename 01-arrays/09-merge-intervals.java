/**
 * Problem 9: Merge Intervals
 * 
 * Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals,
 * and return an array of the non-overlapping intervals that cover all the intervals in the input.
 * 
 * Approach:
 * 1. Sort intervals by start time
 * 2. Iterate through sorted intervals
 * 3. If current interval overlaps with previous, merge them
 * 4. Otherwise, add current interval to result
 * 
 * Time Complexity: O(n log n) - sorting dominates
 * Space Complexity: O(1) - ignoring the output array
 */

import java.util.*;

public class MergeIntervals {
    
    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return intervals;
        }
        
        // Sort intervals by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        
        List<int[]> result = new ArrayList<>();
        int[] current = intervals[0];
        
        for (int i = 1; i < intervals.length; i++) {
            if (current[1] >= intervals[i][0]) {
                // Overlapping intervals, merge them
                current[1] = Math.max(current[1], intervals[i][1]);
            } else {
                // No overlap, add current to result and start new interval
                result.add(current);
                current = intervals[i];
            }
        }
        
        // Add the last interval
        result.add(current);
        
        return result.toArray(new int[result.size()][]);
    }
    
    // Alternative approach using stack
    public int[][] mergeWithStack(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return intervals;
        }
        
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        
        Stack<int[]> stack = new Stack<>();
        stack.push(intervals[0]);
        
        for (int i = 1; i < intervals.length; i++) {
            int[] top = stack.peek();
            
            if (top[1] < intervals[i][0]) {
                // No overlap
                stack.push(intervals[i]);
            } else if (top[1] < intervals[i][1]) {
                // Overlap, merge
                top[1] = intervals[i][1];
            }
        }
        
        return stack.toArray(new int[stack.size()][]);
    }
    
    // Method to check if two intervals overlap
    private boolean isOverlapping(int[] interval1, int[] interval2) {
        return interval1[1] >= interval2[0] && interval2[1] >= interval1[0];
    }
    
    // Method to merge two intervals
    private int[] mergeTwoIntervals(int[] interval1, int[] interval2) {
        return new int[]{
            Math.min(interval1[0], interval2[0]),
            Math.max(interval1[1], interval2[1])
        };
    }
    
    public static void main(String[] args) {
        MergeIntervals solution = new MergeIntervals();
        
        // Test case 1
        int[][] intervals1 = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] result1 = solution.merge(intervals1);
        System.out.println("Test 1: " + java.util.Arrays.deepToString(result1));
        // Expected: [[1, 6], [8, 10], [15, 18]]
        
        // Test case 2
        int[][] intervals2 = {{1, 4}, {4, 5}};
        int[][] result2 = solution.merge(intervals2);
        System.out.println("Test 2: " + java.util.Arrays.deepToString(result2));
        // Expected: [[1, 5]]
        
        // Test case 3
        int[][] intervals3 = {{1, 4}, {0, 4}};
        int[][] result3 = solution.merge(intervals3);
        System.out.println("Test 3: " + java.util.Arrays.deepToString(result3));
        // Expected: [[0, 4]]
    }
}
