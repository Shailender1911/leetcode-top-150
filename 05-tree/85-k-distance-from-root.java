/**
 * Problem 85: K Distance from Root
 *
 * Print or return nodes that are exactly k distance from the root in a binary tree.
 *
 * Approach:
 * 1. Use recursion decreasing k; when k becomes 0, add node value to result.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 */

import java.util.*;

public class KDistanceFromRoot {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public List<Integer> nodesAtDistanceK(TreeNode root, int k) {
        List<Integer> result = new ArrayList<>();
        collect(root, k, result);
        return result;
    }

    private void collect(TreeNode node, int k, List<Integer> result) {
        if (node == null) {
            return;
        }
        if (k == 0) {
            result.add(node.val);
            return;
        }
        collect(node.left, k - 1, result);
        collect(node.right, k - 1, result);
    }
}
