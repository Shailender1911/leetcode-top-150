/**
 * Problem 128: Combination Sum
 *
 * Find combinations of candidates where numbers sum to target, unlimited usage per candidate.
 *
 * Approach:
 * 1. Use backtracking with sorting to avoid duplicates.
 * 2. Include candidate multiple times by staying on same index after choosing.
 *
 * Time Complexity: O(2^n) worst case
 * Space Complexity: O(target/depth)
 */

import java.util.*;

public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int target, int start, List<Integer> path, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < candidates.length && candidates[i] <= target; i++) {
            path.add(candidates[i]);
            backtrack(candidates, target - candidates[i], i, path, result);
            path.remove(path.size() - 1);
        }
    }
}
