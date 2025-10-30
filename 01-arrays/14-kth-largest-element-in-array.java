/**
 * Problem 14: Kth Largest Element in an Array
 * 
 * Given an integer array nums and an integer k, return the kth largest element in the array.
 * Note that it is the kth largest element in sorted order, not the kth distinct element.
 * 
 * Approach:
 * 1. Use QuickSelect algorithm (similar to QuickSort)
 * 2. Partition the array around a pivot
 * 3. If pivot is at kth position, return it
 * 4. Otherwise, recurse on the appropriate half
 * 
 * Time Complexity: O(n) average case, O(n²) worst case
 * Space Complexity: O(1) - in-place algorithm
 */

import java.util.*;

public class KthLargestElement {
    
    public int findKthLargest(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid input");
        }
        
        return quickSelect(nums, 0, nums.length - 1, nums.length - k);
    }
    
    private int quickSelect(int[] nums, int left, int right, int k) {
        if (left == right) {
            return nums[left];
        }
        
        int pivotIndex = partition(nums, left, right);
        
        if (k == pivotIndex) {
            return nums[k];
        } else if (k < pivotIndex) {
            return quickSelect(nums, left, pivotIndex - 1, k);
        } else {
            return quickSelect(nums, pivotIndex + 1, right, k);
        }
    }
    
    private int partition(int[] nums, int left, int right) {
        int pivot = nums[right];
        int i = left;
        
        for (int j = left; j < right; j++) {
            if (nums[j] <= pivot) {
                swap(nums, i, j);
                i++;
            }
        }
        
        swap(nums, i, right);
        return i;
    }
    
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    
    // Alternative approach using PriorityQueue (Min Heap)
    public int findKthLargestHeap(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid input");
        }
        
        // Use min heap of size k
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        
        return minHeap.peek();
    }
    
    // Alternative approach using sorting
    public int findKthLargestSorting(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid input");
        }
        
        Arrays.sort(nums);
        return nums[nums.length - k];
    }
    
    // Alternative approach using counting sort (for small range of numbers)
    public int findKthLargestCountingSort(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid input");
        }
        
        // Find min and max values
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        
        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }
        
        // Create count array
        int[] count = new int[max - min + 1];
        for (int num : nums) {
            count[num - min]++;
        }
        
        // Find kth largest element
        int elementsSeen = 0;
        for (int i = count.length - 1; i >= 0; i--) {
            elementsSeen += count[i];
            if (elementsSeen >= k) {
                return i + min;
            }
        }
        
        return -1; // Should not reach here
    }
    
    public static void main(String[] args) {
        KthLargestElement solution = new KthLargestElement();
        
        // Test case 1
        int[] nums1 = {3, 2, 1, 5, 6, 4};
        int k1 = 2;
        int result1 = solution.findKthLargest(nums1, k1);
        System.out.println("Test 1: " + result1); // Expected: 5
        
        // Test case 2
        int[] nums2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        int k2 = 4;
        int result2 = solution.findKthLargest(nums2, k2);
        System.out.println("Test 2: " + result2); // Expected: 4
        
        // Test case 3
        int[] nums3 = {1};
        int k3 = 1;
        int result3 = solution.findKthLargest(nums3, k3);
        System.out.println("Test 3: " + result3); // Expected: 1
        
        // Test case 4 - using heap approach
        int[] nums4 = {7, 10, 4, 3, 20, 15};
        int k4 = 3;
        int result4 = solution.findKthLargestHeap(nums4, k4);
        System.out.println("Test 4 (heap): " + result4); // Expected: 10
    }
}
