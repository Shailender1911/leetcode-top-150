/**
 * Problem 87: Print All Root to Leaf Paths
 *
 * Collect all root-to-leaf paths in a binary tree, returning them as strings or lists.
 *
 * Approach:
 * 1. Use DFS maintaining current path list.
 * 2. When reaching leaf, add a copy of path to result.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 */

import java.util.*;

public class PrintAllRootToLeafPaths {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public List<List<Integer>> binaryTreePaths(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(root, new ArrayList<>(), result);
        return result;
    }

    private void dfs(TreeNode node, List<Integer> path, List<List<Integer>> result) {
        if (node == null) {
            return;
        }
        path.add(node.val);
        if (node.left == null && node.right == null) {
            result.add(new ArrayList<>(path));
        } else {
            dfs(node.left, path, result);
            dfs(node.right, path, result);
        }
        path.remove(path.size() - 1);
    }
}
