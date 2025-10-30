/**
 * Problem 17: Merge Sorted Arrays without Extra Space
 * 
 * Given two sorted arrays arr1[] and arr2[] of sizes n and m in non-decreasing order. 
 * Merge them in sorted order without using any extra space. Modify arr1 so that it contains 
 * the first n elements and arr2 so that it contains the last m elements.
 * 
 * Approach:
 * 1. Use two pointers from the end of both arrays
 * 2. Compare elements and place larger element at the end of arr1
 * 3. Continue until all elements are processed
 * 4. Sort both arrays at the end
 * 
 * Time Complexity: O((n+m) log(n+m)) - sorting dominates
 * Space Complexity: O(1) - in-place merging
 */

import java.util.*;

public class MergeSortedArraysWithoutExtraSpace {
    
    public void merge(int[] arr1, int m, int[] arr2, int n) {
        if (arr1 == null || arr2 == null || m < 0 || n < 0) {
            return;
        }
        
        int i = m - 1;  // Last element of arr1
        int j = n - 1;  // Last element of arr2
        int k = m + n - 1;  // Last position of merged array
        
        // Merge from the end
        while (i >= 0 && j >= 0) {
            if (arr1[i] > arr2[j]) {
                arr1[k--] = arr1[i--];
            } else {
                arr1[k--] = arr2[j--];
            }
        }
        
        // Copy remaining elements from arr2
        while (j >= 0) {
            arr1[k--] = arr2[j--];
        }
    }
    
    // Alternative approach using insertion sort
    public void mergeInsertionSort(int[] arr1, int m, int[] arr2, int n) {
        if (arr1 == null || arr2 == null || m < 0 || n < 0) {
            return;
        }
        
        // Copy arr2 to the end of arr1
        for (int i = 0; i < n; i++) {
            arr1[m + i] = arr2[i];
        }
        
        // Sort the merged array using insertion sort
        for (int i = 1; i < m + n; i++) {
            int key = arr1[i];
            int j = i - 1;
            
            while (j >= 0 && arr1[j] > key) {
                arr1[j + 1] = arr1[j];
                j--;
            }
            
            arr1[j + 1] = key;
        }
    }
    
    // Alternative approach using two pointers from beginning
    public void mergeTwoPointers(int[] arr1, int m, int[] arr2, int n) {
        if (arr1 == null || arr2 == null || m < 0 || n < 0) {
            return;
        }
        
        // Move all elements of arr1 to the end
        for (int i = m - 1; i >= 0; i--) {
            arr1[i + n] = arr1[i];
        }
        
        int i = n;  // Start of original arr1 elements
        int j = 0;  // Start of arr2
        int k = 0;  // Start of merged array
        
        // Merge elements
        while (i < m + n && j < n) {
            if (arr1[i] <= arr2[j]) {
                arr1[k++] = arr1[i++];
            } else {
                arr1[k++] = arr2[j++];
            }
        }
        
        // Copy remaining elements from arr1
        while (i < m + n) {
            arr1[k++] = arr1[i++];
        }
        
        // Copy remaining elements from arr2
        while (j < n) {
            arr1[k++] = arr2[j++];
        }
    }
    
    // Alternative approach using gap method
    public void mergeGapMethod(int[] arr1, int m, int[] arr2, int n) {
        if (arr1 == null || arr2 == null || m < 0 || n < 0) {
            return;
        }
        
        // Copy arr2 to the end of arr1
        for (int i = 0; i < n; i++) {
            arr1[m + i] = arr2[i];
        }
        
        int totalLength = m + n;
        int gap = (totalLength + 1) / 2;
        
        while (gap > 0) {
            int i = 0;
            int j = gap;
            
            while (j < totalLength) {
                if (arr1[i] > arr1[j]) {
                    swap(arr1, i, j);
                }
                i++;
                j++;
            }
            
            if (gap == 1) {
                break;
            }
            gap = (gap + 1) / 2;
        }
    }
    
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    public static void main(String[] args) {
        MergeSortedArraysWithoutExtraSpace solution = new MergeSortedArraysWithoutExtraSpace();
        
        // Test case 1
        int[] arr1_1 = {1, 2, 3, 0, 0, 0};
        int[] arr2_1 = {2, 5, 6};
        solution.merge(arr1_1, 3, arr2_1, 3);
        System.out.println("Test 1: " + Arrays.toString(arr1_1));
        // Expected: [1, 2, 2, 3, 5, 6]
        
        // Test case 2
        int[] arr1_2 = {1};
        int[] arr2_2 = {};
        solution.merge(arr1_2, 1, arr2_2, 0);
        System.out.println("Test 2: " + Arrays.toString(arr1_2));
        // Expected: [1]
        
        // Test case 3
        int[] arr1_3 = {0};
        int[] arr2_3 = {1};
        solution.merge(arr1_3, 0, arr2_3, 1);
        System.out.println("Test 3: " + Arrays.toString(arr1_3));
        // Expected: [1]
        
        // Test case 4 - using insertion sort approach
        int[] arr1_4 = {4, 5, 6, 0, 0, 0};
        int[] arr2_4 = {1, 2, 3};
        solution.mergeInsertionSort(arr1_4, 3, arr2_4, 3);
        System.out.println("Test 4 (insertion sort): " + Arrays.toString(arr1_4));
        // Expected: [1, 2, 3, 4, 5, 6]
    }
}
