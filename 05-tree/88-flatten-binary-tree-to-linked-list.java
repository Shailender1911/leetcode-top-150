/**
 * Problem 88: Flatten Binary Tree to Linked List
 *
 * Flatten the tree into a linked list in-place following preorder traversal.
 *
 * Approach:
 * 1. Use reverse preorder (right, left, root) with a previous pointer.
 * 2. Set current node's right to previous and left to null.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 */

public class FlattenBinaryTreeToLinkedList {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    private TreeNode prev;

    public void flatten(TreeNode root) {
        prev = null;
        flattenTree(root);
    }

    private void flattenTree(TreeNode node) {
        if (node == null) {
            return;
        }
        flattenTree(node.right);
        flattenTree(node.left);
        node.right = prev;
        node.left = null;
        prev = node;
    }
}
