/**
 * Problem 80: Subtree of Another Tree
 *
 * Determine if tree t is a subtree of tree s.
 *
 * Approach:
 * 1. Traverse tree s; when node value matches t's root, compare entire subtrees.
 * 2. Use helper to check structural equality.
 *
 * Time Complexity: O(n * m) worst case, optimized average with pruning.
 * Space Complexity: O(h)
 */

public class SubtreeOfAnotherTree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) {
            return subRoot == null;
        }
        if (isSameTree(root, subRoot)) {
            return true;
        }
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean isSameTree(TreeNode a, TreeNode b) {
        if (a == null || b == null) {
            return a == b;
        }
        if (a.val != b.val) {
            return false;
        }
        return isSameTree(a.left, b.left) && isSameTree(a.right, b.right);
    }
}
