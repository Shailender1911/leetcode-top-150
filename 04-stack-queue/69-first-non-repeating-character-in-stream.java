/**
 * Problem 69: First Non-Repeating Character in Stream
 *
 * For a stream of lowercase letters, output the first non-repeating character at each step,
 * or '#' if none exists.
 *
 * Approach:
 * 1. Maintain frequency array for characters.
 * 2. Use a queue to track candidates; pop from front while frequency > 1.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) for fixed alphabet + O(n) queue
 */

import java.util.*;

public class FirstNonRepeatingCharacterInStream {
    public String firstNonRepeating(String stream) {
        int[] freq = new int[26];
        Deque<Character> queue = new ArrayDeque<>();
        StringBuilder result = new StringBuilder();

        for (char c : stream.toCharArray()) {
            int idx = c - 'a';
            freq[idx]++;
            queue.offerLast(c);

            while (!queue.isEmpty() && freq[queue.peekFirst() - 'a'] > 1) {
                queue.pollFirst();
            }
            result.append(queue.isEmpty() ? '#' : queue.peekFirst());
        }
        return result.toString();
    }

    public static void main(String[] args) {
        FirstNonRepeatingCharacterInStream solution = new FirstNonRepeatingCharacterInStream();
        System.out.println(solution.firstNonRepeating("aabc")); // "a#bb"
    }
}
