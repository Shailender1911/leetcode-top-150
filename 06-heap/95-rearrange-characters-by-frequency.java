/**
 * Problem 95: Rearrange Characters by Frequency
 *
 * Rearrange characters so that no two adjacent characters are the same. Return rearranged string or empty if impossible.
 *
 * Approach:
 * 1. Count frequency of each character
 * 2. Use max-heap to pick highest frequency characters, append, decrement, reinsert.
 * 3. Keep track of previous character to avoid immediate reuse when count > 0.
 *
 * Time Complexity: O(n log alphabet)
 * Space Complexity: O(alphabet)
 */

import java.util.*;

public class RearrangeCharactersByFrequency {
    public String reorganizeString(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                maxHeap.offer(new int[]{i, freq[i]});
            }
        }
        StringBuilder sb = new StringBuilder();
        int[] prev = null;
        while (!maxHeap.isEmpty()) {
            int[] current = maxHeap.poll();
            sb.append((char) (current[0] + 'a'));
            current[1]--;
            if (prev != null && prev[1] > 0) {
                maxHeap.offer(prev);
            }
            prev = current;
        }
        if (sb.length() != s.length()) {
            return "";
        }
        return sb.toString();
    }
}
