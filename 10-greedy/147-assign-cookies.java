/**
 * Problem 147: Assign Cookies
 *
 * Assign cookies to maximize number of content children given appetite and cookie sizes.
 *
 * Approach:
 * 1. Sort appetites and cookies; greedily assign smallest cookies that satisfy each child.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(1)
 */

import java.util.*;

public class AssignCookies {
    public int findContentChildren(int[] greed, int[] cookies) {
        Arrays.sort(greed);
        Arrays.sort(cookies);
        int i = 0, j = 0;
        while (i < greed.length && j < cookies.length) {
            if (cookies[j] >= greed[i]) {
                i++;
            }
            j++;
        }
        return i;
    }
}
