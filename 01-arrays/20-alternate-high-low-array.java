/**
 * Problem 20: Alternate High Low Array
 * 
 * Given an array of integers, rearrange the array such that every second element is greater than 
 * its adjacent elements. In other words, arrange the array in a wave-like pattern.
 * 
 * Approach:
 * 1. Traverse the array and swap adjacent elements
 * 2. For even indices, ensure arr[i] >= arr[i+1]
 * 3. For odd indices, ensure arr[i] <= arr[i+1]
 * 4. This creates an alternate high-low pattern
 * 
 * Time Complexity: O(n) - single pass through the array
 * Space Complexity: O(1) - in-place sorting
 */

public class AlternateHighLowArray {
    
    public void alternateHighLow(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        int n = arr.length;
        
        // Traverse all even positioned elements
        for (int i = 0; i < n; i += 2) {
            // If current even element is smaller than previous
            if (i > 0 && arr[i] < arr[i - 1]) {
                swap(arr, i, i - 1);
            }
            
            // If current even element is smaller than next
            if (i < n - 1 && arr[i] < arr[i + 1]) {
                swap(arr, i, i + 1);
            }
        }
    }
    
    // Alternative approach using sorting
    public void alternateHighLowSorting(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        // Sort the array
        Arrays.sort(arr);
        
        // Swap adjacent elements
        for (int i = 0; i < arr.length - 1; i += 2) {
            swap(arr, i, i + 1);
        }
    }
    
    // Alternative approach using odd-even positioning
    public void alternateHighLowOddEven(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        int n = arr.length;
        
        // Make sure all odd positioned elements are greater than their adjacent elements
        for (int i = 1; i < n; i += 2) {
            // If previous element is greater, swap
            if (arr[i] < arr[i - 1]) {
                swap(arr, i, i - 1);
            }
            
            // If next element is greater, swap
            if (i < n - 1 && arr[i] < arr[i + 1]) {
                swap(arr, i, i + 1);
            }
        }
    }
    
    // Alternative approach using two pointers
    public void alternateHighLowTwoPointers(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        int n = arr.length;
        int i = 0;
        
        while (i < n) {
            if (i > 0 && arr[i] < arr[i - 1]) {
                swap(arr, i, i - 1);
            }
            
            if (i < n - 1 && arr[i] < arr[i + 1]) {
                swap(arr, i, i + 1);
            }
            
            i += 2;
        }
    }
    
    // Alternative approach using priority queue
    public void alternateHighLowPriorityQueue(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        // Create two priority queues
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        // Add all elements to min heap
        for (int num : arr) {
            minHeap.offer(num);
        }
        
        // Alternate between min and max heap
        boolean useMin = true;
        for (int i = 0; i < arr.length; i++) {
            if (useMin) {
                arr[i] = minHeap.poll();
            } else {
                arr[i] = maxHeap.poll();
            }
            useMin = !useMin;
        }
    }
    
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    // Check if array is in alternate high-low pattern
    public boolean isAlternateHighLow(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return true;
        }
        
        for (int i = 0; i < arr.length - 1; i++) {
            if (i % 2 == 0) {
                // Even index should be >= next element
                if (arr[i] < arr[i + 1]) {
                    return false;
                }
            } else {
                // Odd index should be <= next element
                if (arr[i] > arr[i + 1]) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    // Count number of violations in alternate high-low pattern
    public int countViolations(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        
        int violations = 0;
        
        for (int i = 0; i < arr.length - 1; i++) {
            if (i % 2 == 0) {
                // Even index should be >= next element
                if (arr[i] < arr[i + 1]) {
                    violations++;
                }
            } else {
                // Odd index should be <= next element
                if (arr[i] > arr[i + 1]) {
                    violations++;
                }
            }
        }
        
        return violations;
    }
    
    public static void main(String[] args) {
        AlternateHighLowArray solution = new AlternateHighLowArray();
        
        // Test case 1
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        solution.alternateHighLow(arr1);
        System.out.println("Test 1: " + Arrays.toString(arr1));
        System.out.println("Is alternate high-low: " + solution.isAlternateHighLow(arr1));
        // Expected: [2, 1, 4, 3, 6, 5, 8, 7, 10, 9] or similar pattern
        
        // Test case 2
        int[] arr2 = {9, 6, 8, 3, 7};
        solution.alternateHighLow(arr2);
        System.out.println("Test 2: " + Arrays.toString(arr2));
        System.out.println("Is alternate high-low: " + solution.isAlternateHighLow(arr2));
        // Expected: [9, 6, 8, 3, 7] or similar pattern
        
        // Test case 3
        int[] arr3 = {6, 9, 2, 5, 1, 4};
        solution.alternateHighLowSorting(arr3);
        System.out.println("Test 3 (sorting): " + Arrays.toString(arr3));
        System.out.println("Is alternate high-low: " + solution.isAlternateHighLow(arr3));
        // Expected: [2, 1, 4, 3, 6, 5] or similar pattern
        
        // Test case 4
        int[] arr4 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        solution.alternateHighLow(arr4);
        System.out.println("Test 4: " + Arrays.toString(arr4));
        System.out.println("Is alternate high-low: " + solution.isAlternateHighLow(arr4));
        System.out.println("Violations: " + solution.countViolations(arr4));
        // Expected: [2, 1, 4, 3, 6, 5, 8, 7, 10, 9, 11] or similar pattern
        
        // Test case 5
        int[] arr5 = {1};
        solution.alternateHighLow(arr5);
        System.out.println("Test 5: " + Arrays.toString(arr5));
        System.out.println("Is alternate high-low: " + solution.isAlternateHighLow(arr5));
        // Expected: [1]
    }
}
