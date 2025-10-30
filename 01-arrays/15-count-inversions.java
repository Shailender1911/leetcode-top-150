/**
 * Problem 15: Count Inversions
 * 
 * Given an array, count the number of inversions. An inversion is a pair (i, j) such that 
 * i < j and arr[i] > arr[j].
 * 
 * Approach:
 * 1. Use modified merge sort
 * 2. During merge process, count inversions
 * 3. When merging, if left element > right element, all remaining left elements form inversions
 * 4. Add count of remaining left elements to inversion count
 * 
 * Time Complexity: O(n log n) - merge sort approach
 * Space Complexity: O(n) - temporary array for merging
 */

public class CountInversions {
    
    public long countInversions(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        
        return mergeSortAndCount(arr, 0, arr.length - 1);
    }
    
    private long mergeSortAndCount(int[] arr, int left, int right) {
        long count = 0;
        
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            // Count inversions in left half
            count += mergeSortAndCount(arr, left, mid);
            
            // Count inversions in right half
            count += mergeSortAndCount(arr, mid + 1, right);
            
            // Count inversions during merge
            count += mergeAndCount(arr, left, mid, right);
        }
        
        return count;
    }
    
    private long mergeAndCount(int[] arr, int left, int mid, int right) {
        int[] leftArray = new int[mid - left + 1];
        int[] rightArray = new int[right - mid];
        
        // Copy data to temporary arrays
        for (int i = 0; i < leftArray.length; i++) {
            leftArray[i] = arr[left + i];
        }
        for (int i = 0; i < rightArray.length; i++) {
            rightArray[i] = arr[mid + 1 + i];
        }
        
        int i = 0, j = 0, k = left;
        long count = 0;
        
        // Merge the arrays and count inversions
        while (i < leftArray.length && j < rightArray.length) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k++] = leftArray[i++];
            } else {
                arr[k++] = rightArray[j++];
                // All remaining elements in left array form inversions
                count += leftArray.length - i;
            }
        }
        
        // Copy remaining elements
        while (i < leftArray.length) {
            arr[k++] = leftArray[i++];
        }
        while (j < rightArray.length) {
            arr[k++] = rightArray[j++];
        }
        
        return count;
    }
    
    // Brute force approach (for comparison)
    public long countInversionsBruteForce(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        
        long count = 0;
        
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    count++;
                }
            }
        }
        
        return count;
    }
    
    // Alternative approach using Binary Indexed Tree (Fenwick Tree)
    public long countInversionsBIT(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        
        // Coordinate compression
        int[] sorted = arr.clone();
        java.util.Arrays.sort(sorted);
        
        // Map values to their compressed indices
        java.util.Map<Integer, Integer> compression = new java.util.HashMap<>();
        int compressedIndex = 1;
        for (int num : sorted) {
            if (!compression.containsKey(num)) {
                compression.put(num, compressedIndex++);
            }
        }
        
        // Use BIT to count inversions
        int maxVal = compression.size();
        BinaryIndexedTree bit = new BinaryIndexedTree(maxVal);
        
        long count = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            int compressedVal = compression.get(arr[i]);
            count += bit.query(compressedVal - 1);
            bit.update(compressedVal, 1);
        }
        
        return count;
    }
    
    // Binary Indexed Tree implementation
    private static class BinaryIndexedTree {
        private int[] tree;
        private int size;
        
        public BinaryIndexedTree(int size) {
            this.size = size;
            this.tree = new int[size + 1];
        }
        
        public void update(int index, int delta) {
            while (index <= size) {
                tree[index] += delta;
                index += index & (-index);
            }
        }
        
        public int query(int index) {
            int sum = 0;
            while (index > 0) {
                sum += tree[index];
                index -= index & (-index);
            }
            return sum;
        }
    }
    
    public static void main(String[] args) {
        CountInversions solution = new CountInversions();
        
        // Test case 1
        int[] arr1 = {2, 4, 1, 3, 5};
        long result1 = solution.countInversions(arr1);
        System.out.println("Test 1: " + result1); // Expected: 3
        
        // Test case 2
        int[] arr2 = {2, 3, 4, 5, 6};
        long result2 = solution.countInversions(arr2);
        System.out.println("Test 2: " + result2); // Expected: 0
        
        // Test case 3
        int[] arr3 = {5, 4, 3, 2, 1};
        long result3 = solution.countInversions(arr3);
        System.out.println("Test 3: " + result3); // Expected: 10
        
        // Test case 4
        int[] arr4 = {1, 3, 2, 3, 1};
        long result4 = solution.countInversions(arr4);
        System.out.println("Test 4: " + result4); // Expected: 4
        
        // Test case 5 - using brute force for verification
        int[] arr5 = {8, 4, 2, 1};
        long result5 = solution.countInversionsBruteForce(arr5);
        System.out.println("Test 5 (brute force): " + result5); // Expected: 6
    }
}
