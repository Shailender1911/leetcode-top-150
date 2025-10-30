/**
 * Problem 79: Symmetric Tree
 *
 * Determine if a binary tree is symmetric around its center.
 *
 * Approach:
 * 1. Recursively compare left subtree with mirrored right subtree.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 */

public class SymmetricTree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean isSymmetric(TreeNode root) {
        return root == null || isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode left, TreeNode right) {
        if (left == null || right == null) {
            return left == right;
        }
        if (left.val != right.val) {
            return false;
        }
        return isMirror(left.left, right.right) && isMirror(left.right, right.left);
    }
}
