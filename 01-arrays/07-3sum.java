/**
 * Problem 7: 3Sum
 * 
 * Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] 
 * such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.
 * 
 * Approach:
 * 1. Sort the array first
 * 2. Fix one element and use two pointers for the other two
 * 3. Skip duplicates to avoid duplicate triplets
 * 4. Use two pointers technique for the remaining two elements
 * 
 * Time Complexity: O(n²) - nested loops
 * Space Complexity: O(1) - ignoring the output array
 */

import java.util.*;

public class ThreeSum {
    
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        
        if (nums == null || nums.length < 3) {
            return result;
        }
        
        // Sort the array
        Arrays.sort(nums);
        
        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicates for the first element
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            
            int left = i + 1;
            int right = nums.length - 1;
            int target = -nums[i];
            
            while (left < right) {
                int sum = nums[left] + nums[right];
                
                if (sum == target) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    
                    // Skip duplicates for the second element
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    
                    // Skip duplicates for the third element
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }
                    
                    left++;
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        
        return result;
    }
    
    // Alternative approach using HashSet (less efficient but easier to understand)
    public List<List<Integer>> threeSumHashSet(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        
        if (nums == null || nums.length < 3) {
            return result;
        }
        
        Arrays.sort(nums);
        Set<List<Integer>> seen = new HashSet<>();
        
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            
            Set<Integer> complement = new HashSet<>();
            
            for (int j = i + 1; j < nums.length; j++) {
                int target = -(nums[i] + nums[j]);
                
                if (complement.contains(target)) {
                    List<Integer> triplet = Arrays.asList(nums[i], target, nums[j]);
                    if (seen.add(triplet)) {
                        result.add(triplet);
                    }
                } else {
                    complement.add(nums[j]);
                }
            }
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        ThreeSum solution = new ThreeSum();
        
        // Test case 1
        int[] nums1 = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> result1 = solution.threeSum(nums1);
        System.out.println("Test 1: " + result1); // Expected: [[-1, -1, 2], [-1, 0, 1]]
        
        // Test case 2
        int[] nums2 = {0, 1, 1};
        List<List<Integer>> result2 = solution.threeSum(nums2);
        System.out.println("Test 2: " + result2); // Expected: []
        
        // Test case 3
        int[] nums3 = {0, 0, 0};
        List<List<Integer>> result3 = solution.threeSum(nums3);
        System.out.println("Test 3: " + result3); // Expected: [[0, 0, 0]]
    }
}
