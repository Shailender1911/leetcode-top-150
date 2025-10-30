/**
 * Problem 136: Job Sequencing Problem
 *
 * Given jobs with deadlines and profits, schedule to maximize profit with one job per day.
 *
 * Approach:
 * 1. Sort jobs by profit descending.
 * 2. Use DSU/time slots to assign latest available slot before deadline.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class JobSequencingProblem {
    static class Job {
        int id;
        int deadline;
        int profit;
        Job(int id, int deadline, int profit) { this.id = id; this.deadline = deadline; this.profit = profit; }
    }

    static class DSU {
        int[] parent;
        DSU(int n) {
            parent = new int[n + 1];
            for (int i = 0; i <= n; i++) parent[i] = i;
        }
        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }
        void union(int x, int y) {
            parent[y] = x;
        }
    }

    public int maxProfit(int[][] jobsData) {
        int n = jobsData.length;
        Job[] jobs = new Job[n];
        int maxDeadline = 0;
        for (int i = 0; i < n; i++) {
            jobs[i] = new Job(i, jobsData[i][0], jobsData[i][1]);
            maxDeadline = Math.max(maxDeadline, jobs[i].deadline);
        }
        Arrays.sort(jobs, (a, b) -> Integer.compare(b.profit, a.profit));
        DSU dsu = new DSU(maxDeadline);
        int totalProfit = 0;
        for (Job job : jobs) {
            int availableSlot = dsu.find(Math.min(job.deadline, maxDeadline));
            if (availableSlot > 0) {
                totalProfit += job.profit;
                dsu.union(dsu.find(availableSlot - 1), availableSlot);
            }
        }
        return totalProfit;
    }
}
