/**
 * Problem 150: Partition Labels
 *
 * Partition string into as many parts as possible so that each letter appears in at most one part.
 *
 * Approach:
 * 1. Record last occurrence of each character.
 * 2. Greedily extend current partition to furthest last occurrence seen so far; when index equals end, cut partition.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

import java.util.*;

public class PartitionLabels {
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> partitions = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                partitions.add(end - start + 1);
                start = i + 1;
            }
        }
        return partitions;
    }
}
