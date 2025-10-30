/**
 * Problem 72: Validate Binary Search Tree
 *
 * Determine if a binary tree is a valid BST.
 *
 * Approach:
 * 1. Recursively ensure each node value lies within a valid range (min, max).
 * 2. Update bounds when traversing left and right subtrees.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 */

public class ValidateBinarySearchTree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {
        if (node == null) {
            return true;
        }
        if (node.val <= min || node.val >= max) {
            return false;
        }
        return validate(node.left, min, node.val) && validate(node.right, node.val, max);
    }

    public static void main(String[] args) {
        ValidateBinarySearchTree solution = new ValidateBinarySearchTree();
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);
        System.out.println(solution.isValidBST(root)); // true
    }
}
