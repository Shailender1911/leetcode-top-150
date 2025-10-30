/**
 * Problem 78: Path Sum
 *
 * Given a binary tree and a target sum, determine if there exists a root-to-leaf path
 * such that the sum of node values equals the target sum.
 *
 * Approach:
 * 1. Use recursion, subtracting current node value from remaining sum.
 * 2. Check when reaching leaf node whether remaining sum equals leaf value.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 */

public class PathSum {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        if (root.left == null && root.right == null) {
            return targetSum == root.val;
        }
        int remaining = targetSum - root.val;
        return hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining);
    }
}
