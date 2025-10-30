/**
 * Problem 135: Activity Selection Problem
 *
 * Given start and end times, select maximum number of non-overlapping activities.
 *
 * Approach:
 * 1. Sort activities by finish time.
 * 2. Greedily pick next activity whose start >= last selected end.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(1)
 */

import java.util.*;

public class ActivitySelectionProblem {
    static class Activity {
        int start;
        int end;
        Activity(int start, int end) { this.start = start; this.end = end; }
    }

    public int maxActivities(int[] start, int[] end) {
        int n = start.length;
        Activity[] activities = new Activity[n];
        for (int i = 0; i < n; i++) {
            activities[i] = new Activity(start[i], end[i]);
        }
        Arrays.sort(activities, Comparator.comparingInt(a -> a.end));
        int count = 0;
        int lastEnd = -1;
        for (Activity activity : activities) {
            if (activity.start >= lastEnd) {
                count++;
                lastEnd = activity.end;
            }
        }
        return count;
    }
}
