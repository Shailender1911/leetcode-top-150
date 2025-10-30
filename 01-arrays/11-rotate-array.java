/**
 * Problem 11: Rotate Array
 * 
 * Given an array, rotate the array to the right by k steps, where k is non-negative.
 * 
 * Approach:
 * 1. Reverse the entire array
 * 2. Reverse the first k elements
 * 3. Reverse the remaining elements
 * This gives us the rotated array
 * 
 * Time Complexity: O(n) - three passes through the array
 * Space Complexity: O(1) - in-place rotation
 */

public class RotateArray {
    
    public void rotate(int[] nums, int k) {
        if (nums == null || nums.length <= 1 || k == 0) {
            return;
        }
        
        int n = nums.length;
        k = k % n; // Handle k > n
        
        // Reverse the entire array
        reverse(nums, 0, n - 1);
        
        // Reverse the first k elements
        reverse(nums, 0, k - 1);
        
        // Reverse the remaining elements
        reverse(nums, k, n - 1);
    }
    
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
    
    // Alternative approach using extra array
    public void rotateWithExtraArray(int[] nums, int k) {
        if (nums == null || nums.length <= 1 || k == 0) {
            return;
        }
        
        int n = nums.length;
        k = k % n;
        
        int[] result = new int[n];
        
        for (int i = 0; i < n; i++) {
            result[(i + k) % n] = nums[i];
        }
        
        System.arraycopy(result, 0, nums, 0, n);
    }
    
    // Cyclic replacement approach
    public void rotateCyclic(int[] nums, int k) {
        if (nums == null || nums.length <= 1 || k == 0) {
            return;
        }
        
        int n = nums.length;
        k = k % n;
        int count = 0;
        
        for (int start = 0; count < n; start++) {
            int current = start;
            int prev = nums[start];
            
            do {
                int next = (current + k) % n;
                int temp = nums[next];
                nums[next] = prev;
                prev = temp;
                current = next;
                count++;
            } while (start != current);
        }
    }
    
    public static void main(String[] args) {
        RotateArray solution = new RotateArray();
        
        // Test case 1
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7};
        int k1 = 3;
        solution.rotate(nums1, k1);
        System.out.println("Test 1: " + java.util.Arrays.toString(nums1));
        // Expected: [5, 6, 7, 1, 2, 3, 4]
        
        // Test case 2
        int[] nums2 = {-1, -100, 3, 99};
        int k2 = 2;
        solution.rotate(nums2, k2);
        System.out.println("Test 2: " + java.util.Arrays.toString(nums2));
        // Expected: [3, 99, -1, -100]
        
        // Test case 3
        int[] nums3 = {1, 2};
        int k3 = 1;
        solution.rotate(nums3, k3);
        System.out.println("Test 3: " + java.util.Arrays.toString(nums3));
        // Expected: [2, 1]
    }
}
