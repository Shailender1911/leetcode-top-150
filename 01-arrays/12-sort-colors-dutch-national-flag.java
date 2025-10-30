/**
 * Problem 12: Sort Colors (Dutch National Flag)
 * 
 * Given an array nums with n objects colored red, white, or blue, sort them in-place so that 
 * objects of the same color are adjacent, with the colors in the order red, white, and blue.
 * We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.
 * 
 * Approach:
 * 1. Use three pointers: low, mid, high
 * 2. low: boundary of 0s, mid: current element, high: boundary of 2s
 * 3. If nums[mid] is 0, swap with low and increment both
 * 4. If nums[mid] is 1, just increment mid
 * 5. If nums[mid] is 2, swap with high and decrement high
 * 
 * Time Complexity: O(n) - single pass through the array
 * Space Complexity: O(1) - in-place sorting
 */

public class SortColors {
    
    public void sortColors(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int low = 0;    // Boundary of 0s
        int mid = 0;    // Current element
        int high = nums.length - 1;  // Boundary of 2s
        
        while (mid <= high) {
            if (nums[mid] == 0) {
                // Swap with low and move both pointers
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                // 1 is in correct position, just move mid
                mid++;
            } else { // nums[mid] == 2
                // Swap with high and move high pointer
                swap(nums, mid, high);
                high--;
                // Don't increment mid because we need to check the swapped element
            }
        }
    }
    
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    
    // Alternative approach using counting sort
    public void sortColorsCounting(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        int count0 = 0, count1 = 0, count2 = 0;
        
        // Count occurrences of each color
        for (int num : nums) {
            if (num == 0) count0++;
            else if (num == 1) count1++;
            else count2++;
        }
        
        // Fill the array with sorted colors
        int index = 0;
        for (int i = 0; i < count0; i++) {
            nums[index++] = 0;
        }
        for (int i = 0; i < count1; i++) {
            nums[index++] = 1;
        }
        for (int i = 0; i < count2; i++) {
            nums[index++] = 2;
        }
    }
    
    // Two-pass approach
    public void sortColorsTwoPass(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        
        // First pass: move all 0s to the beginning
        int pos = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                swap(nums, i, pos);
                pos++;
            }
        }
        
        // Second pass: move all 1s after 0s
        for (int i = pos; i < nums.length; i++) {
            if (nums[i] == 1) {
                swap(nums, i, pos);
                pos++;
            }
        }
    }
    
    public static void main(String[] args) {
        SortColors solution = new SortColors();
        
        // Test case 1
        int[] nums1 = {2, 0, 2, 1, 1, 0};
        solution.sortColors(nums1);
        System.out.println("Test 1: " + java.util.Arrays.toString(nums1));
        // Expected: [0, 0, 1, 1, 2, 2]
        
        // Test case 2
        int[] nums2 = {2, 0, 1};
        solution.sortColors(nums2);
        System.out.println("Test 2: " + java.util.Arrays.toString(nums2));
        // Expected: [0, 1, 2]
        
        // Test case 3
        int[] nums3 = {0};
        solution.sortColors(nums3);
        System.out.println("Test 3: " + java.util.Arrays.toString(nums3));
        // Expected: [0]
        
        // Test case 4
        int[] nums4 = {1};
        solution.sortColors(nums4);
        System.out.println("Test 4: " + java.util.Arrays.toString(nums4));
        // Expected: [1]
    }
}
