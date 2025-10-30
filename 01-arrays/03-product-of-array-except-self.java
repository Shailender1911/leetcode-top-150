/**
 * Problem 3: Product of Array Except Self
 * 
 * Given an integer array nums, return an array answer such that answer[i] is equal to 
 * the product of all the elements of nums except nums[i].
 * 
 * Approach:
 * 1. Use two passes: left pass and right pass
 * 2. Left pass: calculate product of all elements to the left of each index
 * 3. Right pass: multiply by product of all elements to the right of each index
 * 4. This avoids division and handles zeros properly
 * 
 * Time Complexity: O(n) - two passes through the array
 * Space Complexity: O(1) - output array doesn't count as extra space
 */

public class ProductOfArrayExceptSelf {
    
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        
        // First pass: calculate left products
        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }
        
        // Second pass: multiply by right products
        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * rightProduct;
            rightProduct *= nums[i];
        }
        
        return result;
    }
    
    // Alternative approach using division (handles zeros)
    public int[] productExceptSelfWithDivision(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        
        int product = 1;
        int zeroCount = 0;
        int zeroIndex = -1;
        
        // Calculate product and count zeros
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                zeroCount++;
                zeroIndex = i;
            } else {
                product *= nums[i];
            }
        }
        
        if (zeroCount > 1) {
            // All elements are 0
            return result;
        } else if (zeroCount == 1) {
            // Only the zero element has non-zero product
            result[zeroIndex] = product;
            return result;
        } else {
            // No zeros, use division
            for (int i = 0; i < n; i++) {
                result[i] = product / nums[i];
            }
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        ProductOfArrayExceptSelf solution = new ProductOfArrayExceptSelf();
        
        // Test case 1
        int[] nums1 = {1, 2, 3, 4};
        int[] result1 = solution.productExceptSelf(nums1);
        System.out.println("Test 1: " + java.util.Arrays.toString(result1)); // [24, 12, 8, 6]
        
        // Test case 2
        int[] nums2 = {-1, 1, 0, -3, 3};
        int[] result2 = solution.productExceptSelf(nums2);
        System.out.println("Test 2: " + java.util.Arrays.toString(result2)); // [0, 0, 9, 0, 0]
    }
}
