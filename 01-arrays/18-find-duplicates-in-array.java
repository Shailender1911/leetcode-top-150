/**
 * Problem 18: Find Duplicates in Array
 * 
 * Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.
 * There is only one repeated number in nums, return this repeated number.
 * 
 * Approach:
 * 1. Use Floyd's cycle detection algorithm (tortoise and hare)
 * 2. Treat the array as a linked list where nums[i] points to nums[nums[i]]
 * 3. Find the cycle and then find the start of the cycle
 * 
 * Time Complexity: O(n) - two passes through the array
 * Space Complexity: O(1) - only using a few variables
 */

import java.util.*;

public class FindDuplicatesInArray {
    
    public int findDuplicate(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return -1;
        }
        
        // Phase 1: Find the intersection point in the cycle
        int tortoise = nums[0];
        int hare = nums[0];
        
        do {
            tortoise = nums[tortoise];
            hare = nums[nums[hare]];
        } while (tortoise != hare);
        
        // Phase 2: Find the entrance to the cycle
        tortoise = nums[0];
        while (tortoise != hare) {
            tortoise = nums[tortoise];
            hare = nums[hare];
        }
        
        return tortoise;
    }
    
    // Alternative approach using HashSet
    public int findDuplicateHashSet(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return -1;
        }
        
        Set<Integer> seen = new HashSet<>();
        
        for (int num : nums) {
            if (seen.contains(num)) {
                return num;
            }
            seen.add(num);
        }
        
        return -1;
    }
    
    // Alternative approach using sorting
    public int findDuplicateSorting(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return -1;
        }
        
        Arrays.sort(nums);
        
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return nums[i];
            }
        }
        
        return -1;
    }
    
    // Alternative approach using binary search
    public int findDuplicateBinarySearch(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return -1;
        }
        
        int left = 1;
        int right = nums.length - 1;
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            int count = 0;
            
            // Count numbers <= mid
            for (int num : nums) {
                if (num <= mid) {
                    count++;
                }
            }
            
            if (count > mid) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
    
    // Alternative approach using array as hash table
    public int findDuplicateArrayHash(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return -1;
        }
        
        for (int i = 0; i < nums.length; i++) {
            int index = Math.abs(nums[i]);
            
            if (nums[index] < 0) {
                return index;
            }
            
            nums[index] = -nums[index];
        }
        
        return -1;
    }
    
    // Find all duplicates in array
    public List<Integer> findAllDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();
        
        if (nums == null || nums.length <= 1) {
            return result;
        }
        
        for (int i = 0; i < nums.length; i++) {
            int index = Math.abs(nums[i]) - 1;
            
            if (nums[index] < 0) {
                result.add(index + 1);
            } else {
                nums[index] = -nums[index];
            }
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        FindDuplicatesInArray solution = new FindDuplicatesInArray();
        
        // Test case 1
        int[] nums1 = {1, 3, 4, 2, 2};
        int result1 = solution.findDuplicate(nums1);
        System.out.println("Test 1: " + result1); // Expected: 2
        
        // Test case 2
        int[] nums2 = {3, 1, 3, 4, 2};
        int result2 = solution.findDuplicate(nums2);
        System.out.println("Test 2: " + result2); // Expected: 3
        
        // Test case 3
        int[] nums3 = {1, 1};
        int result3 = solution.findDuplicate(nums3);
        System.out.println("Test 3: " + result3); // Expected: 1
        
        // Test case 4 - using HashSet approach
        int[] nums4 = {1, 1, 2};
        int result4 = solution.findDuplicateHashSet(nums4);
        System.out.println("Test 4 (HashSet): " + result4); // Expected: 1
        
        // Test case 5 - find all duplicates
        int[] nums5 = {4, 3, 2, 7, 8, 2, 3, 1};
        List<Integer> allDuplicates = solution.findAllDuplicates(nums5);
        System.out.println("Test 5 (all duplicates): " + allDuplicates); // Expected: [2, 3]
    }
}
