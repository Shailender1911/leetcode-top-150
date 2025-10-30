/**
 * Problem 16: Maximum Sum Circular Subarray
 * 
 * Given a circular integer array nums of length n, return the maximum possible sum of a 
 * non-empty subarray of nums.
 * 
 * Approach:
 * 1. Case 1: Maximum subarray is not circular (use Kadane's algorithm)
 * 2. Case 2: Maximum subarray is circular (total sum - minimum subarray)
 * 3. Return the maximum of both cases
 * 4. Handle edge case where all elements are negative
 * 
 * Time Complexity: O(n) - three passes through the array
 * Space Complexity: O(1) - only using a few variables
 */

public class MaximumSumCircularSubarray {
    
    public int maxSubarraySumCircular(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int n = nums.length;
        
        // Case 1: Maximum subarray is not circular (use Kadane's algorithm)
        int maxKadane = kadane(nums);
        
        // Case 2: Maximum subarray is circular
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        // Invert the array and find minimum subarray
        int[] invertedNums = new int[n];
        for (int i = 0; i < n; i++) {
            invertedNums[i] = -nums[i];
        }
        
        int maxInverted = kadane(invertedNums);
        int maxCircular = totalSum + maxInverted;
        
        // Handle edge case where all elements are negative
        if (maxCircular == 0) {
            return maxKadane;
        }
        
        return Math.max(maxKadane, maxCircular);
    }
    
    private int kadane(int[] nums) {
        int maxSoFar = nums[0];
        int maxEndingHere = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            maxEndingHere = Math.max(nums[i], maxEndingHere + nums[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }
        
        return maxSoFar;
    }
    
    // Alternative approach using single pass
    public int maxSubarraySumCircularSinglePass(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int n = nums.length;
        int maxSum = nums[0];
        int minSum = nums[0];
        int currentMax = nums[0];
        int currentMin = nums[0];
        int totalSum = nums[0];
        
        for (int i = 1; i < n; i++) {
            totalSum += nums[i];
            
            // Kadane's algorithm for maximum subarray
            currentMax = Math.max(nums[i], currentMax + nums[i]);
            maxSum = Math.max(maxSum, currentMax);
            
            // Kadane's algorithm for minimum subarray
            currentMin = Math.min(nums[i], currentMin + nums[i]);
            minSum = Math.min(minSum, currentMin);
        }
        
        // Handle edge case where all elements are negative
        if (totalSum == minSum) {
            return maxSum;
        }
        
        return Math.max(maxSum, totalSum - minSum);
    }
    
    // Alternative approach using prefix sums
    public int maxSubarraySumCircularPrefixSum(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int n = nums.length;
        int[] prefixSum = new int[2 * n + 1];
        
        // Create circular array by duplicating the array
        for (int i = 0; i < 2 * n; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i % n];
        }
        
        int maxSum = Integer.MIN_VALUE;
        
        // Use deque to maintain minimum prefix sum in sliding window
        java.util.Deque<Integer> deque = new java.util.ArrayDeque<>();
        deque.offer(0);
        
        for (int i = 1; i <= 2 * n; i++) {
            // Remove indices outside the window
            while (!deque.isEmpty() && deque.peekFirst() < i - n) {
                deque.pollFirst();
            }
            
            // Calculate maximum sum ending at position i
            if (!deque.isEmpty()) {
                maxSum = Math.max(maxSum, prefixSum[i] - prefixSum[deque.peekFirst()]);
            }
            
            // Remove indices with larger prefix sum
            while (!deque.isEmpty() && prefixSum[deque.peekLast()] >= prefixSum[i]) {
                deque.pollLast();
            }
            
            deque.offerLast(i);
        }
        
        return maxSum;
    }
    
    public static void main(String[] args) {
        MaximumSumCircularSubarray solution = new MaximumSumCircularSubarray();
        
        // Test case 1
        int[] nums1 = {1, -2, 3, -2};
        int result1 = solution.maxSubarraySumCircular(nums1);
        System.out.println("Test 1: " + result1); // Expected: 3
        
        // Test case 2
        int[] nums2 = {5, -3, 5};
        int result2 = solution.maxSubarraySumCircular(nums2);
        System.out.println("Test 2: " + result2); // Expected: 10
        
        // Test case 3
        int[] nums3 = {-3, -2, -3};
        int result3 = solution.maxSubarraySumCircular(nums3);
        System.out.println("Test 3: " + result3); // Expected: -2
        
        // Test case 4
        int[] nums4 = {3, -1, 2, -1};
        int result4 = solution.maxSubarraySumCircular(nums4);
        System.out.println("Test 4: " + result4); // Expected: 4
        
        // Test case 5 - using single pass approach
        int[] nums5 = {1, 2, 3, 4, 5};
        int result5 = solution.maxSubarraySumCircularSinglePass(nums5);
        System.out.println("Test 5 (single pass): " + result5); // Expected: 15
    }
}
