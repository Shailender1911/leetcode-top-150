/**
 * Problem 84: Convert Binary Tree to Doubly Linked List
 *
 * Convert a binary tree to a sorted doubly linked list in-place using inorder traversal.
 * Left pointer acts as previous and right pointer as next.
 *
 * Approach:
 * 1. Perform inorder traversal maintaining previous node reference.
 * 2. Link nodes as you visit them.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 */

public class ConvertBinaryTreeToDLL {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    private TreeNode head;
    private TreeNode prev;

    public TreeNode convert(TreeNode root) {
        head = null;
        prev = null;
        inorder(root);
        return head;
    }

    private void inorder(TreeNode node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        if (prev == null) {
            head = node;
        } else {
            prev.right = node;
            node.left = prev;
        }
        prev = node;
        inorder(node.right);
    }
}
