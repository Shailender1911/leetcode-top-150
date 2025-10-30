/**
 * Problem 8: Trapping Rain Water
 * 
 * Given n non-negative integers representing an elevation map where the width of each bar is 1,
 * compute how much water it can trap after raining.
 * 
 * Approach:
 * 1. For each position, water trapped = min(leftMax, rightMax) - current height
 * 2. Use two arrays to store left and right maximum heights
 * 3. Calculate trapped water for each position
 * 
 * Time Complexity: O(n) - three passes through the array
 * Space Complexity: O(n) - two arrays for left and right max
 */

public class TrappingRainWater {
    
    public int trap(int[] height) {
        if (height == null || height.length < 3) {
            return 0;
        }
        
        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        
        // Calculate left maximum for each position
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }
        
        // Calculate right maximum for each position
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }
        
        // Calculate trapped water
        int water = 0;
        for (int i = 0; i < n; i++) {
            water += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        
        return water;
    }
    
    // Two pointers approach (space optimized)
    public int trapTwoPointers(int[] height) {
        if (height == null || height.length < 3) {
            return 0;
        }
        
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;
        
        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }
        
        return water;
    }
    
    // Stack approach
    public int trapStack(int[] height) {
        if (height == null || height.length < 3) {
            return 0;
        }
        
        Stack<Integer> stack = new Stack<>();
        int water = 0;
        
        for (int i = 0; i < height.length; i++) {
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int top = stack.pop();
                
                if (stack.isEmpty()) {
                    break;
                }
                
                int distance = i - stack.peek() - 1;
                int boundedHeight = Math.min(height[i], height[stack.peek()]) - height[top];
                water += distance * boundedHeight;
            }
            
            stack.push(i);
        }
        
        return water;
    }
    
    public static void main(String[] args) {
        TrappingRainWater solution = new TrappingRainWater();
        
        // Test case 1
        int[] height1 = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int result1 = solution.trap(height1);
        System.out.println("Test 1: " + result1); // Expected: 6
        
        // Test case 2
        int[] height2 = {4, 2, 0, 3, 2, 5};
        int result2 = solution.trap(height2);
        System.out.println("Test 2: " + result2); // Expected: 9
        
        // Test case 3
        int[] height3 = {3, 0, 2, 0, 4};
        int result3 = solution.trap(height3);
        System.out.println("Test 3: " + result3); // Expected: 7
    }
}
