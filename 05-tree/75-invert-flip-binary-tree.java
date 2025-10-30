/**
 * Problem 75: Invert/Flip Binary Tree
 *
 * Invert a binary tree so that the left and right children of all nodes are swapped.
 *
 * Approach:
 * 1. Recursively swap left and right children for each node.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 */

public class InvertBinaryTree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode left = invertTree(root.left);
        TreeNode right = invertTree(root.right);
        root.left = right;
        root.right = left;
        return root;
    }
}
