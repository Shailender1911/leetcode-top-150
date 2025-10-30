/**
 * Problem 73: Lowest Common Ancestor of BST
 *
 * Given a BST and two nodes, find their lowest common ancestor.
 *
 * Approach:
 * 1. Starting from root, compare node values to decide left or right traversal.
 * 2. When node values split across root (or equal), root is LCA.
 *
 * Time Complexity: O(h)
 * Space Complexity: O(1)
 */

public class LowestCommonAncestorOfBST {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode node = root;
        while (node != null) {
            if (p.val < node.val && q.val < node.val) {
                node = node.left;
            } else if (p.val > node.val && q.val > node.val) {
                node = node.right;
            } else {
                return node;
            }
        }
        return null;
    }
}
