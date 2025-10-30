/**
 * Problem 19: Wave Array
 * 
 * Given a sorted array arr[] of distinct integers. Sort the array into a wave-like array and return it.
 * In other words, arrange the elements into a sequence such that arr[1] >= arr[2] <= arr[3] >= arr[4] <= arr[5]...
 * 
 * Approach:
 * 1. Traverse the array and swap adjacent elements
 * 2. For even indices, ensure arr[i] >= arr[i+1]
 * 3. For odd indices, ensure arr[i] <= arr[i+1]
 * 4. This creates a wave pattern
 * 
 * Time Complexity: O(n) - single pass through the array
 * Space Complexity: O(1) - in-place sorting
 */

public class WaveArray {
    
    public void sortInWave(int[] arr) {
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
    public void sortInWaveSorting(int[] arr) {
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
    public void sortInWaveOddEven(int[] arr) {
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
    public void sortInWaveTwoPointers(int[] arr) {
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
    
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    // Check if array is in wave form
    public boolean isWaveArray(int[] arr) {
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
    
    public static void main(String[] args) {
        WaveArray solution = new WaveArray();
        
        // Test case 1
        int[] arr1 = {1, 2, 3, 4, 5};
        solution.sortInWave(arr1);
        System.out.println("Test 1: " + Arrays.toString(arr1));
        System.out.println("Is wave array: " + solution.isWaveArray(arr1));
        // Expected: [2, 1, 4, 3, 5] or similar wave pattern
        
        // Test case 2
        int[] arr2 = {2, 4, 7, 8, 9, 10};
        solution.sortInWave(arr2);
        System.out.println("Test 2: " + Arrays.toString(arr2));
        System.out.println("Is wave array: " + solution.isWaveArray(arr2));
        // Expected: [4, 2, 8, 7, 10, 9] or similar wave pattern
        
        // Test case 3
        int[] arr3 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        solution.sortInWaveSorting(arr3);
        System.out.println("Test 3 (sorting): " + Arrays.toString(arr3));
        System.out.println("Is wave array: " + solution.isWaveArray(arr3));
        // Expected: [2, 1, 4, 3, 6, 5, 8, 7, 10, 9]
        
        // Test case 4
        int[] arr4 = {1};
        solution.sortInWave(arr4);
        System.out.println("Test 4: " + Arrays.toString(arr4));
        System.out.println("Is wave array: " + solution.isWaveArray(arr4));
        // Expected: [1]
        
        // Test case 5
        int[] arr5 = {1, 2};
        solution.sortInWave(arr5);
        System.out.println("Test 5: " + Arrays.toString(arr5));
        System.out.println("Is wave array: " + solution.isWaveArray(arr5));
        // Expected: [2, 1]
    }
}
