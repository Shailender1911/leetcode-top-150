/**
 * Problem 13: Equilibrium Index
 * 
 * Find the equilibrium index of an array. An equilibrium index is an index such that 
 * the sum of elements at lower indices is equal to the sum of elements at higher indices.
 * 
 * Approach:
 * 1. Calculate total sum of the array
 * 2. For each index, calculate left sum and right sum
 * 3. Right sum = total sum - left sum - current element
 * 4. If left sum equals right sum, return the index
 * 
 * Time Complexity: O(n) - two passes through the array
 * Space Complexity: O(1) - only using a few variables
 */

public class EquilibriumIndex {
    
    public int findEquilibriumIndex(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        // Calculate total sum
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        int leftSum = 0;
        
        for (int i = 0; i < nums.length; i++) {
            // Right sum = total sum - left sum - current element
            int rightSum = totalSum - leftSum - nums[i];
            
            if (leftSum == rightSum) {
                return i;
            }
            
            leftSum += nums[i];
        }
        
        return -1; // No equilibrium index found
    }
    
    // Find all equilibrium indices
    public java.util.List<Integer> findAllEquilibriumIndices(int[] nums) {
        java.util.List<Integer> result = new java.util.ArrayList<>();
        
        if (nums == null || nums.length == 0) {
            return result;
        }
        
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        int leftSum = 0;
        
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];
            
            if (leftSum == rightSum) {
                result.add(i);
            }
            
            leftSum += nums[i];
        }
        
        return result;
    }
    
    // Alternative approach using prefix sums
    public int findEquilibriumIndexPrefixSum(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        int n = nums.length;
        int[] prefixSum = new int[n + 1];
        
        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }
        
        int totalSum = prefixSum[n];
        
        for (int i = 0; i < n; i++) {
            int leftSum = prefixSum[i];
            int rightSum = totalSum - prefixSum[i + 1];
            
            if (leftSum == rightSum) {
                return i;
            }
        }
        
        return -1;
    }
    
    // Brute force approach (for comparison)
    public int findEquilibriumIndexBruteForce(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        
        for (int i = 0; i < nums.length; i++) {
            int leftSum = 0;
            int rightSum = 0;
            
            // Calculate left sum
            for (int j = 0; j < i; j++) {
                leftSum += nums[j];
            }
            
            // Calculate right sum
            for (int j = i + 1; j < nums.length; j++) {
                rightSum += nums[j];
            }
            
            if (leftSum == rightSum) {
                return i;
            }
        }
        
        return -1;
    }
    
    public static void main(String[] args) {
        EquilibriumIndex solution = new EquilibriumIndex();
        
        // Test case 1
        int[] nums1 = {-7, 1, 5, 2, -4, 3, 0};
        int result1 = solution.findEquilibriumIndex(nums1);
        System.out.println("Test 1: " + result1); // Expected: 3
        
        // Test case 2
        int[] nums2 = {1, 2, 3, 4, 5, 6};
        int result2 = solution.findEquilibriumIndex(nums2);
        System.out.println("Test 2: " + result2); // Expected: -1
        
        // Test case 3
        int[] nums3 = {1, -1, 1, -1, 1, -1, 1};
        int result3 = solution.findEquilibriumIndex(nums3);
        System.out.println("Test 3: " + result3); // Expected: 3
        
        // Test case 4 - find all equilibrium indices
        int[] nums4 = {0, -3, 5, -4, -2, 3, 1, 0};
        java.util.List<Integer> allIndices = solution.findAllEquilibriumIndices(nums4);
        System.out.println("Test 4 (all indices): " + allIndices); // Expected: [0, 3, 7]
    }
}
