/**
 * Problem 10: Container With Most Water
 * 
 * Given n non-negative integers a1, a2, ..., an, where each represents a point at coordinate (i, ai).
 * n vertical lines are drawn such that the two endpoints of the line i is at (i, 0) and (i, ai).
 * Find two lines, which, together with the x-axis forms a container, such that the container contains the most water.
 * 
 * Approach:
 * 1. Use two pointers from both ends
 * 2. Calculate area with current pointers
 * 3. Move the pointer with smaller height inward
 * 4. Keep track of maximum area
 * 
 * Time Complexity: O(n) - single pass with two pointers
 * Space Complexity: O(1) - only using a few variables
 */

public class ContainerWithMostWater {
    
    public int maxArea(int[] height) {
        if (height == null || height.length < 2) {
            return 0;
        }
        
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        
        while (left < right) {
            // Calculate current area
            int currentArea = Math.min(height[left], height[right]) * (right - left);
            maxArea = Math.max(maxArea, currentArea);
            
            // Move the pointer with smaller height
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        
        return maxArea;
    }
    
    // Brute force approach (for comparison)
    public int maxAreaBruteForce(int[] height) {
        if (height == null || height.length < 2) {
            return 0;
        }
        
        int maxArea = 0;
        
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int area = Math.min(height[i], height[j]) * (j - i);
                maxArea = Math.max(maxArea, area);
            }
        }
        
        return maxArea;
    }
    
    // Alternative approach with more explicit logic
    public int maxAreaAlternative(int[] height) {
        if (height == null || height.length < 2) {
            return 0;
        }
        
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        
        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int currentArea = width * minHeight;
            
            maxArea = Math.max(maxArea, currentArea);
            
            // Move the pointer with smaller height
            if (height[left] < height[right]) {
                left++;
            } else if (height[right] < height[left]) {
                right--;
            } else {
                // Both heights are equal, move both pointers
                left++;
                right--;
            }
        }
        
        return maxArea;
    }
    
    public static void main(String[] args) {
        ContainerWithMostWater solution = new ContainerWithMostWater();
        
        // Test case 1
        int[] height1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int result1 = solution.maxArea(height1);
        System.out.println("Test 1: " + result1); // Expected: 49
        
        // Test case 2
        int[] height2 = {1, 1};
        int result2 = solution.maxArea(height2);
        System.out.println("Test 2: " + result2); // Expected: 1
        
        // Test case 3
        int[] height3 = {4, 3, 2, 1, 4};
        int result3 = solution.maxArea(height3);
        System.out.println("Test 3: " + result3); // Expected: 16
        
        // Test case 4
        int[] height4 = {1, 2, 1};
        int result4 = solution.maxArea(height4);
        System.out.println("Test 4: " + result4); // Expected: 2
    }
}
