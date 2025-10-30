/**
 * Problem 5: Maximum Product Subarray
 * 
 * Given an integer array nums, find a contiguous non-empty subarray within the array 
 * that has the largest product, and return the product.
 * 
 * Approach:
 * 1. Keep track of both maximum and minimum product ending at current position
 * 2. Handle negative numbers by swapping max and min when encountering negative
 * 3. Update global maximum product
 * 
 * Time Complexity: O(n) - single pass through the array
 * Space Complexity: O(1) - only using a few variables
 */

public class MaximumProductSubarray {
    
    public int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int maxProduct = nums[0];
        int maxSoFar = nums[0];
        int minSoFar = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            int current = nums[i];
            
            // If current is negative, swap max and min
            if (current < 0) {
                int temp = maxSoFar;
                maxSoFar = minSoFar;
                minSoFar = temp;
            }
            
            // Update max and min products ending at current position
            maxSoFar = Math.max(current, maxSoFar * current);
            minSoFar = Math.min(current, minSoFar * current);
            
            // Update global maximum
            maxProduct = Math.max(maxProduct, maxSoFar);
        }
        
        return maxProduct;
    }
    
    // Alternative approach using two passes
    public int maxProductTwoPass(int[] nums) {
        int n = nums.length;
        int maxProduct = Integer.MIN_VALUE;
        
        // Forward pass
        int product = 1;
        for (int i = 0; i < n; i++) {
            product *= nums[i];
            maxProduct = Math.max(maxProduct, product);
            if (product == 0) product = 1;
        }
        
        // Backward pass
        product = 1;
        for (int i = n - 1; i >= 0; i--) {
            product *= nums[i];
            maxProduct = Math.max(maxProduct, product);
            if (product == 0) product = 1;
        }
        
        return maxProduct;
    }
    
    public static void main(String[] args) {
        MaximumProductSubarray solution = new MaximumProductSubarray();
        
        // Test case 1
        int[] nums1 = {2, 3, -2, 4};
        int result1 = solution.maxProduct(nums1);
        System.out.println("Test 1: " + result1); // Expected: 6
        
        // Test case 2
        int[] nums2 = {-2, 0, -1};
        int result2 = solution.maxProduct(nums2);
        System.out.println("Test 2: " + result2); // Expected: 0
        
        // Test case 3
        int[] nums3 = {-2, 3, -4};
        int result3 = solution.maxProduct(nums3);
        System.out.println("Test 3: " + result3); // Expected: 24
    }
}
